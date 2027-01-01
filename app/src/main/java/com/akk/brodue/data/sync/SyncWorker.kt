// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data.sync

import android.app.ActivityManager
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.os.Build
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.core.app.NotificationCompat
import androidx.core.graphics.drawable.IconCompat
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.Data
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.akk.brodue.MainActivity
import com.akk.brodue.R
import com.akk.brodue.common.avatarBitmap
import com.akk.brodue.common.avatarInitials
import com.akk.brodue.common.loadCachedBitmap
import com.akk.brodue.data.PersonStore
import com.akk.brodue.model.Person
import com.akk.brodue.model.effectiveDisplayName
import com.akk.brodue.model.showsOwnerPhoto
import org.json.JSONArray
import org.json.JSONObject
import com.akk.brodue.pages.formatAmountInput
import com.akk.brodue.pages.minorUnitsToAmount

/**
 * Background delta pull for one synced person, enqueued by an FCM data
 * message. Pulls only entries newer than the stored cursor (one indexed
 * query server-side), applies them locally, then — only when the app is in
 * the background — posts a heads-up entry notification with the person's
 * avatar, grouped across people under one summary.
 */
class SyncWorker(
    appContext: Context,
    params: WorkerParameters,
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val personId = inputData.getString(KEY_PERSON_ID) ?: return Result.success()
        val person = PersonStore.load(applicationContext).firstOrNull { it.id == personId }
            ?: return Result.success()
        if (!person.syncEnabled) return Result.success()

        return when (val result = SyncManager.pullAndApplyResult(applicationContext, person)) {
            is SyncManager.PullResult.Applied -> {
                val outcome = result.outcome
                if (outcome.changedEntries.isNotEmpty() || outcome.deletedIds.isNotEmpty()) {
                    if (!isAppInForeground(applicationContext)) {
                        postNotification(person, outcome)
                    }
                }
                Result.success()
            }
            SyncManager.PullResult.Gone -> Result.success()
            SyncManager.PullResult.Failed -> Result.retry()
        }
    }

    private fun isAppInForeground(context: Context): Boolean {
        val manager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val processes = manager.runningAppProcesses ?: return false
        return processes.any {
            it.pid == android.os.Process.myPid() &&
                it.importance == ActivityManager.RunningAppProcessInfo.IMPORTANCE_FOREGROUND
        }
    }

    private data class NotificationHistoryMessage(val id: String, val text: String, val timereal: Long)

    private fun loadNotificationHistory(context: Context, personId: String): MutableList<NotificationHistoryMessage> {
        val raw = context.getSharedPreferences(NOTIFICATION_HISTORY_PREFS, Context.MODE_PRIVATE)
            .getString(personId, null) ?: return mutableListOf()
        return try {
            val array = JSONArray(raw)
            (0 until array.length()).mapNotNull { i ->
                val o = array.optJSONObject(i) ?: return@mapNotNull null
                val id = o.optString("id").takeIf { it.isNotBlank() } ?: return@mapNotNull null
                NotificationHistoryMessage(id, o.optString("text"), o.optLong("timereal"))
            }.toMutableList()
        } catch (_: Exception) {
            mutableListOf()
        }
    }

    private fun saveNotificationHistory(context: Context, personId: String, history: List<NotificationHistoryMessage>) {
        val array = JSONArray()
        history.forEach { message ->
            array.put(JSONObject().apply {
                put("id", message.id)
                put("text", message.text)
                put("timereal", message.timereal)
            })
        }
        context.getSharedPreferences(NOTIFICATION_HISTORY_PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(personId, array.toString())
            .apply()
    }

    private suspend fun postNotification(
        person: Person,
        outcome: SyncManager.PullOutcome,
    ) {
        val context = applicationContext
        val channelId = "entry_updates"
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            // Channel importance is immutable after creation, so recreate
            // the channel once when it does not have heads-up importance yet.
            val existing = manager.getNotificationChannel(channelId)
            if (existing == null || existing.importance != NotificationManager.IMPORTANCE_HIGH) {
                manager.deleteNotificationChannel(channelId)
                manager.createNotificationChannel(
                    NotificationChannel(channelId, "Entry updates", NotificationManager.IMPORTANCE_HIGH),
                )
            }
        }
        fun textFor(tx: com.akk.brodue.data.Transaction, includePersonPrefix: Boolean): String {
            val amountText = "${person.currency.ifBlank { "₹" }}${formatAmountInput(minorUnitsToAmount(tx.amount))}"
            val label = if (tx.type == "Receive") "Received: $amountText" else "Gave: -$amountText"
            val personPrefix = if (includePersonPrefix) "${person.effectiveDisplayName}: " else ""
            return personPrefix + label + if (tx.note.isNotBlank()) " · ${tx.note}" else ""
        }
        // WhatsApp-style conversation per person: new entries append under
        // the previous ones. History persists only while this person's
        // notification stays active; a tap or dismiss clears it, so the
        // next entry starts a fresh conversation.
        val notificationId = person.id.hashCode()
        val stillActive = manager.activeNotifications.any { it.id == notificationId }
        val history = if (stillActive) loadNotificationHistory(context, person.id) else mutableListOf()
        outcome.changedEntries.forEach { tx ->
            val entryId = tx.id.ifBlank { "t${tx.timereal}" }
            val message = NotificationHistoryMessage(entryId, textFor(tx, includePersonPrefix = false), tx.timereal)
            val existingIndex = history.indexOfFirst { it.id == entryId }
            if (existingIndex >= 0) history[existingIndex] = message else history.add(message)
        }
        outcome.deletedIds.forEach { deletedId ->
            history.removeAll { it.id == deletedId }
            history.add(
                NotificationHistoryMessage(
                    "deleted:$deletedId:${System.currentTimeMillis()}",
                    "Deleted an entry",
                    System.currentTimeMillis(),
                ),
            )
        }
        while (history.size > MAX_HISTORY_MESSAGES) history.removeAt(0)
        saveNotificationHistory(context, person.id, history)
        val lines = history.map { "${person.effectiveDisplayName}: ${it.text}" }
        val total = lines.size
        // Every message row carries the person's avatar and name (not the
        // writer's), and no person name is shown in the header/title area.
        // Under Share As Me the person avatar is the owner's photo, and
        // for the owner it is always the person's own avatar.
        val personAvatar = avatarLargeIcon(person)
        fun senderFor(): androidx.core.app.Person =
            androidx.core.app.Person.Builder()
                .setName(person.effectiveDisplayName)
                .setIcon(IconCompat.createWithBitmap(personAvatar))
                .build()
        val messagingStyle = NotificationCompat.MessagingStyle(androidx.core.app.Person.Builder().setName("You").build())
            .setGroupConversation(true)
        history.forEach { message ->
            messagingStyle.addMessage(message.text, message.timereal, senderFor())
        }

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
            putExtra(EXTRA_PERSON_ID, person.id)
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            person.id.hashCode(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        val builder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setLargeIcon(personAvatar)
            .setContentText(if (total == 1) lines.first() else "$total updates")
            .setGroup(GROUP_KEY)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .setStyle(messagingStyle)
            .addAction(NotificationCompat.Action.Builder(R.mipmap.ic_launcher, "Open", pendingIntent).build())
        manager.notify(notificationId, builder.build())
        updateGroupSummary(manager, pendingIntent)
    }

    /** Keeps the single cross-person group summary in sync with the active
     * child notifications (posted while more than one is showing). */
    private fun updateGroupSummary(manager: NotificationManager, openIntent: PendingIntent) {
        val activeChildren = manager.activeNotifications.count { status ->
            status.notification.group == GROUP_KEY &&
                status.notification.flags and Notification.FLAG_GROUP_SUMMARY == 0
        }
        if (activeChildren <= 1) {
            manager.cancel(SUMMARY_NOTIFICATION_ID)
            return
        }
        val summary = NotificationCompat.Builder(applicationContext, "entry_updates")
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle("BroDue")
            .setContentText(if (activeChildren == 1) "1 update" else "$activeChildren updates")
            .setGroup(GROUP_KEY)
            .setGroupSummary(true)
            .setAutoCancel(false)
            .setContentIntent(openIntent)
            .build()
        manager.notify(SUMMARY_NOTIFICATION_ID, summary)
    }

    /** The person's avatar for notifications (never the entry writer's):
     * the owner's photo under Share As Me (fetched through the shared
     * cached loader), otherwise locally drawn initials of the displayed
     * person name - which for the owner is always the person's own. */
    private suspend fun avatarLargeIcon(person: Person): Bitmap {
        if (person.showsOwnerPhoto) {
            val photo = loadCachedBitmap(applicationContext, person.ownerPhotoUrl)?.asAndroidBitmap()
            if (photo != null) {
                val side = minOf(photo.width, photo.height).coerceAtLeast(1)
                val cropped = Bitmap.createBitmap(
                    photo,
                    (photo.width - side) / 2,
                    (photo.height - side) / 2,
                    side,
                    side,
                )
                return if (side == LARGE_ICON_SIZE) cropped else Bitmap.createScaledBitmap(cropped, LARGE_ICON_SIZE, LARGE_ICON_SIZE, true)
            }
        }
        return avatarBitmap(avatarInitials(person.effectiveDisplayName).ifBlank { "?" })
    }

    companion object {
        const val EXTRA_PERSON_ID = "personId"
        private const val GROUP_KEY = "entry_updates_group"
        private const val NOTIFICATION_HISTORY_PREFS = "entry_notif_history"
        private const val MAX_HISTORY_MESSAGES = 25
        private const val SUMMARY_NOTIFICATION_ID = 424242
        private const val LARGE_ICON_SIZE = 192
        private const val KEY_PERSON_ID = "person_id"
        private const val KEY_ACTOR_NAME = "actor_name"

        /** Coalesces bursts per person: only the latest queued pull runs. */
        fun enqueue(context: Context, personId: String, actorName: String? = null) {
            val input = Data.Builder()
                .putString(KEY_PERSON_ID, personId)
                .putString(KEY_ACTOR_NAME, actorName)
                .build()
            val request = OneTimeWorkRequestBuilder<SyncWorker>()
                .setInputData(input)
                .setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build())
                .build()
            WorkManager.getInstance(context)
                .enqueueUniqueWork("sync-$personId", ExistingWorkPolicy.APPEND_OR_REPLACE, request)
        }
    }
}
