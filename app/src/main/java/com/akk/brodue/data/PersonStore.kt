// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data

import android.content.Context
import com.akk.brodue.model.Person
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

object PersonStore {
    private const val PREFS = "brodu_people"
    private const val KEY = "people"

    fun load(context: Context): List<Person> {
        val raw = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, null)
            ?: return emptyList()
        val people = try {
            val array = JSONArray(raw)
            (0 until array.length()).map { i ->
                val obj = array.getJSONObject(i)
                Person(
                    name = obj.optString("name"),
                    mobile = obj.optString("mobile"),
                    currency = obj.optString("currency", "₹"),
                    archived = obj.optBoolean("archived", false),
                    favorite = obj.optBoolean("favorite", false),
                    id = obj.optString("id", ""),
                    syncEnabled = obj.optBoolean("syncEnabled", false),
                    syncVersion = obj.optLong("syncVersion", 0L),
                    myRole = obj.optString("myRole", ""),
                    myCanCreate = obj.optBoolean("myCanCreate", false),
                    myEditScope = obj.optInt("myEditScope", 0),
                    myCanManageMembers = obj.optBoolean("myCanManageMembers", false),
                    sharedAsMe = obj.optBoolean("sharedAsMe", false),
                    ownerName = obj.optString("ownerName", ""),
                    ownerPhotoUrl = obj.optString("ownerPhotoUrl", ""),
                    frozen = obj.optBoolean("frozen", false),
                )
            }
        } catch (_: Exception) {
            emptyList()
        }
        // One-time migration for records saved before ids existed: assign a unique
        // id per person and move their transactions from the shared name|mobile
        // store to the id store (duplicates sharing a legacy key each get a copy).
        if (people.none { it.id.isBlank() }) return people
        val migrated = people.map { if (it.id.isBlank()) it.copy(id = UUID.randomUUID().toString()) else it }
        val migratedOldKeys = people.filter { it.id.isBlank() }.map { "${it.name}|${it.mobile}" }.toSet()
        people.zip(migrated).forEach { (old, new) ->
            if (old.id.isBlank()) {
                val txs = TransactionStore.load(context, "${old.name}|${old.mobile}")
                if (txs.isNotEmpty()) TransactionStore.save(context, new.id, txs)
            }
        }
        migratedOldKeys.forEach { TransactionStore.remove(context, it) }
        save(context, migrated)
        return migrated
    }

    fun save(context: Context, people: List<Person>) {
        val array = JSONArray()
        people.forEach { person ->
            array.put(JSONObject().apply {
                put("name", person.name)
                put("mobile", person.mobile)
                put("currency", person.currency)
                put("archived", person.archived)
            put("id", person.id)
            put("favorite", person.favorite)
            put("syncEnabled", person.syncEnabled)
            put("syncVersion", person.syncVersion)
            put("myRole", person.myRole)
            put("myCanCreate", person.myCanCreate)
            put("myEditScope", person.myEditScope)
            put("myCanManageMembers", person.myCanManageMembers)
            put("sharedAsMe", person.sharedAsMe)
            put("ownerName", person.ownerName)
            put("ownerPhotoUrl", person.ownerPhotoUrl)
            put("frozen", person.frozen)
            })
        }
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY, array.toString())
            .apply()
    }
}
