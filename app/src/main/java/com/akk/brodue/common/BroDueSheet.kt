// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.common

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import ui.feice.mochi.basic.MochiSheet
import ui.feice.mochi.basic.MochiSheetState
import ui.feice.mochi.navigation.MochiNavigator

/**
 * BroDue's drawer wrapper around [MochiSheet]. The drawer surface uses the app
 * materials (liquid-glass drawer when app-wide Liquid Glass is on).
 * The system navigation bar is never hidden while a drawer is open (`hideNavigationBar = false`).
 */
@Composable
fun BroDueSheet(
    state: MochiSheetState,
    modifier: Modifier = Modifier,
    onDismiss: () -> Unit = {},
    navigator: MochiNavigator? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    MochiSheet(
        state = state,
        modifier = modifier,
        onDismiss = onDismiss,
        navigator = navigator,
        hideNavigationBar = false,
        content = content,
    )
}

/**
 * Rapid-tap guard for in-drawer navigation: pushes [route] only when it is not
 * already the current page, so double/triple taps on a button that opens a page
 * (add/edit/share/graph/category rows…) cannot stack the same page repeatedly.
 */
fun MochiNavigator.pushOnce(route: String) {
    if (current != route) push(route)
}
