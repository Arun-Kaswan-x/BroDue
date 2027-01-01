// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data

import android.content.Context

/** Seen state per person, used for unseen-entry badges: a last-viewed
 * watermark plus individually seen entry ids (recorded only once an entry
 * has actually been scrolled into view on the person's page). */
object SeenStore {
    private const val PREFS = "brodu_seen"

    fun load(context: Context, personKey: String): Long =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getLong("seen_$personKey", 0L)

    fun save(context: Context, personKey: String, timereal: Long) {
        if (timereal <= load(context, personKey)) return
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putLong("seen_$personKey", timereal)
            .apply()
    }

    fun loadLastBalance(context: Context, personKey: String): Long? =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getLong("balance_$personKey", Long.MIN_VALUE)
            .takeIf { it != Long.MIN_VALUE }

    fun saveLastBalance(context: Context, personKey: String, balance: Long) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putLong("balance_$personKey", balance)
            .apply()
    }

    fun loadIds(context: Context, personKey: String): Set<String> =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getStringSet("seen_ids_$personKey", emptySet())?.toSet().orEmpty()

    fun addSeenIds(context: Context, personKey: String, ids: Set<String>) {
        if (ids.isEmpty() || personKey.isBlank()) return
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putStringSet("seen_ids_$personKey", loadIds(context, personKey) + ids)
            .apply()
    }
}

/** Whether this entry is unseen for [uid]: authored by someone else, saved
 * after the last visit at [seenAt], and not individually marked seen in
 * [seenIds] (entries become seen only once scrolled into view). */
fun Transaction.isUnseenBy(uid: String?, seenAt: Long, seenIds: Set<String> = emptySet()): Boolean =
    !uid.isNullOrBlank() && createdBy.isNotBlank() && createdBy != uid &&
        timereal > seenAt && identityKey() !in seenIds
