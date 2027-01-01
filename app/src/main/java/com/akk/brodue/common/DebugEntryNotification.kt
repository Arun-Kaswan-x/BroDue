// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.common

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.os.Build
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.app.NotificationCompat
import androidx.core.app.Person
import androidx.core.graphics.drawable.IconCompat
import com.akk.brodue.BuildConfig
import com.akk.brodue.MainActivity
import com.akk.brodue.R
import kotlinx.coroutines.launch
import ui.feice.mochi.basic.MochiButton
import ui.feice.mochi.basic.MochiButtonDefaults
import ui.feice.mochi.basic.MochiButtonStyle
import ui.feice.mochi.basic.Text
import ui.feice.mochi.icons.MochiIonicon
import ui.feice.mochi.theme.MochiTheme

/**
 * Debug-only preview of the entry-update notification for the entry being
 * viewed or edited. Mirrors the real WhatsApp-style notification: the
 * message row carries the person's avatar (the owner's profile photo under
 * Share As Me when [photoUrl] is supplied, otherwise drawn initials), never
 * the writer's. Nothing here runs in release builds. To remove this feature,
 * delete this file and its single call site in TransactionSheetPage.
 */
@Composable
fun DebugEntryNotificationButton(
    title: String,
    isReceive: Boolean,
    amountText: String,
    note: String,
    photoUrl: String = "",
) {
    if (!BuildConfig.DEBUG) return
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    MochiButton(
        onClick = {
            scope.launch {
                postDebugNotification(context, title, isReceive, amountText, note, photoUrl)
            }
        },
        colors = MochiButtonDefaults.colors(MochiButtonStyle.Tonal),
        modifier = Modifier.fillMaxWidth(),
    ) {
        MochiIonicon("notifications-outline", size = 20.dp)
        Spacer(Modifier.width(8.dp))
        Text(
            text = "Show notification (debug)",
            style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.Bold),
            minFontScale = 0.99f,
        )
    }
}

private const val DEBUG_CHANNEL_ID = "entry_updates"
private const val DEBUG_GROUP_KEY = "entry_updates_group"
private const val DEBUG_SUMMARY_ID = 424242
private const val DEBUG_NOTIFICATION_ID = 770001

private suspend fun postDebugNotification(
    context: Context,
    title: String,
    isReceive: Boolean,
    amountText: String,
    note: String,
    photoUrl: String,
) {
    val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        // Same channel and heads-up importance as the real notifications.
        val existing = manager.getNotificationChannel(DEBUG_CHANNEL_ID)
        if (existing == null || existing.importance != NotificationManager.IMPORTANCE_HIGH) {
            manager.deleteNotificationChannel(DEBUG_CHANNEL_ID)
            manager.createNotificationChannel(
                NotificationChannel(DEBUG_CHANNEL_ID, "Entry updates", NotificationManager.IMPORTANCE_HIGH),
            )
        }
    }
    val label = if (isReceive) "Received: $amountText" else "Gave: -$amountText"
    val text = label + if (note.isNotBlank()) " · ${note.trim()}" else ""
    val line = "$title: $text"

    val intent = Intent(context, MainActivity::class.java).apply {
        flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
    }
    val pendingIntent = PendingIntent.getActivity(
        context,
        DEBUG_NOTIFICATION_ID,
        intent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
    )
    val personAvatar = debugPersonAvatar(context, title, photoUrl)
    val sender = Person.Builder()
        .setName(title)
        .setIcon(IconCompat.createWithBitmap(personAvatar))
        .build()
    val messagingStyle = NotificationCompat.MessagingStyle(Person.Builder().setName("You").build())
        .setGroupConversation(true)
        .addMessage(text, System.currentTimeMillis(), sender)
    val notification = NotificationCompat.Builder(context, DEBUG_CHANNEL_ID)
        .setSmallIcon(R.mipmap.ic_launcher)
        .setLargeIcon(personAvatar)
        .setContentText(line)
        .setGroup(DEBUG_GROUP_KEY)
        .setAutoCancel(true)
        .setContentIntent(pendingIntent)
        .setStyle(messagingStyle)
        .addAction(NotificationCompat.Action.Builder(R.mipmap.ic_launcher, "Open", pendingIntent).build())
        .build()
    manager.notify(DEBUG_NOTIFICATION_ID, notification)
    updateDebugGroupSummary(context, manager, pendingIntent)
}

private fun updateDebugGroupSummary(context: Context, manager: NotificationManager, openIntent: PendingIntent) {
    val activeChildren = manager.activeNotifications.count { status ->
        status.notification.group == DEBUG_GROUP_KEY &&
            status.notification.flags and Notification.FLAG_GROUP_SUMMARY == 0
    }
    if (activeChildren <= 1) {
        manager.cancel(DEBUG_SUMMARY_ID)
        return
    }
    val summary = NotificationCompat.Builder(context, DEBUG_CHANNEL_ID)
        .setSmallIcon(R.mipmap.ic_launcher)
        .setContentTitle("BroDue")
        .setContentText(if (activeChildren == 1) "1 update" else "$activeChildren updates")
        .setGroup(DEBUG_GROUP_KEY)
        .setGroupSummary(true)
        .setAutoCancel(false)
        .setContentIntent(openIntent)
        .build()
    manager.notify(DEBUG_SUMMARY_ID, summary)
}

private suspend fun debugPersonAvatar(context: Context, title: String, photoUrl: String): Bitmap {
    if (photoUrl.isNotBlank()) {
        val photo = loadCachedBitmap(context, photoUrl)?.asAndroidBitmap()
        if (photo != null) {
            val side = minOf(photo.width, photo.height).coerceAtLeast(1)
            val cropped = Bitmap.createBitmap(
                photo,
                (photo.width - side) / 2,
                (photo.height - side) / 2,
                side,
                side,
            )
            return if (side == 192) cropped else Bitmap.createScaledBitmap(cropped, 192, 192, true)
        }
    }
    return avatarBitmap(avatarInitials(title).ifBlank { "?" })
}


