// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import ui.feice.mochi.navigation.MochiNavigator

/** Central route names for the root NavHost (mirrors the mochi demo's navigation placement). */
object BroDueRoutes {
    const val Home = "home"
    const val Person = "person"
    const val Settings = "settings"
}

/**
 * Page-facing navigation actions. Only the operations pages may emit live
 * here; the stack and transition animation stay with the root host, which
 * provides the implementation via [LocalBroDueNavigation].
 */
@Stable
interface BroDueNavigation {
    fun open(route: String)
    fun back()
}

/** The root-provided [BroDueNavigation], or null outside the app root. */
val LocalBroDueNavigation = staticCompositionLocalOf<BroDueNavigation?> { null }

@Composable
fun rememberBroDueNavigation(): BroDueNavigation? {
    val nav = MochiNavigator.current
    return remember(nav) {
        nav?.let { navigator ->
            object : BroDueNavigation {
                override fun open(route: String) {
                    if (navigator.current != route) navigator.push(route)
                }

                override fun back() {
                    navigator.pop()
                }
            }
        }
    }
}
