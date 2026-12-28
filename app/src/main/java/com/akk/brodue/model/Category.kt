// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.model

/**
 * A user-defined entry category: display [name] plus its [icon] key
 * (see CategoryIcons in components).
 */

data class Category(
    val name: String,
    val icon: String,
)
