// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data

import android.content.Context
import ui.feice.mochi.theme.MochiTopBarStyle

/** Appearance preferences shown in Settings > Appearance. */
data class AppearanceSettings(
    val predictiveBack: Boolean = true,
    val frostedGlass: Boolean = false,
    val topBarStyle: MochiTopBarStyle = MochiTopBarStyle.TranslucentFade,
)

object AppearanceStore {
    private const val PREFS = "brodue_appearance"
    private const val PREDICTIVE_BACK = "predictiveBack"
    private const val FROSTED_GLASS = "frostedGlass"
    private const val TOP_BAR_STYLE = "topBarStyle"

    fun load(context: Context): AppearanceSettings {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val styleName = prefs.getString(TOP_BAR_STYLE, MochiTopBarStyle.TranslucentFade.name)
        val style = MochiTopBarStyle.entries.firstOrNull { it.name == styleName } ?: MochiTopBarStyle.TranslucentFade
        return AppearanceSettings(
            predictiveBack = prefs.getBoolean(PREDICTIVE_BACK, true),
            frostedGlass = prefs.getBoolean(FROSTED_GLASS, false),
            topBarStyle = style,
        )
    }

    fun savePredictiveBack(context: Context, enabled: Boolean) = save(context) { putBoolean(PREDICTIVE_BACK, enabled) }

    fun saveGlassOptics(context: Context, frosted: Boolean) = save(context) { putBoolean(FROSTED_GLASS, frosted) }

    fun saveTopBarStyle(context: Context, style: MochiTopBarStyle) = save(context) { putString(TOP_BAR_STYLE, style.name) }

    private fun save(context: Context, edit: android.content.SharedPreferences.Editor.() -> Unit) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().apply(edit).apply()
    }
}
