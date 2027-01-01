// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.common

/** Avatar initials for [name]: the first letter of each of the first two
 * words, uppercased. Symbols and digits are skipped, so a word contributes
 * its first letter wherever it appears in the word, and words without any
 * letter contribute nothing. Returns "" when the name has no letters. */
fun avatarInitials(name: String?): String =
    name.orEmpty().trim().split(Regex("\\s+"))
        .filter { it.isNotEmpty() }
        .mapNotNull { word -> word.firstOrNull { it.isLetter() } }
        .take(2)
        .joinToString("") { it.uppercase() }
