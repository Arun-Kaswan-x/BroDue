// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data

import android.content.Context
import com.akk.brodue.model.FilterList
import org.json.JSONArray
import org.json.JSONObject

// Mirrors CategoryStore: custom lists + display order + hidden names (all by name).
object FilterListStore {
    private const val PREFS = "brodu_lists"
    private const val KEY = "custom"
    private const val ORDER_KEY = "order"
    private const val HIDDEN_KEY = "hidden"

    fun load(context: Context): List<FilterList> {
        val raw = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, null)
            ?: return emptyList()
        return try {
            val array = JSONArray(raw)
            (0 until array.length()).map { index ->
                val item = array.get(index)
                if (item is JSONObject) {
                    val members = item.optJSONArray("members")
                    FilterList(
                        name = item.optString("name"),
                        memberIds = if (members == null) {
                            emptyList()
                        } else {
                            (0 until members.length()).map { members.getString(it) }
                        },
                    )
                } else {
                    FilterList(name = array.getString(index))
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

    fun save(context: Context, lists: List<FilterList>) {
        val array = JSONArray()
        lists.forEach { list ->
            val members = JSONArray()
            list.memberIds.forEach { members.put(it) }
            array.put(
                JSONObject().apply {
                    put("name", list.name)
                    put("members", members)
                },
            )
        }
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY, array.toString())
            .apply()
    }
}
