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
        return try {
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
                )
            }
        } catch (_: Exception) {
            emptyList()
        }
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
