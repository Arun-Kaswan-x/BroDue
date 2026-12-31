// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.auth

import android.app.Activity
import android.content.Context
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.Credential
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.NoCredentialException
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.akk.brodue.data.sync.SyncManager
import com.google.firebase.auth.GoogleAuthProvider
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.suspendCancellableCoroutine

/** Snapshot of the signed in Google account, safe to pass around the UI. */
data class AccountInfo(
    val uid: String,
    val name: String? = null,
    val email: String? = null,
    val photoUrl: String? = null,
)

fun FirebaseUser.toAccountInfo(): AccountInfo = AccountInfo(
    uid = uid,
    name = displayName,
    email = email,
    photoUrl = photoUrl?.toString(),
)

/**
 * Google sign-in through Firebase Auth.
 *
 * One tap starts Credential Manager. Returning users go straight through when
 * Google already authorized BroDue; first sign-in shows the account picker.
 * Firebase then keeps the session and refreshes its ID token on its own, so
 * later calls (including future backend calls) need no user interaction.
 *
 * Backend contract for the future Cloudflare Worker: the app sends the
 * Firebase ID token from [idToken] in the Authorization header over HTTPS.
 * The Worker must verify the RS256 signature against the securetoken keys,
 * check iss is https://securetoken.google.com/akk-brodue, aud is akk-brodue
 * and the token is not expired, then use sub as the uid. Never trust a uid
 * sent in the request body or query; scope every database row by the
 * verified sub.
 */
object AuthManager {

    private val auth: FirebaseAuth
        get() = FirebaseAuth.getInstance()

    fun currentAccount(): AccountInfo? = auth.currentUser?.toAccountInfo()

    /** Notifies [listener] on sign-in/sign-out (not token refresh). Returns a remover. */
    fun addAuthStateListener(listener: (AccountInfo?) -> Unit): () -> Unit {
        val authListener = FirebaseAuth.AuthStateListener { firebaseAuth ->
            listener(firebaseAuth.currentUser?.toAccountInfo())
        }
        auth.addAuthStateListener(authListener)
        return { auth.removeAuthStateListener(authListener) }
    }

    suspend fun signInWithGoogle(activity: Activity): AccountInfo {
        val serverClientId = webClientId(activity)
        if (serverClientId.isBlank()) {
            throw IllegalStateException("Google sign-in is not set up yet")
        }
        val manager = CredentialManager.create(activity)
        val credential = try {
            try {
                manager.getCredential(activity, request(serverClientId, authorizedOnly = true)).credential
            } catch (e: NoCredentialException) {
                // First sign-in on this device: no authorized account to reuse yet.
                manager.getCredential(activity, request(serverClientId, authorizedOnly = false)).credential
            }
        } catch (e: GetCredentialCancellationException) {
            throw CancellationException("Sign-in cancelled")
        }

        signInToFirebase(googleIdToken(credential))
        return currentAccount() ?: throw IllegalStateException("Couldn't sign in with Google")
    }

    suspend fun signOut(context: Context) {
        // Synced persons turn into frozen temp copies first, so nothing
        // cloud-backed stays live (or editable) while signed out.
        SyncManager.freezeSyncedPersons(context)
        auth.signOut()
        try {
            CredentialManager.create(context).clearCredentialState(ClearCredentialStateRequest())
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            // The Firebase session is already gone; a stale picker entry is cosmetic.
        }
    }

    /**
     * Firebase ID token for backend calls. Send it as a Bearer token over
     * HTTPS; force a refresh only when the backend rejects an expired one.
     */
    suspend fun idToken(forceRefresh: Boolean = false): String? {
        val user = auth.currentUser ?: return null
        return suspendCancellableCoroutine { cont ->
            user.getIdToken(forceRefresh).addOnCompleteListener { task ->
                if (cont.isActive) {
                    if (task.isSuccessful) {
                        cont.resume(task.result?.token)
                    } else {
                        cont.resumeWithException(
                            task.exception ?: IllegalStateException("Couldn't get an ID token"),
                        )
                    }
                }
            }
        }
    }

    private fun webClientId(context: Context): String {
        // The google-services plugin puts the Web OAuth client id in a string
        // resource once Google sign-in is enabled for the Firebase project.
        // Reading it by name keeps this build working until that resource
        // exists, and signInWithGoogle then reports the setup error instead
        // of failing to compile.
        val resId = context.resources.getIdentifier("default_web_client_id", "string", context.packageName)
        return if (resId != 0) context.getString(resId) else ""
    }

    private fun request(serverClientId: String, authorizedOnly: Boolean): GetCredentialRequest {
        val option = GetGoogleIdOption.Builder()
            .setServerClientId(serverClientId)
            .setFilterByAuthorizedAccounts(authorizedOnly)
            .build()
        return GetCredentialRequest.Builder().addCredentialOption(option).build()
    }

    private fun googleIdToken(credential: Credential): String {
        if (credential is CustomCredential &&
            credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
        ) {
            return GoogleIdTokenCredential.createFrom(credential.data).idToken
        }
        throw IllegalStateException("Couldn't sign in with Google")
    }

    private suspend fun signInToFirebase(googleIdToken: String) {
        val credential = GoogleAuthProvider.getCredential(googleIdToken, null)
        suspendCancellableCoroutine<Unit> { cont ->
            auth.signInWithCredential(credential).addOnCompleteListener { task ->
                if (cont.isActive) {
                    if (task.isSuccessful) {
                        cont.resume(Unit)
                    } else {
                        cont.resumeWithException(
                            task.exception ?: IllegalStateException("Couldn't sign in with Google"),
                        )
                    }
                }
            }
        }
    }
}
