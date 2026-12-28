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
)

// Stable identity: the unique id (falls back to name|mobile for un-migrated records).
// Persons may share the exact same name (and even mobile); ids keep them separate.
val Person.key: String get() = id.ifBlank { "$name|$mobile" }
