// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data

import android.content.Context

/** Persists the Home sort selection (mode + direction) across app restarts. */
object HomeSortStore {
    private const val PREFS = "brodu_home_sort"
    private const val KEY_MODE = "mode"
    private const val KEY_DESCENDING = "descending"

    fun loadMode(context: Context): Int =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getInt(KEY_MODE, 0).coerceIn(0, 2)

    fun loadDescending(context: Context): Boolean =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getBoolean(KEY_DESCENDING, false)

    fun save(context: Context, mode: Int, descending: Boolean) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putInt(KEY_MODE, mode)
            .putBoolean(KEY_DESCENDING, descending)
            .apply()
    }
}
