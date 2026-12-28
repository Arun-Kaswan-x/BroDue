// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.auth

import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.akk.brodue.icons.ionicons.IonIcons
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import ui.feice.mochi.basic.MochiActivityIndicator
import ui.feice.mochi.basic.MochiButton
import ui.feice.mochi.basic.Text
import ui.feice.mochi.effect.content.MochiBlurCrossfade
import ui.feice.mochi.theme.LocalContentColor
import ui.feice.mochi.theme.MochiTheme
import ui.feice.mochi.theme.emphasized

/** Live signed in account, or null when signed out. */
@Composable
fun rememberAccount(): AccountInfo? {
    var account by remember { mutableStateOf(AuthManager.currentAccount()) }
    DisposableEffect(Unit) {
        val auth = FirebaseAuth.getInstance()
        val listener = object : FirebaseAuth.AuthStateListener {
            override fun onAuthStateChanged(auth: FirebaseAuth) {
                account = AuthManager.currentAccount()
            }
        }
        auth.addAuthStateListener(listener)
        onDispose { auth.removeAuthStateListener(listener) }
    }
    return account
}

/**
 * One-tap Google sign-in button.
 *
 * Returning users sign back in straight away when Google already authorized
 * BroDue; first sign-in shows the Google account picker. Dismissing the
 * picker just resets the button.
 */
@Composable
fun GoogleSignInButton(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val activity = context as? Activity
    val scope = rememberCoroutineScope()
    var busy by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }

    Column(modifier) {
        MochiButton(
            onClick = {
                if (!busy && activity != null) {
                    busy = true
                    error = null
                    scope.launch {
                        try {
                            AuthManager.signInWithGoogle(activity)
                        } catch (e: CancellationException) {
                            // Picker dismissed: nothing to show.
                        } catch (e: IllegalStateException) {
                            error = e.message ?: "Couldn't sign in with Google"
                        } catch (e: Exception) {
                            error = "Couldn't sign in with Google. Try again."
                        } finally {
                            busy = false
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
        ) {
            // Idle and connecting states blur-crossfade inside the button,
            // same pattern as the update button.
            MochiBlurCrossfade(if (busy) "connecting" else "idle") { key ->
                val on = LocalContentColor.current
                if (key == "connecting") {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        MochiActivityIndicator(size = 18.dp, color = on)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            "Connecting...",
                            color = on,
                            style = MochiTheme.textStyles.bodyLarge.emphasized(),
                            minFontScale = 0.99f,
                        )
                    }
                } else {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            imageVector = IonIcons.LogoGoogle,
                            contentDescription = null,
                            colorFilter = ColorFilter.tint(on),
                            modifier = Modifier.size(20.35.dp),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            "Continue with Google",
                            color = on,
                            style = MochiTheme.textStyles.bodyLarge.emphasized(),
                            minFontScale = 0.99f,
                        )
                    }
                }
            }
        }
        error?.let { message ->
            Spacer(Modifier.height(8.dp))
            Text(
                text = message,
                style = MochiTheme.textStyles.footnote,
                color = MochiTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
            )
        }
    }
}
