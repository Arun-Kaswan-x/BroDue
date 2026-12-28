// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data

/**
 * One money entry. [amount] is in minor units; [type] is "Send" or "Receive".
 * [timefilled] is the user-chosen entry date/time, [timereal] the actual save
 * time. [category]/[categoryIcon] snapshot the category chosen at save time.
 */

data class Transaction(
    val type: String,
    val amount: Long,
    val note: String,
    val timefilled: Long = 0L,
    val timereal: Long = 0L,
    val category: String = "",
    val categoryIcon: String = "",
)
