// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data

import android.content.ContentValues
import android.content.Context
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import com.akk.brodue.model.Category
import com.akk.brodue.model.FilterList
import com.akk.brodue.model.Person
import com.akk.brodue.model.key
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Full app-data backup (persons, entries, categories, lists, settings excluded)
 * as a single .brodue (JSON) file in Downloads/BroDue/_backups (manual) or
 * Downloads/BroDue/_backups/_autobackup (auto), plus restore from it. Only
 * .brodue files are ever listed/accepted.
 *
 * Synced persons (syncEnabled) are NOT backed up: their data lives on the
 * server and comes back via the sign-in sync restore, so a backup only
 * carries local-only persons (frozen temp copies included — for them the
 * local copy is the only one left). On REPLACE restore, synced persons
 * already on the device are carried over untouched.
 */
object BackupStore {
    private const val FOLDER = "_backups"
    private const val AUTO_FOLDER = "_backups/_autobackup"
    private const val EXT = ".brodue"

    class BackupInfo(val fileName: String, val createdAt: Long)

    /** Collects all app data into one JSON document. */
    fun buildBackupJson(context: Context, people: List<Person>): String {
        val root = JSONObject()
        root.put("app", "BroDue")
        root.put("version", 1)
        root.put("createdAt", System.currentTimeMillis())
        root.put("defaultCurrencyIndex", CurrencyStore.load(context))

        val peopleArray = JSONArray()
        val transactionsByPerson = JSONObject()
        // Synced persons are left out entirely (see class doc): they are
        // recovered from the server on sign-in, not from backups. Temp
        // (frozen) persons are always backed up exactly as-is, writer and
        // sync details included, since the local copy is the only one left.
        people.filter { !it.syncEnabled || it.frozen }.forEach { person ->
            peopleArray.put(
                JSONObject().apply {
                    put("id", person.id)
                    put("name", person.name)
                    put("mobile", person.mobile)
                    put("currency", person.currency)
                    put("archived", person.archived)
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
                },
            )
            val txs = TransactionStore.load(context, person.key)
            val txArray = JSONArray()
            txs.forEach { tx ->
                txArray.put(
                    JSONObject().apply {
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
                    },
                )
            }
            transactionsByPerson.put(person.key, txArray)
        }
        root.put("people", peopleArray)
        root.put("transactions", transactionsByPerson)

        val categoriesArray = JSONArray()
        CategoryStore.load(context).forEach { category ->
            categoriesArray.put(
                JSONObject().apply {
                    put("name", category.name)
                    put("icon", category.icon)
                },
            )
        }
        root.put("categories", categoriesArray)
        root.put("categoryOrder", JSONArray(CategoryStore.loadOrder(context)))
        root.put("hiddenCategories", JSONArray(CategoryStore.loadHidden(context)))

        val listsArray = JSONArray()
        FilterListStore.load(context).forEach { list ->
            val members = JSONArray()
            list.memberIds.forEach { members.put(it) }
            listsArray.put(
                JSONObject().apply {
                    put("name", list.name)
                    put("members", members)
                },
            )
        }
        root.put("lists", listsArray)
        root.put("listOrder", JSONArray(FilterListStore.loadOrder(context)))
        root.put("hiddenLists", JSONArray(FilterListStore.loadHidden(context)))

        return root.toString()
    }

