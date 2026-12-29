// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data.sync

import android.content.Context
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/**
 * Receives FCM data messages from the sync Worker. Entry-change messages
 * only wake a unique background pull for that person (SyncWorker); the
 * notification itself is posted by the worker after the delta is stored.
 */
class PushService : FirebaseMessagingService() {

    override fun onMessageReceived(message: RemoteMessage) {
        val personId = message.data["personId"].takeUnless { it.isNullOrBlank() } ?: return
        SyncWorker.enqueue(applicationContext, personId, message.data["actorName"])
    }

    override fun onNewToken(token: String) {
        getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString(KEY_TOKEN, token).apply()
        serviceScope.launch { SyncManager.registerDevice(applicationContext, token) }
    }

    companion object {
        const val PREFS = "syncmeta"
        const val KEY_TOKEN = "fcm_token"
        private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    }
}
