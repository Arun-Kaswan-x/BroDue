// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.model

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

// Stable identity: the unique id (falls back to name|mobile for un-migrated records).
// Persons may share the exact same name (and even mobile); ids keep them separate.
val Person.key: String get() = id.ifBlank { "$name|$mobile" }