    /** Writes [json] to Downloads/BroDue/[folder] with a timestamped .brodue name; returns the file name. */
    fun writeBackup(context: Context, json: String, folder: String = FOLDER): String? {
        val stamp = SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(Date())
        val fileName = "BroDue-Backup-$stamp$EXT"
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val resolver = context.contentResolver
                val values = ContentValues().apply {
                    put(MediaStore.Downloads.DISPLAY_NAME, fileName)
                    put(MediaStore.Downloads.MIME_TYPE, "application/octet-stream")
                    put(MediaStore.Downloads.RELATIVE_PATH, "Download/BroDue/$folder")
                    put(MediaStore.Downloads.IS_PENDING, 1)
                }
                val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values) ?: return null
                try {
                    resolver.openOutputStream(uri)?.use { it.write(json.toByteArray(Charsets.UTF_8)) } ?: run {
                        resolver.delete(uri, null, null)
                        return null
                    }
                    values.clear()
                    values.put(MediaStore.Downloads.IS_PENDING, 0)
                    resolver.update(uri, values, null, null)
                    fileName
                } catch (e: Exception) {
                    resolver.delete(uri, null, null)
                    null
                }
            } else {
                @Suppress("DEPRECATION")
                val dir = File(
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
                    "BroDue/$folder",
                ).apply { mkdirs() }
                val target = File(dir, fileName)
                FileOutputStream(target).use { it.write(json.toByteArray(Charsets.UTF_8)) }
                fileName
            }
        } catch (_: Exception) {
            null
        }
    }

    /** Lists .brodue backups in exactly [folder] (never subfolders), newest first. */
    fun listBackups(context: Context, folder: String = FOLDER): List<BackupInfo> {
        val result = mutableListOf<BackupInfo>()
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val resolver = context.contentResolver
                val projection = arrayOf(
                    MediaStore.Downloads._ID,
                    MediaStore.Downloads.DISPLAY_NAME,
                    MediaStore.Downloads.DATE_ADDED,
                )
                val selection = "${MediaStore.Downloads.RELATIVE_PATH} = ? AND ${MediaStore.Downloads.DISPLAY_NAME} LIKE ?"
                resolver.query(
                    MediaStore.Downloads.EXTERNAL_CONTENT_URI,
                    projection,
                    selection,
                    arrayOf("Download/BroDue/$folder/", "BroDue-Backup-%$EXT"),
                    "${MediaStore.Downloads.DATE_ADDED} DESC",
                )?.use { cursor ->
                    val idIdx = cursor.getColumnIndexOrThrow(MediaStore.Downloads._ID)
                    val nameIdx = cursor.getColumnIndexOrThrow(MediaStore.Downloads.DISPLAY_NAME)
                    val dateIdx = cursor.getColumnIndexOrThrow(MediaStore.Downloads.DATE_ADDED)
                    while (cursor.moveToNext()) {
                        val name = cursor.getString(nameIdx) ?: continue
                        val addedSec = cursor.getLong(dateIdx)
                        result += BackupInfo(name, addedSec * 1000L)
                    }
                }
            } else {
                @Suppress("DEPRECATION")
                val dir = File(
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
                    "BroDue/$folder",
                )
                dir.listFiles()?.filter { it.isFile && it.name.endsWith(EXT) }?.forEach { file ->
                    result += BackupInfo(file.name, file.lastModified())
                }
                result.sortByDescending { it.createdAt }
            }
        } catch (_: Exception) {
            // Fall through with whatever was collected.
        }
        return result
    }

    /** Reads a .brodue backup's JSON by name (manual or auto folder). */
    fun readBackup(context: Context, fileName: String): String? {
        if (!fileName.endsWith(EXT)) return null
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val resolver = context.contentResolver
                val uri = MediaStore.Downloads.EXTERNAL_CONTENT_URI
                val cursor = resolver.query(
                    uri,
                    arrayOf(MediaStore.Downloads._ID),
                    "${MediaStore.Downloads.DISPLAY_NAME} = ? AND ${MediaStore.Downloads.RELATIVE_PATH} LIKE ?",
                    arrayOf(fileName, "%BroDue/$FOLDER%"),
                    null,
                )
                var text: String? = null
                cursor?.use {
                    if (it.moveToFirst()) {
                        val id = it.getLong(it.getColumnIndexOrThrow(MediaStore.Downloads._ID))
                        val full = android.content.ContentUris.withAppendedId(uri, id)
                        resolver.openInputStream(full)?.use { stream ->
                            text = stream.readBytes().toString(Charsets.UTF_8)
                        }
                    }
                }
                if (text == null) {
                    // Fall back to the auto-backup subfolder.
                    val autoCursor = resolver.query(
                        uri,
                        arrayOf(MediaStore.Downloads._ID),
                        "${MediaStore.Downloads.DISPLAY_NAME} = ? AND ${MediaStore.Downloads.RELATIVE_PATH} LIKE ?",
                        arrayOf(fileName, "%BroDue/$AUTO_FOLDER%"),
                        null,
                    )
                    autoCursor?.use {
                        if (it.moveToFirst()) {
                            val id = it.getLong(it.getColumnIndexOrThrow(MediaStore.Downloads._ID))
                            val full = android.content.ContentUris.withAppendedId(uri, id)
                            resolver.openInputStream(full)?.use { stream ->
                                text = stream.readBytes().toString(Charsets.UTF_8)
                            }
                        }
                    }
                }
                text
            } else {
                @Suppress("DEPRECATION")
                val base = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                val manual = File(base, "BroDue/$FOLDER/$fileName")
                val auto = File(base, "BroDue/$AUTO_FOLDER/$fileName")
                (if (manual.exists()) manual else auto).takeIf { it.exists() }?.readText(Charsets.UTF_8)
            }
        } catch (_: Exception) {
            null
        }
    }

    enum class RestoreMode { REPLACE, MERGE }

    /** True when the backup has any person/entry/category/list to restore. */
    fun hasRestorableContent(json: String): Boolean {
        return try {
            val root = JSONObject(json)
            if (root.optString("app") != "BroDue") return false
            (root.optJSONArray("people")?.length() ?: 0) > 0 ||
                (root.optJSONObject("transactions")?.length() ?: 0) > 0 ||
                (root.optJSONArray("categories")?.length() ?: 0) > 0 ||
                (root.optJSONArray("lists")?.length() ?: 0) > 0
        } catch (_: Exception) {
            false
        }
    }

    /**
     * Restores a backup document. REPLACE wipes current data first; MERGE is
     * person-based: same-id persons get the backup's details + entries, new
     * persons are added, and app-only persons (and their entries) are untouched.
     * Categories/lists/currency come from the backup in both modes.
     * Returns the resulting people so callers can refresh the UI.
     */
    fun restore(context: Context, json: String, mode: RestoreMode = RestoreMode.REPLACE): List<Person>? {
        return try {
            val root = JSONObject(json)
            if (root.optString("app") != "BroDue") return null

            val people = mutableListOf<Person>()
            val peopleArray = root.optJSONArray("people") ?: JSONArray()
            for (i in 0 until peopleArray.length()) {
                val obj = peopleArray.getJSONObject(i)
                people += Person(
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
            val currentPeople = PersonStore.load(context)
            val resultPeople: List<Person> = when (mode) {
                RestoreMode.REPLACE -> {
                    // Delete current entries, then take the backup's — except
                    // synced persons, which backups leave out: carry the ones
                    // already on this device over untouched (entries included).
                    val backupIds = people.map { it.id.ifBlank { it.key } }.toSet()
                    val carriedSynced = currentPeople.filter {
                        it.syncEnabled && it.id.ifBlank { it.key } !in backupIds
                    }
                    val carriedIds = carriedSynced.map { it.id.ifBlank { it.key } }.toSet()
                    currentPeople
                        .filter { it.id.ifBlank { it.key } !in carriedIds }
                        .forEach { TransactionStore.remove(context, it.key) }
                    people + carriedSynced
                }
                RestoreMode.MERGE -> {
                    // Backup wins per person id; app-only persons are kept untouched.
                    val byId = (currentPeople + people).associateBy { it.id.ifBlank { it.key } }
                    val mergedIds = people.map { it.id.ifBlank { it.key } }.toSet()
                    currentPeople.filter { it.id.ifBlank { it.key } !in mergedIds } + people
                }
            }
            PersonStore.save(context, resultPeople)

            val txByPerson = root.optJSONObject("transactions") ?: JSONObject()
            people.forEach { person ->
                val txArray = txByPerson.optJSONArray(person.key)
                val txs = mutableListOf<Transaction>()
                if (txArray != null) {
                    for (i in 0 until txArray.length()) {
                        val obj = txArray.getJSONObject(i)
                        txs += Transaction(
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
                }
                TransactionStore.save(context, person.key, txs)
            }

            val categories = mutableListOf<Category>()
            val catArray = root.optJSONArray("categories") ?: JSONArray()
            for (i in 0 until catArray.length()) {
                val obj = catArray.getJSONObject(i)
                categories += Category(
                    name = obj.optString("name"),
                    icon = obj.optString("icon", "box").ifBlank { "box" },
                )
            }
            val backupCategories = categories
            val backupCategoryOrder = jsonStringList(root.optJSONArray("categoryOrder"))
            val backupHiddenCategories = jsonStringList(root.optJSONArray("hiddenCategories"))
            if (mode == RestoreMode.MERGE) {
                // Union: append backup categories whose name+icon are both new;
                // existing app categories (and their order/hidden state) untouched.
                val existing = CategoryStore.load(context)
                val merged = existing + backupCategories.filter { backup ->
                    existing.none { it.name == backup.name && it.icon == backup.icon }
                }
                CategoryStore.save(context, merged)
                CategoryStore.saveOrder(
                    context,
                    CategoryStore.loadOrder(context) + backupCategoryOrder.filter { it !in CategoryStore.loadOrder(context) },
                )
                CategoryStore.saveHidden(
                    context,
                    (CategoryStore.loadHidden(context) + backupHiddenCategories).distinct(),
                )
            } else {
                CategoryStore.save(context, backupCategories)
                CategoryStore.saveOrder(context, backupCategoryOrder)
                CategoryStore.saveHidden(context, backupHiddenCategories)
            }

            val lists = mutableListOf<FilterList>()
            val listsArray = root.optJSONArray("lists") ?: JSONArray()
            for (i in 0 until listsArray.length()) {
                val obj = listsArray.getJSONObject(i)
                val members = obj.optJSONArray("members")
                lists += FilterList(
                    name = obj.optString("name"),
                    memberIds = if (members == null) emptyList() else (0 until members.length()).map { members.getString(it) },
                )
            }
            val backupListOrder = jsonStringList(root.optJSONArray("listOrder"))
            val backupHiddenLists = jsonStringList(root.optJSONArray("hiddenLists"))
            if (mode == RestoreMode.MERGE) {
                // Union by name: same-name lists gain the backup's members (existing
                // members untouched); new lists are appended whole.
                val existing = FilterListStore.load(context)
                val merged = existing.map { appList ->
                    val backupList = lists.firstOrNull { it.name == appList.name }
                    if (backupList == null) {
                        appList
                    } else {
                        appList.copy(memberIds = (appList.memberIds + backupList.memberIds.filter { it !in appList.memberIds }))
                    }
                } + lists.filter { backup -> existing.none { it.name == backup.name } }
                FilterListStore.save(context, merged)
                FilterListStore.saveOrder(
                    context,
                    FilterListStore.loadOrder(context) + backupListOrder.filter { it !in FilterListStore.loadOrder(context) },
                )
                FilterListStore.saveHidden(
                    context,
                    (FilterListStore.loadHidden(context) + backupHiddenLists).distinct(),
                )
            } else {
                FilterListStore.save(context, lists)
                FilterListStore.saveOrder(context, backupListOrder)
                FilterListStore.saveHidden(context, backupHiddenLists)
            }

            // Merge keeps the app's existing default currency; only Replace restores it.
            if (mode == RestoreMode.REPLACE && root.has("defaultCurrencyIndex")) {
                CurrencyStore.save(context, root.optInt("defaultCurrencyIndex", 0).coerceAtLeast(0))
            }

            resultPeople
        } catch (e: Exception) {
            android.util.Log.e("BroDueBackup", "Restore failed", e)
            null
        }
    }

    /**
     * If auto-backup is enabled and due (interval elapsed since the last one,
     * or never backed up), writes a backup and prunes old ones to the keep limit.
     * Returns true when a backup was created. Manual backups never touch this
     * timer: auto backups are fully independent of manual ones.
     */
    fun maybeAutoBackup(context: Context): Boolean {
        if (!AutoBackupStore.loadEnabled(context)) return false
        val now = System.currentTimeMillis()
        val intervalMs = AutoBackupStore.loadIntervalHours(context).toLong() * 60L * 60L * 1000L
        val last = AutoBackupStore.loadLastAt(context)
        if (last > 0L && now - last < intervalMs) return false
        val json = buildBackupJson(context, PersonStore.load(context))
        val saved = writeBackup(context, json, AUTO_FOLDER) ?: return false
        AutoBackupStore.touch(context, now)
        pruneBackups(context)
        android.util.Log.i("BroDueBackup", "Auto backup created: $saved")
        return true
    }

    /** Deletes oldest auto backups beyond the keep limit (0 = keep all); manual backups are never pruned. */
    fun pruneBackups(context: Context) {
        val keep = AutoBackupStore.loadKeepCount(context)
        if (keep <= 0) return
        val backups = listBackups(context, AUTO_FOLDER)
        if (backups.size <= keep) return
        backups.drop(keep).forEach { deleteBackup(context, it.fileName, AUTO_FOLDER) }
    }

    private fun deleteBackup(context: Context, fileName: String, folder: String = FOLDER) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val resolver = context.contentResolver
                resolver.query(
                    MediaStore.Downloads.EXTERNAL_CONTENT_URI,
                    arrayOf(MediaStore.Downloads._ID),
                    "${MediaStore.Downloads.DISPLAY_NAME} = ? AND ${MediaStore.Downloads.RELATIVE_PATH} LIKE ?",
                    arrayOf(fileName, "%BroDue/$folder%"),
                    null,
                )?.use { cursor ->
                    if (cursor.moveToFirst()) {
                        val id = cursor.getLong(cursor.getColumnIndexOrThrow(MediaStore.Downloads._ID))
                        resolver.delete(android.content.ContentUris.withAppendedId(MediaStore.Downloads.EXTERNAL_CONTENT_URI, id), null, null)
                    }
                }
            } else {
                @Suppress("DEPRECATION")
                val dir = File(
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
                    "BroDue/$folder",
                )
                File(dir, fileName).delete()
            }
        } catch (_: Exception) {
            // Best effort only; failures are ignored.
        }
    }

    private fun jsonStringList(array: JSONArray?): List<String> {
        if (array == null) return emptyList()
        return (0 until array.length()).map { array.getString(it) }
    }
}
