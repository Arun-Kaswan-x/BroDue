// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data

import android.content.Context

/**
 * Persists the last found update (version tag, changelog body, APK URL) so the
 * next app launch can show the update drawer from cache without rechecking.
 * Cleared once the installed version is no longer older than the cached tag.
 */
object UpdateCacheStore {
    private const val PREFS = "brodue_update_cache"
    private const val KEY_TAG = "tag"
    private const val KEY_BODY = "body"
    private const val KEY_APK_URL = "apkUrl"
    private const val KEY_DOWNLOADED_TAG = "downloadedTag"

    fun load(context: Context): Triple<String, String, String?>? {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val tag = prefs.getString(KEY_TAG, null) ?: return null
        return Triple(tag, prefs.getString(KEY_BODY, "") ?: "", prefs.getString(KEY_APK_URL, null))
    }

    fun save(context: Context, tag: String, body: String, apkUrl: String?) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_TAG, tag)
            .putString(KEY_BODY, body)
            .putString(KEY_APK_URL, apkUrl)
            .apply()
    }

    // Tag of the APK already downloaded to the cache (so a relaunch can show
    // Install directly); only matches when it equals the cached release tag.
    fun saveDownloadedTag(context: Context, tag: String) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_DOWNLOADED_TAG, tag)
            .apply()
    }

    fun loadDownloadedTag(context: Context): String? =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY_DOWNLOADED_TAG, null)

    fun clear(context: Context) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().clear().apply()
    }
}
