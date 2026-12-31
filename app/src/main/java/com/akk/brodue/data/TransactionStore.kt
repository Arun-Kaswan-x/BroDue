// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object TransactionStore {
    private const val PREFS = "brodu_transactions"

    private fun key(personKey: String) = "tx_$personKey"

    fun load(context: Context, personKey: String): List<Transaction> {
        val raw = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(key(personKey), null)
            ?: return emptyList()
        val parsed = try {
            val array = JSONArray(raw)
            (0 until array.length()).map { i ->
                val obj = array.getJSONObject(i)
                Transaction(
                    type = obj.optString("type", "Send"),
                    amount = obj.optLong("amount"),
                    note = obj.optString("note"),
                    timefilled = obj.optLong("timefilled"),
                    timereal = obj.optLong("timereal"),
                    category = obj.optString("category"),
                    categoryIcon = obj.optString("categoryIcon"),
                    id = obj.optString("id", ""),
                    createdBy = obj.optString("createdBy", ""),
                    createdByName = obj.optString("createdByName", ""),
                    createdByPhotoUrl = obj.optString("createdByPhotoUrl", ""),
                    updatedBy = obj.optString("updatedBy", ""),
                    updatedByName = obj.optString("updatedByName", ""),
                    updatedByPhotoUrl = obj.optString("updatedByPhotoUrl", ""),
                )
            }
        } catch (_: Exception) {
            emptyList()
        }
        // One-time migration for entries saved before stable ids existed:
        // assign each a permanent UUIDv7 and persist it back.
        if (parsed.none { it.id.isBlank() }) return parsed
        val migrated = parsed.map { if (it.id.isBlank()) it.copy(id = Uuid7.newId()) else it }
        save(context, personKey, migrated)
        return migrated
    }

    /** Deletes all transactions stored for [personKey] (used when a person's key changes). */
    fun remove(context: Context, personKey: String) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .remove(key(personKey))
            .apply()
    }

    fun save(context: Context, personKey: String, transactions: List<Transaction>) {
        val array = JSONArray()
        transactions.forEach { tx ->
            array.put(JSONObject().apply {
                put("id", tx.id)
                put("createdBy", tx.createdBy)
                put("createdByName", tx.createdByName)
                put("createdByPhotoUrl", tx.createdByPhotoUrl)
                put("updatedBy", tx.updatedBy)
                put("updatedByName", tx.updatedByName)
                put("updatedByPhotoUrl", tx.updatedByPhotoUrl)
                put("type", tx.type)
                put("amount", tx.amount)
                put("note", tx.note)
                put("timefilled", tx.timefilled)
                put("timereal", tx.timereal)
                put("category", tx.category)
                put("categoryIcon", tx.categoryIcon)
            })
        }
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(key(personKey), array.toString())
            .apply()
    }
}
