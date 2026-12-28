// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data

import android.content.Context
import com.akk.brodue.model.Category
import org.json.JSONArray
import org.json.JSONObject

/** Persists custom categories, plus their display order and hidden state. */

object CategoryStore {
    private const val PREFS = "brodu_categories"
    private const val KEY = "custom"
    private const val ORDER_KEY = "order"
    private const val HIDDEN_KEY = "hidden"

    fun load(context: Context): List<Category> {
        val raw = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, null)
            ?: return emptyList()
        return try {
            val array = JSONArray(raw)
            (0 until array.length()).map { index ->
                val item = array.get(index)
                if (item is JSONObject) {
                    Category(
                        name = item.optString("name"),
                        icon = item.optString("icon", "box").ifBlank { "box" },
                    )
                } else {
                    Category(name = array.getString(index), icon = "box")
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun loadOrder(context: Context): List<String> {
        val raw = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(ORDER_KEY, null)
            ?: return emptyList()
        return try {
            val array = JSONArray(raw)
            (0 until array.length()).map { array.getString(it) }
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun saveOrder(context: Context, order: List<String>) {
        val array = JSONArray()
        order.forEach { array.put(it) }
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(ORDER_KEY, array.toString())
            .apply()
    }

    fun loadHidden(context: Context): List<String> {
        val raw = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(HIDDEN_KEY, null)
            ?: return emptyList()
        return try {
            val array = JSONArray(raw)
            (0 until array.length()).map { array.getString(it) }
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun saveHidden(context: Context, hidden: List<String>) {
        val array = JSONArray()
        hidden.forEach { array.put(it) }
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(HIDDEN_KEY, array.toString())
            .apply()
    }

    fun save(context: Context, categories: List<Category>) {
        val array = JSONArray()
        categories.forEach { category ->
            array.put(
                JSONObject().apply {
                    put("name", category.name)
                    put("icon", category.icon)
                },
            )
        }
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY, array.toString())
            .apply()
    }
}
