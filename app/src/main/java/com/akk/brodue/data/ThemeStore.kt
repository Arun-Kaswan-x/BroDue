// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data

import android.content.Context
import com.akk.brodue.theme.ThemeSetting

object ThemeStore {
    private const val PREFS = "brodu_theme"
    private const val KEY = "theme"
    private const val KEY_AMOLED_BLACK = "amoledBlack"

    fun load(context: Context): ThemeSetting? = when (
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, null)
    ) {
        ThemeSetting.FollowSystem.name -> ThemeSetting.FollowSystem
        ThemeSetting.Light.name -> ThemeSetting.Light
        ThemeSetting.Dark.name -> ThemeSetting.Dark
        // Backward compatibility with older saved AppTheme names. Legacy
        // "Amoled" installs become Dark (see loadAmoledBlack migration).
        "Light" -> ThemeSetting.Light
        "Dark" -> ThemeSetting.Dark
        "Amoled" -> ThemeSetting.Dark
        else -> null
    }

    fun save(context: Context, theme: ThemeSetting) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY, theme.name)
            .apply()
    }

    // Pure-black Dark variant (Settings > Amoled Black). Until first toggled,
    // legacy installs saved with the old "Amoled" theme count as enabled.
    fun loadAmoledBlack(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        if (prefs.contains(KEY_AMOLED_BLACK)) return prefs.getBoolean(KEY_AMOLED_BLACK, false)
        return prefs.getString(KEY, null) == "Amoled"
    }

    fun saveAmoledBlack(context: Context, enabled: Boolean) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putBoolean(KEY_AMOLED_BLACK, enabled)
            .apply()
    }
}
