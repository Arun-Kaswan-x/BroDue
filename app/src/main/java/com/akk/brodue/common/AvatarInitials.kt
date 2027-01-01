// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.common

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Shader
import android.graphics.Typeface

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

/** Draws [initials] as a bitmap matching MochiAvatar's text avatar: the
 * default vertical gray gradient circle with white semibold initials. */
fun avatarBitmap(initials: String): Bitmap {
    val size = 192
    val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    val circle = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        shader = LinearGradient(
            0f, 0f, 0f, size.toFloat(),
            0xFFA5ABB6.toInt(), 0xFF858A94.toInt(), Shader.TileMode.CLAMP,
        )
    }
    canvas.drawCircle(size / 2f, size / 2f, size / 2f, circle)
    val text = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.WHITE
        typeface = Typeface.DEFAULT_BOLD
        textAlign = Paint.Align.CENTER
        textSize = size * 0.4f
    }
    val baseline = size / 2f - (text.descent() + text.ascent()) / 2f
    canvas.drawText(initials, size / 2f, baseline, text)
    return bitmap
}
