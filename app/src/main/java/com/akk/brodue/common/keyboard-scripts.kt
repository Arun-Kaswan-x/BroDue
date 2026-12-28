// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.common

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalFocusManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class KeyboardScripts(
    val sheetFocusManager: FocusManager,
    val amountFocus: FocusRequester,
    val noteFocus: FocusRequester,
    val focusScope: CoroutineScope,
) {
    fun requestAmountFocusAfterDelay(delayMs: Long = 0) {
        focusScope.launch {
            if (delayMs > 0) delay(delayMs)
            amountFocus.requestFocus()
        }
    }

    /** Focus the amount field immediately, no delay (call when the drawer is fully open). */
    fun requestAmountFocus() {
        focusScope.launch { amountFocus.requestFocus() }
    }

    fun amountModifier(): Modifier = Modifier.focusRequester(amountFocus)

    fun noteModifier(): Modifier = Modifier.focusRequester(noteFocus)
}

@Composable
fun rememberKeyboardScripts(): KeyboardScripts {
    val sheetFocusManager = LocalFocusManager.current
    val amountFocus = remember { FocusRequester() }
    val noteFocus = remember { FocusRequester() }
    val focusScope = rememberCoroutineScope()
    return remember(sheetFocusManager, amountFocus, noteFocus, focusScope) {
        KeyboardScripts(sheetFocusManager, amountFocus, noteFocus, focusScope)
    }
}
