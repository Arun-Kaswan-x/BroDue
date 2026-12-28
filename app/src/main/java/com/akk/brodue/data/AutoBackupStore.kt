// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data

import android.content.Context

// Auto-backup preferences (Settings > Backup > Auto Backup).
object AutoBackupStore {
    private const val PREFS = "brodu_autobackup"
    private const val ENABLED = "enabled"
    private const val INTERVAL_HOURS = "interval_hours"
    private const val KEEP_COUNT = "keep_count"
    private const val LAST_AT = "last_at"

    // On by default: a fresh install starts with auto-backup enabled.
    fun loadEnabled(context: Context): Boolean =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getBoolean(ENABLED, true)

    fun saveEnabled(context: Context, enabled: Boolean) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putBoolean(ENABLED, enabled)
            .apply()
    }

    fun loadIntervalHours(context: Context): Int =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getInt(INTERVAL_HOURS, 12)

    fun saveIntervalHours(context: Context, hours: Int) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putInt(INTERVAL_HOURS, hours)
            .apply()
    }

    // 0 = keep all backups.
    fun loadKeepCount(context: Context): Int =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getInt(KEEP_COUNT, 6)

    fun saveKeepCount(context: Context, keep: Int) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putInt(KEEP_COUNT, keep)
            .apply()
    }

    fun loadLastAt(context: Context): Long =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getLong(LAST_AT, 0L)

    fun touch(context: Context, at: Long = System.currentTimeMillis()) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putLong(LAST_AT, at)
            .apply()
    }
}
