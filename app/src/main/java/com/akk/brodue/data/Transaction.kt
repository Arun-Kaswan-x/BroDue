// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data

/**
 * One money entry. [amount] is in minor units; [type] is "Send" or "Receive".
 * [timefilled] is the user-chosen entry date/time, [timereal] the actual save
 * time. [category]/[categoryIcon] snapshot the category chosen at save time.
 * [id] is the entry's stable identity (UUIDv7, assigned once at creation and
 * preserved across edits) used for sync; [timereal] is display/sort time only.
 */

data class Transaction(
    val type: String,
    val amount: Long,
    val note: String,
    val timefilled: Long = 0L,
    val timereal: Long = 0L,
    val category: String = "",
    val categoryIcon: String = "",
    val id: String = "",
    // Server-set author uid ("" for legacy/local entries): drives edit-own scope.
    val createdBy: String = "",
    // Author's account display name/photo (from the server author join, or
    // the signed-in account for locally created entries); "" = unknown.
    val createdByName: String = "",
    val createdByPhotoUrl: String = "",
    // Last editor (uid + display identity); equals the author until someone edits.
    val updatedBy: String = "",
    val updatedByName: String = "",
    val updatedByPhotoUrl: String = "",
)

/** Stable entry identity for lazy-list keys and edit/delete matching: the
 * entry id, falling back to the save timestamp for legacy entries without one. */
fun Transaction.identityKey(): String = id.ifBlank { "t$timereal" }
