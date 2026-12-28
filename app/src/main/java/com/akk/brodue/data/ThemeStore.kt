// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data

import android.content.Context
import com.akk.brodue.theme.ThemeSetting

object ThemeStore {
    private const val PREFS = "brodu_theme"
    private const val KEY = "theme"
    private const val KEY_PURE_BLACK_DARK = "pureBlackDark"
    private const val KEY_LEGACY_AMOLED_BLACK = "amoledBlack"

    fun load(context: Context): ThemeSetting? = when (
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, null)
    ) {
        ThemeSetting.FollowSystem.name -> ThemeSetting.FollowSystem
        ThemeSetting.Light.name -> ThemeSetting.Light
        ThemeSetting.Dark.name -> ThemeSetting.Dark
        // Backward compatibility with older saved AppTheme names. Legacy
        // "Amoled" installs become Dark (see loadPureBlackDark migration).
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

    // Pure black page backgrounds in Dark (Settings > Pure black background).
    // Null means the theme colors decide (the iOS look defaults to pure
    // black); a stored value is the user's explicit toggle choice. Legacy
    // installs saved with the old "Amoled" theme or Amoled Black toggle
    // count as explicit choices.
    fun loadPureBlackDark(context: Context): Boolean? {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        if (prefs.contains(KEY_PURE_BLACK_DARK)) return prefs.getBoolean(KEY_PURE_BLACK_DARK, false)
        if (prefs.contains(KEY_LEGACY_AMOLED_BLACK)) return prefs.getBoolean(KEY_LEGACY_AMOLED_BLACK, false)
        return if (prefs.getString(KEY, null) == "Amoled") true else null
    }

    fun savePureBlackDark(context: Context, enabled: Boolean) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putBoolean(KEY_PURE_BLACK_DARK, enabled)
            .remove(KEY_LEGACY_AMOLED_BLACK)
            .apply()
    }
}
