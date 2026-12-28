// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.theme

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.pm.ActivityInfo
import android.os.Build
import android.view.View
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView

/**
 * Self-contained SDR script: keeps the window in the default (SDR) color mode
 * even though MochiTheme requests wide color gamut (Display P3).
 *
 * This is the ONLY file implementing it; to remove the behavior entirely,
 * delete this file and the single KeepSdrWindow() call in BroDueTheme.
 */
@Composable
internal fun KeepSdrWindow() {
    val view = LocalView.current
    val context = LocalContext.current
    val configuration = LocalConfiguration.current
    DisposableEffect(view, context, configuration) {
        fun applyDefault() {
            if (Build.VERSION.SDK_INT < 26) return
            val window = view.findActivityWindow() ?: context.findActivity()?.window
            if (window != null && window.colorMode != ActivityInfo.COLOR_MODE_DEFAULT) {
                window.colorMode = ActivityInfo.COLOR_MODE_DEFAULT
            }
        }
        val listener = object : View.OnAttachStateChangeListener {
            override fun onViewAttachedToWindow(v: View) = applyDefault()
            override fun onViewDetachedFromWindow(v: View) = Unit
        }
        view.addOnAttachStateChangeListener(listener)
        applyDefault()
        onDispose { view.removeOnAttachStateChangeListener(listener) }
    }
}

private fun View.findActivityWindow(): android.view.Window? {
    var p = parent
    while (p != null) {
        if (p is androidx.compose.ui.window.DialogWindowProvider) return p.window
        p = p.parent
    }
    return null
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
