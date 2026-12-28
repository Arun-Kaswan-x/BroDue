// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.common

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshotFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.drop
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.SoftwareKeyboardController
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import ui.feice.mochi.basic.MochiSheetState
import ui.feice.mochi.navigation.MochiNavigator
import ui.feice.mochi.picker.MochiDate
import ui.feice.mochi.picker.MochiTime
import kotlin.math.abs

/**
 * Entry date/time rule: a fresh entry form starts at today + the current time.
 * After a save, the form resets to this fresh state on its next open (exact
 * open moment, rebaselined), while closing without saving keeps the
 * in-progress values untouched.
 */
object EntryDateTimeRule {
    fun freshDate(): MochiDate = MochiDate.today()
    fun freshTime(): MochiTime = MochiTime.now()
}

/**
 * Universal app navigation keyboard rule: whenever a top-level page starts to
 * open or close (root navigator route push/pop, including predictive-back
 * starts), clear focus before the transition can carry a focused field (and
 * its keyboard) into the next page. Place once at the app root, inside the
 * root focus manager's subtree. The initial composition is not a navigation.
 */
@Composable
fun AutoUnfocusOnRootNavigation(navigator: MochiNavigator) {
    val focusManager = LocalFocusManager.current
    // snapshotFlow + distinctUntilChanged: idle cost is zero per frame (no
    // recomposition/snapshot reads while nothing navigates); it wakes once
    // per actual route change.
    LaunchedEffect(navigator) {
        snapshotFlow { navigator.current }
            .distinctUntilChanged()
            .drop(1)
            .collect { focusManager.clearFocus(force = true) }
    }
}

/**
 * Universal drawer keyboard rule: whenever a page inside a drawer starts to
 * open or close (navigator route push/pop), or the drawer itself closes, the
 * currently focused input is unfocused, so the keyboard never lingers across
 * pages. Place once per drawer, inside the sheet's content (sheet inputs are
 * managed by that subcomposition's focus manager, not the page's).
 */
@Composable
fun AutoUnfocusOnPageChange(navigator: MochiNavigator? = null, sheetState: MochiSheetState? = null) {
    val focusManager = LocalFocusManager.current
    if (navigator != null) {
        LaunchedEffect(navigator.current) {
            focusManager.clearFocus(force = true)
        }
    }
    if (sheetState != null) {
        LaunchedEffect(sheetState.isVisible) {
            if (!sheetState.isVisible) focusManager.clearFocus(force = true)
        }
    }
}

// No-op keyboard controller: absorbs hide() calls while searching so the
// title scaffold's drag-dismiss cannot close the keyboard mid-search.
internal object NoOpKeyboardController : SoftwareKeyboardController {
    override fun show() = Unit
    override fun hide() = Unit
}

/**
 * Search auto-focus rule: while the tab-bar search is active, whenever a page
 * (root route change) or any bottom sheet/drawer opens, focus is cleared from
 * the search input so the keyboard hides; search itself stays open with its
 * query intact (focus can be regained by tapping the field again). Scroll-drag
 * dismissal is handled separately by [GatedKeyboardController].
 */
@Composable
fun SearchAutoFocusScript(
    searching: Boolean,
    rootRoute: String?,
    sheetStates: List<MochiSheetState> = emptyList(),
) {
    val focusManager = LocalFocusManager.current
    SearchKeyboardState.blockScrollHides = searching
    fun clearSearchFocus() {
        if (!searching) return
        focusManager.clearFocus(force = true)
    }
    LaunchedEffect(rootRoute) {
        if (searching) clearSearchFocus()
    }
    sheetStates.forEach { state ->
        LaunchedEffect(state.isVisible, searching) {
            if (state.isVisible) clearSearchFocus()
        }
    }
}

// Shared flags between the search script and the gated keyboard controller.
internal object SearchKeyboardState {
    // Set while searching (by the script's composition): scroll-drag hides blocked.
    var blockScrollHides: Boolean = false
    // Kept for compatibility with the gated controller's script-hide bypass;
    // focus-clearing hides now go through the focus manager instead.
    var scriptHide: Boolean = false
}

// Delegates to the real controller unless [blocked] is set (searching), in which
// case hide() is swallowed. Always provided at the same tree position so toggling
// it never rebuilds the subtree underneath (which blinked the tab bar glass).
internal class GatedKeyboardController(
    private val delegate: SoftwareKeyboardController?,
) : SoftwareKeyboardController {
    override fun show() {
        delegate?.show()
    }

    override fun hide() {
        // Swallow scroll-drag dismissal hides while searching; let script/page
        // hides through so opening drawers still closes the keyboard.
        if (SearchKeyboardState.blockScrollHides && !SearchKeyboardState.scriptHide) return
        delegate?.hide()
    }
}

/**
 * Auto-focus rule for a drawer opening animation: returns a modifier to attach
 * to any layout inside the sheet (e.g. a zero-size marker box). When the sheet
 * opens, the spring's per-frame movement decays toward zero as it settles; the
 * moment the movement between layouts drops to ~nothing (after real travel),
 * the target is focused, just before the spring reaches its settle threshold.
 * Purely position-driven: no timers, so it stays correct however long the
 * opening animation actually takes on a given device.
 */
@Composable
fun AutoFocusOnSheetSettle(sheetState: MochiSheetState, focusRequester: FocusRequester): Modifier {
    val density = LocalDensity.current
    val settleDeltaPx = with(density) { 1.dp.toPx() }
    val minTravelPx = with(density) { 100.dp.toPx() }
    val scope = rememberCoroutineScope()
    var armed by remember(sheetState) { mutableStateOf(sheetState.isVisible) }
    var startTop by remember(sheetState) { mutableFloatStateOf(Float.NaN) }
    var lastTop by remember(sheetState) { mutableFloatStateOf(Float.NaN) }
    LaunchedEffect(sheetState.isVisible) {
        if (sheetState.isVisible) {
            armed = true
            startTop = Float.NaN
            lastTop = Float.NaN
        } else {
            armed = false
        }
    }
    return Modifier.onGloballyPositioned { coords ->
        if (!armed) return@onGloballyPositioned
        val top = coords.positionInWindow().y
        if (startTop.isNaN()) startTop = top
        val previous = lastTop
        lastTop = top
        val travelled = abs(top - startTop)
        if (!previous.isNaN() && travelled > minTravelPx && abs(top - previous) <= settleDeltaPx) {
            armed = false
            scope.launch { focusRequester.requestFocus() }
        }
    }
}
