// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.model

// A named filter list for the Home persons list (like a category, but lists
// persons instead of entries). memberIds holds the selected persons in a
// custom list; the built-in lists (All / Favorite) are defined by the UI.
data class FilterList(
    val name: String,
    val memberIds: List<String> = emptyList(),
)
