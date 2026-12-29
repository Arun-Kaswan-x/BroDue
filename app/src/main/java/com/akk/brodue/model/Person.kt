// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.model

import com.akk.brodue.data.Transaction

data class Person(
    val name: String,
    val mobile: String,
    val currency: String = "₹",
    val archived: Boolean = false,
    val favorite: Boolean = false,
    val id: String = "",
    // Opt-in from the person's Sync action: this person (and only this one)
    // is marked to be uploaded/kept in sync with the owner's account.
    val syncEnabled: Boolean = false,
    // Last server version this device has seen for this person (delta cursor).
    val syncVersion: Long = 0L,
    // This device user's membership on the server for this synced person:
    // "" = local-only/unknown (may add), "owner", or "member" + permission flags.
    val myRole: String = "",
    val myCanCreate: Boolean = false,
    val myEditScope: Int = 0,
    val myCanManageMembers: Boolean = false,
)

/** Whether this device's user may add entries to this person. */
val Person.canAddEntries: Boolean
    get() = !syncEnabled || myRole.isBlank() || myRole == "owner" || myCanCreate

/**
 * Whether this device's user owns this person for UI purposes: local persons
 * always, synced owners always, legacy synced rows (role not yet recorded)
 * are treated as owner (they were synced by this device's account).
 */
val Person.isSyncOwner: Boolean
    get() = !syncEnabled || myRole.isBlank() || myRole == "owner"

/** Whether this device's user may edit/delete [tx] under their entry scope. */
fun Person.canEditEntry(tx: Transaction, currentUid: String?): Boolean {
    if (!syncEnabled || isSyncOwner) return true
    return when (myEditScope) {
        2 -> true
        1 -> !currentUid.isNullOrBlank() && (tx.createdBy.isBlank() || tx.createdBy == currentUid)
        else -> false
    }
}

// Stable identity: the unique id (falls back to name|mobile for un-migrated records).
// Persons may share the exact same name (and even mobile); ids keep them separate.
val Person.key: String get() = id.ifBlank { "$name|$mobile" }
