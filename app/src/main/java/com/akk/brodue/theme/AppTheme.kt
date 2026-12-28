// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import ui.feice.mochi.ios.IosPalette
import ui.feice.mochi.ios.LocalIosPalette
import ui.feice.mochi.ios.iosColorScheme
import ui.feice.mochi.ios.iosControlPalette
import ui.feice.mochi.theme.MochiMaterials
import ui.feice.mochi.theme.mochiGlassMaterials
import ui.feice.mochi.theme.MochiGlass
import ui.feice.mochi.theme.MochiGlassDefaults
import ui.feice.mochi.theme.MochiGlassStyle
import ui.feice.mochi.theme.MochiScrollEdge
import ui.feice.mochi.theme.MochiTopBarStyle
import androidx.compose.animation.core.spring
import ui.feice.mochi.anim.MochiMotions
import ui.feice.mochi.theme.LocalMochiControlPalette
import ui.feice.mochi.theme.LocalMochiReflowSpec
import ui.feice.mochi.theme.MochiTheme
import ui.feice.mochi.theme.defaultMotionScheme
import ui.feice.mochi.theme.defaultShapes
import ui.feice.mochi.theme.defaultTextStyles

// Reflow spring matching the mochi demo app's root configuration:
// critically damped (0.35s response), for smoother place-change
// animation in lists.
private val AppReflowSpring = spring<Float>(
    dampingRatio = 1f,
    stiffness = MochiMotions.stiffnessFor(0.35f),
    visibilityThreshold = 0.0005f,
)

enum class AppTheme {
    Light,
    Dark,
}

enum class ThemeSetting {
    FollowSystem,
    Light,
    Dark,
}

@Composable
fun BroDueTheme(
    theme: AppTheme,
    liquidGlass: Boolean = true,
    frostedGlass: Boolean = false,
    topBarStyle: MochiTopBarStyle = MochiTopBarStyle.TranslucentFade,
    // Dark only: keep the base palette's pure black instead of the usual
    // near-black (0C0C0D) override below.
    amoledBlack: Boolean = false,
    content: @Composable () -> Unit,
) {
    val isDark = theme != AppTheme.Light
    val baseColors = iosColorScheme(isDark = isDark, highContrast = false)
    val colors = if (theme == AppTheme.Dark && !amoledBlack) {
        baseColors.copy(
            background = Color(0xFF0C0C0D),
            surface = Color(0xFF0C0C0D),
            surfaceDim = Color(0xFF0C0C0D),
            surfaceContainerLowest = Color(0xFF0C0C0D),
        )
    } else {
        baseColors
    }

    // Materials like the mochi demo (demoMaterials, phone path): no glass
    // fills when glass is off; otherwise mochiGlassMaterials as-is.
    // Scroll edge applies even with glass off (Translucent Fade default),
    // otherwise mochi falls back to its solid fade.
    val scrollEdge = MochiScrollEdge.of(topBarStyle)
    val glassMaterial = if (frostedGlass) MochiGlass(style = MochiGlassStyle.Frosted) else MochiGlassDefaults.Regular
    val materials = if (!liquidGlass) {
        MochiMaterials(scrollEdge = scrollEdge)
    } else {
        mochiGlassMaterials(glassMaterial, scrollEdge = scrollEdge)
    }

    CompositionLocalProvider(
        LocalMochiControlPalette provides iosControlPalette(isDark = isDark, highContrast = false),
        LocalIosPalette provides IosPalette.of(isDark = isDark, highContrast = false),
        LocalMochiReflowSpec provides AppReflowSpring,
    ) {
        MochiTheme(
            colors = colors,
            textStyles = defaultTextStyles(),
            shapes = defaultShapes(),
            motionScheme = defaultMotionScheme(),
            materials = materials,
        ) {
            // SDR script (theme/KeepSdrWindow.kt): remove file + this call to revert.
            KeepSdrWindow()
            content()
        }
    }
}
