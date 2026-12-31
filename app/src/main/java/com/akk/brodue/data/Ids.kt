// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data

import java.security.SecureRandom

/**
 * Time-ordered UUIDv7 ids, generated on-device so entries can be created
 * fully offline and later synced idempotently. The timestamp prefix keeps
 * index inserts mostly sequential (cheaper in SQLite/D1 than random ids).
 */
object Uuid7 {
    private val random = SecureRandom()

    fun newId(nowMs: Long = System.currentTimeMillis()): String {
        val time = nowMs.coerceIn(0L, 0xFFFF_FFFF_FFFFL)
        val randA = random.nextInt(0x1000) // 12 bits
        val randB = random.nextLong() and 0x3FFF_FFFF_FFFF_FFFFL // 62 bits
        val bytes = ByteArray(16)
        bytes[0] = (time shr 40).toByte()
        bytes[1] = (time shr 32).toByte()
        bytes[2] = (time shr 24).toByte()
        bytes[3] = (time shr 16).toByte()
        bytes[4] = (time shr 8).toByte()
        bytes[5] = time.toByte()
        bytes[6] = (0x70 or (randA shr 8)).toByte() // version 7
        bytes[7] = randA.toByte()
        bytes[8] = (0x80 or (randB shr 56).toInt()).toByte() // variant 10xx
        for (i in 0 until 7) {
            bytes[9 + i] = (randB shr (48 - 8 * i)).toByte()
        }
        val hex = bytes.joinToString("") { "%02x".format(it) }
        return "${hex.substring(0, 8)}-${hex.substring(8, 12)}-${hex.substring(12, 16)}-${hex.substring(16, 20)}-${hex.substring(20)}"
    }
}
