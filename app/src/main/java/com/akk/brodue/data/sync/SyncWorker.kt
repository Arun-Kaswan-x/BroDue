// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data.sync

import android.app.ActivityManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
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
import com.akk.brodue.data.PersonStore
import com.akk.brodue.model.effectiveDisplayName
import com.akk.brodue.pages.formatAmountInput
import com.akk.brodue.pages.minorUnitsToAmount

/**
 * Background delta pull for one synced person, enqueued by an FCM data
 * message. Pulls only entries newer than the stored cursor (one indexed
 * query server-side), applies them locally, then — only when the app is in
 * the background — posts a grouped per-entry notification.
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
                        postNotification(personId, person.effectiveDisplayName, person.currency, outcome, inputData.getString(KEY_ACTOR_NAME))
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

    private fun postNotification(
        personId: String,
        groupName: String,
        currency: String,
        outcome: SyncManager.PullOutcome,
        actorName: String?,
    ) {
        val context = applicationContext
        val channelId = "entry_updates"
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            manager.createNotificationChannel(
                NotificationChannel(channelId, "Entry updates", NotificationManager.IMPORTANCE_DEFAULT),
            )
        }
        val inbox = NotificationCompat.InboxStyle()
        val prefix = if (actorName.isNullOrBlank()) "" else "$actorName: "
        outcome.changedEntries.forEach { tx ->
            val amountText = "${currency.ifBlank { "₹" }}${formatAmountInput(minorUnitsToAmount(tx.amount))}"
            val label = if (tx.type == "Receive") "Received $amountText" else "Gave $amountText"
            inbox.addLine(prefix + label + if (tx.note.isNotBlank()) " · ${tx.note}" else "")
        }
        outcome.deletedIds.forEach { inbox.addLine(prefix + "Deleted an entry") }
        val total = outcome.changedEntries.size + outcome.deletedIds.size
        inbox.setSummaryText(if (total == 1) "1 update" else "$total updates")

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
            putExtra(EXTRA_PERSON_ID, personId)
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            personId.hashCode(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(groupName)
            .setContentText(if (total == 1) "1 update" else "$total updates")
            .setStyle(inbox)
            .setGroup(personId)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .build()
        manager.notify(personId.hashCode(), notification)
    }

    companion object {
        const val EXTRA_PERSON_ID = "personId"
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
