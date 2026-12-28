// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.animation.core.spring
import ui.feice.mochi.anim.MochiMotions
import ui.feice.mochi.ios.Ios
import ui.feice.mochi.theme.LocalMochiReflowSpec
import ui.feice.mochi.theme.MochiGlass
import ui.feice.mochi.theme.MochiGlassDefaults
import ui.feice.mochi.theme.MochiGlassStyle
import ui.feice.mochi.theme.MochiMaterials
import ui.feice.mochi.theme.MochiLooks
import ui.feice.mochi.theme.MochiScrollEdge
import ui.feice.mochi.theme.MochiTheme
import ui.feice.mochi.theme.MochiTopBarStyle
import ui.feice.mochi.theme.mochiGlassMaterials

// Reflow spring matching the mochi demo app's root configuration:
// critically damped (0.35s response), for smoother place-change
// animation in lists.
private val AppReflowSpring = spring<Float>(
    dampingRatio = 1f,
    stiffness = MochiMotions.stiffnessFor(0.35f),
    visibilityThreshold = 0.0005f,
)

enum class ThemeSetting {
    FollowSystem,
    Light,
    Dark,
}

@Composable
fun BroDueTheme(
    isDark: Boolean,
    liquidGlass: Boolean = true,
    frostedGlass: Boolean = false,
    topBarStyle: MochiTopBarStyle = MochiTopBarStyle.TranslucentFade,
    // Dark page background: null lets the look's colors decide (the iOS
    // look defaults to pure black); an explicit value is the user's toggle.
    pureBlackDark: Boolean? = null,
    content: @Composable () -> Unit,
) {
    val glassMaterial = if (frostedGlass) MochiGlass(style = MochiGlassStyle.Frosted) else MochiGlassDefaults.Regular
    // Materials like the mochi demo (demoMaterials, phone path): no glass
    // fills when glass is off; otherwise mochiGlassMaterials as-is.
    // Scroll edge applies even with glass off (Translucent Fade default),
    // otherwise mochi falls back to its solid fade.
    val scrollEdge = MochiScrollEdge.of(topBarStyle)
    val materials = if (!liquidGlass) {
        MochiMaterials(scrollEdge = scrollEdge)
    } else {
        mochiGlassMaterials(glassMaterial, scrollEdge = scrollEdge)
    }
    val look = MochiLooks.Ios.customize {
        this.pureBlackDark = pureBlackDark
        glass = if (liquidGlass) glassMaterial else null
        topBar = topBarStyle
    }

    CompositionLocalProvider(
        LocalMochiReflowSpec provides AppReflowSpring,
    ) {
        MochiTheme(
            look = look,
            isDark = isDark,
            materials = materials,
        ) {
            // SDR script (theme/KeepSdrWindow.kt): remove file + this call to revert.
            KeepSdrWindow()
            content()
        }
    }
}
