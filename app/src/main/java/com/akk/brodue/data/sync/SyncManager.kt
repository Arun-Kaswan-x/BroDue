// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.data.sync

import android.content.Context
import com.akk.brodue.BuildConfig
import com.akk.brodue.auth.AuthManager
import com.akk.brodue.data.PersonStore
import com.akk.brodue.data.Transaction
import com.akk.brodue.data.TransactionStore
import com.akk.brodue.data.Uuid7
import com.akk.brodue.model.Person
import com.akk.brodue.model.key
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

enum class SyncStatus { SYNCED, NOT_SIGNED_IN, QUOTA_FULL, FORBIDDEN, FAILED }

data class SyncResult(val status: SyncStatus, val version: Long = 0L)

/**
 * Uploads one person's full snapshot (person fields + all entries) to the
 * Cloudflare Worker, which recomputes every total server-side. Entries are
 * keyed by their stable ids, so re-syncing is idempotent. Delta/outbox sync
 * for ongoing changes builds on this same endpoint contract.
 */
object SyncManager {

    /** Emitted with a person id after a pull actually changes the local
     * stores, so the open UI can reload from local data (no extra requests). */
    val updates = MutableSharedFlow<String>(extraBufferCapacity = 1)

    suspend fun syncPerson(context: Context, person: Person, transactions: List<Transaction>): SyncResult =
        withContext(Dispatchers.IO) {
            // Frozen temp copies can never be re-synced in place.
            if (person.frozen) return@withContext SyncResult(SyncStatus.FORBIDDEN)
            val token = try {
                AuthManager.idToken()
            } catch (_: Exception) {
                null
            } ?: return@withContext SyncResult(SyncStatus.NOT_SIGNED_IN)

            val entriesJson = JSONArray()
            transactions.forEach { tx ->
                entriesJson.put(JSONObject().apply {
                    put("id", tx.id.ifBlank { Uuid7.newId() })
                    put("type", tx.type)
                    put("amountMinor", tx.amount)
                    put("note", tx.note)
                    put("timefilled", tx.timefilled)
                    put("timereal", tx.timereal)
                    put("category", tx.category)
                    put("categoryIcon", tx.categoryIcon)
                })
            }
            val body = JSONObject().apply {
                put("opId", Uuid7.newId())
                put("person", JSONObject().apply {
                    put("name", person.name)
                    put("mobile", person.mobile)
                    put("currency", person.currency)
                    // archived is local-only: never sent to the database.
                })
                put("entries", entriesJson)
            }

            val encodedId = URLEncoder.encode(person.id, "UTF-8")
            val connection = (URL("${BuildConfig.WORKER_BASE_URL}/persons/$encodedId").openConnection() as HttpURLConnection).apply {
                requestMethod = "PUT"
                connectTimeout = 15_000
                readTimeout = 30_000
                doOutput = true
                setRequestProperty("Authorization", "Bearer $token")
                setRequestProperty("Content-Type", "application/json; charset=utf-8")
                setRequestProperty("Accept", "application/json")
            }
            try {
                connection.outputStream.use { it.write(body.toString().toByteArray(Charsets.UTF_8)) }
                val code = connection.responseCode
                val text = (if (code in 200..299) connection.inputStream else connection.errorStream)
                    ?.bufferedReader(Charsets.UTF_8)?.readText().orEmpty()
                val serverError = runCatching { JSONObject(text).optString("error") }.getOrDefault("")
                val serverVersion = runCatching { JSONObject(text).optJSONObject("person")?.optLong("version", 0L) ?: 0L }.getOrDefault(0L)
                when {
                    code in 200..299 -> SyncResult(SyncStatus.SYNCED, serverVersion)
                    serverError == "quota_full" || serverError == "quota_exceeded" ->
                        SyncResult(SyncStatus.QUOTA_FULL)
                    serverError == "forbidden" || serverError == "owner_only_snapshot" ->
                        SyncResult(SyncStatus.FORBIDDEN)
                    person.id.isBlank() -> SyncResult(SyncStatus.FAILED)
                    else -> SyncResult(SyncStatus.FAILED)
                }
            } catch (_: Exception) {
                SyncResult(SyncStatus.FAILED)
            } finally {
                connection.disconnect()
            }
        }

    /**
     * Turns sync off for one person on the server: owners unsync (cloud copy
     * removed for the group), joined members leave instead. A 404 counts as
     * already-off so the local toggle can always be cleared.
     */
    suspend fun unsyncPerson(context: Context, personId: String): SyncResult =
        withContext(Dispatchers.IO) {
            val token = try {
                AuthManager.idToken()
            } catch (_: Exception) {
                null
            } ?: return@withContext SyncResult(SyncStatus.NOT_SIGNED_IN)

            suspend fun post(path: String): Pair<Int, String> {
                val connection = (URL("${BuildConfig.WORKER_BASE_URL}$path").openConnection() as HttpURLConnection).apply {
                    requestMethod = "POST"
                    connectTimeout = 15_000
                    readTimeout = 30_000
                    doOutput = true
                    setRequestProperty("Authorization", "Bearer $token")
                    setRequestProperty("Content-Type", "application/json; charset=utf-8")
                    setRequestProperty("Accept", "application/json")
                }
                return try {
                    connection.outputStream.use { it.write("{}".toByteArray(Charsets.UTF_8)) }
                    val code = connection.responseCode
                    val text = (if (code in 200..299) connection.inputStream else connection.errorStream)
                        ?.bufferedReader(Charsets.UTF_8)?.readText().orEmpty()
                    code to runCatching { JSONObject(text).optString("error") }.getOrDefault("")
                } catch (_: Exception) {
                    0 to ""
                } finally {
                    connection.disconnect()
                }
            }

            val encodedId = URLEncoder.encode(personId, "UTF-8")
            val (code, error) = post("/persons/$encodedId/unsync")
            when {
                code in 200..299 || code == 404 -> SyncResult(SyncStatus.SYNCED)
                error == "owner_only" || error == "forbidden" -> {
                    val (leaveCode, _) = post("/persons/$encodedId/leave")
                    if (leaveCode in 200..299) SyncResult(SyncStatus.SYNCED) else SyncResult(SyncStatus.FAILED)
                }
                else -> SyncResult(SyncStatus.FAILED)
            }
        }

    // -----------------------------------------------------------------------
    // Sync drawer + join flow API
    // -----------------------------------------------------------------------

    data class MemberProfile(
        val uid: String,
        val name: String?,
        val email: String?,
        val photoUrl: String?,
        val role: String,
        val canCreate: Boolean,
        val editScope: Int,
        val canManageMembers: Boolean,
        val joinedAt: Long,
    )

    data class JoinPreview(
        val personId: String,
        val groupName: String,
        val currency: String,
        val balanceMinor: Long,
        val ownerName: String?,
        val ownerPhotoUrl: String?,
        val alreadyMember: Boolean,
    )

    data class SyncedGroup(val person: Person, val entries: List<Transaction>)

    /** org.json returns the literal string "null" for JSON nulls; treat those (and blanks) as absent. */
    private fun JSONObject.optNullableString(name: String): String? =
        if (!has(name) || isNull(name)) null else optString(name).ifBlank { null }

    private suspend fun call(method: String, path: String, body: JSONObject? = null): Pair<Int, JSONObject?> =
        withContext(Dispatchers.IO) {
            val token = try {
                AuthManager.idToken()
            } catch (_: Exception) {
                null
            } ?: return@withContext -1 to null
            val connection = (URL("${BuildConfig.WORKER_BASE_URL}$path").openConnection() as HttpURLConnection).apply {
                requestMethod = method
                connectTimeout = 15_000
                readTimeout = 30_000
                setRequestProperty("Authorization", "Bearer $token")
                setRequestProperty("Accept", "application/json")
                if (body != null) {
                    doOutput = true
                    setRequestProperty("Content-Type", "application/json; charset=utf-8")
                }
            }
            try {
                if (body != null) {
                    connection.outputStream.use { it.write(body.toString().toByteArray(Charsets.UTF_8)) }
                }
                val code = connection.responseCode
                val text = (if (code in 200..299) connection.inputStream else connection.errorStream)
                    ?.bufferedReader(Charsets.UTF_8)?.readText().orEmpty()
                code to runCatching { JSONObject(text) }.getOrNull()
            } catch (_: Exception) {
                0 to null
            } finally {
                connection.disconnect()
            }
        }

    suspend fun fetchMembers(personId: String): List<MemberProfile>? {
        val (code, json) = call("GET", "/persons/${URLEncoder.encode(personId, "UTF-8")}/members")
        if (code !in 200..299 || json == null) return null
        val array = json.optJSONArray("members") ?: return null
        return (0 until array.length()).map { i ->
            val m = array.getJSONObject(i)
            MemberProfile(
                uid = m.optString("uid"),
                name = m.optNullableString("name"),
                email = m.optNullableString("email"),
                photoUrl = m.optNullableString("photoUrl"),
                role = m.optString("role"),
                canCreate = m.optBoolean("canCreate"),
                editScope = m.optInt("editScope"),
                canManageMembers = m.optBoolean("canManageMembers"),
                joinedAt = m.optLong("joinedAt"),
            )
        }
    }

    data class InviteInfo(
        val active: Boolean,
        val code: String?,
        val authorized: Boolean,
    )

    /** Current invite code for owner/managers; authorized=false on 403 (viewers), null on other failures. */
    suspend fun fetchInviteInfo(personId: String): InviteInfo? {
        val (code, json) = call("GET", "/persons/${URLEncoder.encode(personId, "UTF-8")}/invite")
        if (code == 403) return InviteInfo(active = false, code = null, authorized = false)
        if (code !in 200..299 || json == null) return null
        return InviteInfo(
            active = json.optBoolean("active"),
            code = json.optNullableString("code"),
            authorized = true,
        )
    }

    suspend fun regenerateInvite(personId: String): String? {
        val (code, json) = call("POST", "/persons/${URLEncoder.encode(personId, "UTF-8")}/invite/regenerate", JSONObject())
        if (code !in 200..299 || json == null) return null
        return json.optString("code").ifBlank { null }
    }

    suspend fun disableInvite(personId: String): Boolean {
        val (code, _) = call("POST", "/persons/${URLEncoder.encode(personId, "UTF-8")}/invite/disable", JSONObject())
        return code in 200..299
    }

    suspend fun updateMemberPermissions(
        personId: String,
        memberUid: String,
        canCreate: Boolean,
        editScope: Int,
        canManageMembers: Boolean,
    ): Boolean {
        val (code, _) = call(
            "PATCH",
            "/persons/${URLEncoder.encode(personId, "UTF-8")}/members/${URLEncoder.encode(memberUid, "UTF-8")}/permissions",
            JSONObject().apply {
                put("canCreate", canCreate)
                put("editScope", editScope)
                put("canManageMembers", canManageMembers)
            },
        )
        return code in 200..299
    }

    suspend fun removeMember(personId: String, memberUid: String): Boolean {
        val (code, _) = call(
            "POST",
            "/persons/${URLEncoder.encode(personId, "UTF-8")}/members/${URLEncoder.encode(memberUid, "UTF-8")}/remove",
            JSONObject(),
        )
        return code in 200..299
    }

    suspend fun previewJoin(codeText: String): JoinPreview? {
        val (code, json) = call("POST", "/join/preview", JSONObject().put("code", codeText))
        if (code !in 200..299 || json == null) return null
        return JoinPreview(
            personId = json.optString("personId"),
            groupName = json.optString("groupName"),
            currency = json.optString("currency", "₹"),
            balanceMinor = json.optLong("balanceMinor"),
            ownerName = json.optNullableString("ownerName"),
            ownerPhotoUrl = json.optNullableString("ownerPhotoUrl"),
            alreadyMember = json.optBoolean("alreadyMember"),
        )
    }

    suspend fun joinByCode(codeText: String): String? {
        val (code, json) = call("POST", "/join", JSONObject().put("code", codeText))
        if (code !in 200..299 || json == null) return null
        return json.optString("personId").ifBlank { null }
    }

    suspend fun fetchSyncedGroup(personId: String): SyncedGroup? {
        val encoded = URLEncoder.encode(personId, "UTF-8")
        var since = 0L
        var person: Person? = null
        val allEntries = mutableListOf<Transaction>()
        var finalCursor = 0L
        var lastMembership: JSONObject? = null
        var pages = 0
        while (pages++ < 20) {
            val (code, json) = call("GET", "/persons/$encoded/sync?since=$since")
            if (code !in 200..299 || json == null) return null
            val p = json.optJSONObject("person") ?: return null
            lastMembership = json.optJSONObject("myMembership") ?: lastMembership
            person = Person(
                name = p.optString("name"),
                mobile = p.optString("mobile"),
                currency = p.optString("currency", "₹"),
                archived = false, // local-only: never fetched from the server
                id = personId,
                syncEnabled = true,
                sharedAsMe = p.optBoolean("sharedAsMe", false),
                ownerName = p.optNullableString("ownerName") ?: "",
                ownerPhotoUrl = p.optNullableString("ownerPhotoUrl") ?: "",
            )
            val array = json.optJSONArray("entries") ?: JSONArray()
            (0 until array.length()).map { i ->
                val e = array.getJSONObject(i)
                Transaction(
                    type = e.optString("type", "Send"),
                    amount = e.optLong("amountMinor"),
                    note = e.optString("note"),
                    timefilled = e.optLong("timefilled"),
                    timereal = e.optLong("timereal"),
                    category = e.optString("category"),
                    categoryIcon = e.optString("categoryIcon"),
                    id = e.optString("id"),
                    createdBy = e.optString("createdBy"),
                    createdByName = e.optNullableString("createdByName") ?: "",
                    createdByPhotoUrl = e.optNullableString("createdByPhotoUrl") ?: "",
                    updatedBy = e.optString("updatedBy"),
                    updatedByName = e.optNullableString("updatedByName") ?: "",
                    updatedByPhotoUrl = e.optNullableString("updatedByPhotoUrl") ?: "",
                )
            }.also { allEntries.addAll(it) }
            finalCursor = json.optLong("cursor", since)
            if (!json.optBoolean("hasMore")) break
            since = finalCursor
        }
        val resolvedBase = (person ?: return null).copy(syncVersion = finalCursor)
        val resolved = lastMembership?.let { m ->
            resolvedBase.copy(
                myRole = m.optString("role"),
                myCanCreate = m.optBoolean("canCreate"),
                myEditScope = m.optInt("editScope"),
                myCanManageMembers = m.optBoolean("canManageMembers"),
            )
        } ?: resolvedBase
        return SyncedGroup(resolved, allEntries)
    }

    // -----------------------------------------------------------------------
    // Delta ops + pull (the optimized steady-state sync path)
    // -----------------------------------------------------------------------

    data class PullOutcome(
        val changedEntries: List<Transaction>,
        val deletedIds: List<String>,
        val version: Long,
    )

    private fun entryJson(tx: Transaction): JSONObject = JSONObject().apply {
        put("id", tx.id.ifBlank { Uuid7.newId() })
        put("type", tx.type)
        put("amountMinor", tx.amount)
        put("note", tx.note)
        put("timefilled", tx.timefilled)
        put("timereal", tx.timereal)
        put("category", tx.category)
        put("categoryIcon", tx.categoryIcon)
    }

    /** Pushes exactly one entry change (upsert or delete) — nothing more. */
    suspend fun pushEntry(context: Context, person: Person, entry: Transaction, deleted: Boolean = false): SyncResult {
        // Frozen temp copies can never push entries.
        if (person.frozen) return SyncResult(SyncStatus.FORBIDDEN)
        val op = if (deleted) {
            JSONObject().apply {
                put("action", "delete")
                put("entryId", entry.id)
            }
        } else {
            JSONObject().apply {
                put("action", "upsert")
                put("entry", entryJson(entry))
            }
        }
        val body = JSONObject().apply {
            put("opId", Uuid7.newId())
            put("ops", JSONArray().put(op))
        }
        val (code, json) = call("POST", "/persons/${URLEncoder.encode(person.id, "UTF-8")}/ops", body)
        if (code == -1) return SyncResult(SyncStatus.NOT_SIGNED_IN)
        if (code !in 200..299 || json == null) {
            val error = json?.optString("error").orEmpty()
            return SyncResult(
                when (error) {
                    "quota_full", "quota_exceeded" -> SyncStatus.QUOTA_FULL
                    "forbidden", "owner_only", "owner_only_snapshot" -> SyncStatus.FORBIDDEN
                    else -> SyncStatus.FAILED
                },
            )
        }
        val applied = json.optInt("applied")
        val version = json.optLong("version")
        return if (applied >= 1) SyncResult(SyncStatus.SYNCED, version) else SyncResult(SyncStatus.FAILED, version)
    }

    sealed interface PullResult {
        data class Applied(val outcome: PullOutcome) : PullResult
        // Server no longer has this person for this user (kicked/removed/group
        // disabled): the local copy has been frozen read-only.
        data object Gone : PullResult
        data object Failed : PullResult
    }

    /**
     * Pulls only entries newer than the person's stored syncVersion, applies
     * them to the local stores, and advances the cursor. All-or-nothing:
     * stores are written only after every page arrived. A 403/404 from the
     * server (kicked, removed, or group disabled) freezes the local copy.
     */
    suspend fun pullAndApplyResult(context: Context, person: Person): PullResult = withContext(Dispatchers.IO) {
        val stored = PersonStore.load(context).firstOrNull { it.id == person.id } ?: person
        // Frozen temp copies stay detached: no pull, no unfreezing.
        if (stored.frozen) return@withContext PullResult.Failed
        var cursor = stored.syncVersion
        var lastMembership: JSONObject? = null
        var lastPersonJson: JSONObject? = null
        val changed = mutableListOf<Transaction>()
        val deletedIds = mutableListOf<String>()
        var pages = 0
        while (pages++ < 20) {
            val (code, json) = call("GET", "/persons/${URLEncoder.encode(person.id, "UTF-8")}/sync?since=$cursor")
            if (code !in 200..299 || json == null) {
                val gone = code == 404 || (code == 403 && json?.optString("error") == "forbidden")
                if (gone) {
                    if (stored.syncEnabled || stored.syncVersion > 0) {
                        val frozenCopy = stored.copy(syncEnabled = false, frozen = true)
                        PersonStore.save(context, PersonStore.load(context).map { if (it.id == frozenCopy.id) frozenCopy else it })
                        updates.tryEmit(person.id)
                    }
                    return@withContext PullResult.Gone
                }
                return@withContext PullResult.Failed
            }
            lastMembership = json.optJSONObject("myMembership") ?: lastMembership
            lastPersonJson = json.optJSONObject("person") ?: lastPersonJson
            val array = json.optJSONArray("entries") ?: JSONArray()
            (0 until array.length()).forEach { i ->
                val e = array.getJSONObject(i)
                val entryId = e.optString("id")
                if (e.optLong("deletedAt", 0L) > 0L || (!e.isNull("deletedAt") && e.opt("deletedAt") != null && e.optString("deletedAt") != "null" && e.optLong("deletedAt", 0L) != 0L)) {
                    if (entryId.isNotBlank()) deletedIds.add(entryId)
                } else if (e.isNull("deletedAt")) {
                    changed.add(
                        Transaction(
                            type = e.optString("type", "Send"),
                            amount = e.optLong("amountMinor"),
                            note = e.optString("note"),
                            timefilled = e.optLong("timefilled"),
                            timereal = e.optLong("timereal"),
                            category = e.optString("category"),
                            categoryIcon = e.optString("categoryIcon"),
                            id = entryId,
                            createdBy = e.optString("createdBy"),
                            createdByName = e.optNullableString("createdByName") ?: "",
                            createdByPhotoUrl = e.optNullableString("createdByPhotoUrl") ?: "",
                            updatedBy = e.optString("updatedBy"),
                            updatedByName = e.optNullableString("updatedByName") ?: "",
                            updatedByPhotoUrl = e.optNullableString("updatedByPhotoUrl") ?: "",
                        ),
                    )
                } else {
                    if (entryId.isNotBlank()) deletedIds.add(entryId)
                }
            }
            cursor = json.optLong("cursor", cursor)
            if (!json.optBoolean("hasMore")) break
        }
        val withMembership = lastMembership?.let { m ->
            stored.copy(
                syncVersion = cursor,
                frozen = false,
                myRole = m.optString("role"),
                myCanCreate = m.optBoolean("canCreate"),
                myEditScope = m.optInt("editScope"),
                myCanManageMembers = m.optBoolean("canManageMembers"),
            )
        } ?: stored.copy(syncVersion = cursor, frozen = false)
        // Server person fields (name/mobile/currency/archived) win on pull.
        val updated = lastPersonJson?.let { sp ->
            withMembership.copy(
                name = sp.optString("name", withMembership.name).ifBlank { withMembership.name },
                mobile = sp.optString("mobile", withMembership.mobile),
                currency = sp.optString("currency", withMembership.currency),
                sharedAsMe = sp.optBoolean("sharedAsMe", withMembership.sharedAsMe),
                ownerName = sp.optNullableString("ownerName") ?: withMembership.ownerName,
                ownerPhotoUrl = sp.optNullableString("ownerPhotoUrl") ?: withMembership.ownerPhotoUrl,
                // archived intentionally not applied: it is local-only.
            )
        } ?: withMembership
        if (changed.isEmpty() && deletedIds.isEmpty()) {
            // Nothing moved entry-wise, but the cursor/membership may have
            // advanced (e.g. a permission change): persist just the person.
            if (updated != stored) {
                PersonStore.save(context, PersonStore.load(context).map { if (it.id == updated.id) updated else it })
                updates.tryEmit(updated.id)
            }
            return@withContext PullResult.Applied(PullOutcome(emptyList(), emptyList(), cursor))
        }
        val local = TransactionStore.load(context, stored.key).toMutableList()
        changed.forEach { tx ->
            val index = local.indexOfFirst { it.id == tx.id }
            if (index >= 0) local[index] = tx else local.add(tx)
        }
        if (deletedIds.isNotEmpty()) {
            local.removeAll { it.id in deletedIds }
        }
        TransactionStore.save(context, stored.key, local)
        PersonStore.save(context, PersonStore.load(context).map { if (it.id == updated.id) updated else it })
        updates.tryEmit(person.id)
        PullResult.Applied(PullOutcome(changed, deletedIds, cursor))
    }

    suspend fun pullAndApply(context: Context, person: Person): PullOutcome? =
        (pullAndApplyResult(context, person) as? PullResult.Applied)?.outcome

    /** Pulls latest entries before detach (unsync/leave); true when safe to proceed. */
    suspend fun fetchPendingBeforeDetach(context: Context, person: Person): Boolean =
        pullAndApplyResult(context, person) != PullResult.Failed

    /**
     * Sign-out rule: every synced person becomes a frozen temp copy
     * (read-only, like a kicked or disabled group's copy). All local data
     * stays on the device; while signed out nothing in them can change,
     * and Make Editable can still spawn a clean editable copy. Signing
     * back in replaces these temp copies with the server data again
     * (see the frozen branch in [restoreSyncedPersons]).
     */
    fun freezeSyncedPersons(context: Context) {
        val people = PersonStore.load(context)
        val frozen = people.map {
            if (it.syncEnabled) it.copy(syncEnabled = false, frozen = true) else it
        }
        if (frozen != people) PersonStore.save(context, frozen)
    }

    /**
     * Restores this account's synced persons into the local stores (the
     * reinstall case): fetches the server list once, downloads full data only
     * for groups missing locally, pulls deltas only for groups whose server
     * version is ahead, and drops local copies the server no longer has
     * (unsynced/removed while away). Local-only persons are never touched;
     * over-quota accounts skip reconciliation entirely (list call is 403).
     * Frozen temp copies the server still has (sign-out, removal) are
     * replaced wholesale with the server data and unfrozen, keeping only
     * the local-only favorite flag; archived clears because synced
     * persons cannot be archived.
     */
    suspend fun restoreSyncedPersons(context: Context): RestoreOutcome = withContext(Dispatchers.IO) {
        val (code, json) = call("GET", "/persons")
        if (code !in 200..299 || json == null) return@withContext RestoreOutcome.FAILED
        val serverPersons = json.optJSONArray("persons") ?: return@withContext RestoreOutcome.FAILED
        var changed = false
        val serverIds = mutableSetOf<String>()

        for (i in 0 until serverPersons.length()) {
            val sp = serverPersons.getJSONObject(i)
            val pid = sp.optString("id").ifBlank { continue }
            serverIds.add(pid)
            val serverVersion = sp.optLong("version")
            val local = PersonStore.load(context).firstOrNull { it.id == pid }
            when {
                local == null -> {
                    val group = fetchSyncedGroup(pid)
                    if (group != null) {
                        PersonStore.save(context, PersonStore.load(context).filter { it.id != pid } + group.person)
                        TransactionStore.save(context, group.person.key, group.entries)
                        changed = true
                    }
                }
                local.frozen -> {
                    // Temp copy of a group the server still has for this
                    // account (e.g. frozen by sign-out, possibly archived
                    // while signed out): replace all of its data with the
                    // database data and unfreeze it. Synced persons cannot
                    // stay archived, so archived clears; favorite carries over.
                    val group = fetchSyncedGroup(pid)
                    if (group != null) {
                        val revived = group.person.copy(
                            archived = false,
                            favorite = local.favorite,
                        )
                        PersonStore.save(context, PersonStore.load(context).map { if (it.id == pid) revived else it })
                        TransactionStore.save(context, revived.key, group.entries)
                        changed = true
                    }
                }
                local.syncVersion < serverVersion -> {
                    val outcome = pullAndApply(context, local.copy(syncEnabled = true))
                    if (outcome != null) {
                        changed = true
                        // pullAndApply advanced the cursor but kept the local
                        // syncEnabled flag; make sure restored groups show synced.
                        val stored = PersonStore.load(context).firstOrNull { it.id == pid }
                        if (stored != null && !stored.syncEnabled) {
                            val enabled = stored.copy(syncEnabled = true, archived = false)
                            PersonStore.save(context, PersonStore.load(context).map { if (it.id == pid) enabled else it })
                        }
                    }
                }
                !local.syncEnabled -> {
                    val membership = sp.optJSONObject("myMembership")
                    val enabled = if (membership != null) {
                        local.copy(
                            syncEnabled = true,
                            archived = false,
                            frozen = false,
                            myRole = membership.optString("role"),
                            myCanCreate = membership.optBoolean("canCreate"),
                            myEditScope = membership.optInt("editScope"),
                            myCanManageMembers = membership.optBoolean("canManageMembers"),
                            sharedAsMe = sp.optBoolean("sharedAsMe", local.sharedAsMe),
                            ownerName = sp.optNullableString("ownerName") ?: local.ownerName,
                            ownerPhotoUrl = sp.optNullableString("ownerPhotoUrl") ?: local.ownerPhotoUrl,
                        )
                    } else {
                        local.copy(syncEnabled = true, archived = false, frozen = false)
                    }
                    PersonStore.save(context, PersonStore.load(context).map { if (it.id == pid) enabled else it })
                    changed = true
                }
            }
        }

        // Server no longer has these (unsynced/deleted/removed while away):
        // freeze the local copies read-only instead of deleting them.
        val currentLocal = PersonStore.load(context)
        val gone = currentLocal.filter { it.syncEnabled && it.syncVersion > 0 && it.id !in serverIds }
        if (gone.isNotEmpty()) {
            val goneIds = gone.map { it.id }.toSet()
            PersonStore.save(
                context,
                currentLocal.map { if (it.id in goneIds) it.copy(syncEnabled = false, frozen = true) else it },
            )
            changed = true
        }
        if (changed) RestoreOutcome.CHANGED else RestoreOutcome.UNCHANGED
    }

    // -----------------------------------------------------------------------
    // Manual pull-to-refresh (rate-limited so repeated pulls stay cheap)
    // -----------------------------------------------------------------------

    enum class RestoreOutcome { CHANGED, UNCHANGED, FAILED }

    sealed interface ManualRefreshResult {
        data object Done : ManualRefreshResult
        data object Failed : ManualRefreshResult
        data class RateLimited(val waitSeconds: Int) : ManualRefreshResult
    }

    /**
     * Adaptive manual-refresh backoff per key: each consecutive refresh that
     * finds no change raises the required wait by 1s (1s, 2s, 3s, …, max 15s);
     * a refresh that finds any change resets the streak (and the wait) to 0.
     */
    private data class RefreshGateState(var streak: Int = 0, var lastAt: Long = 0L, var waitMs: Long = 0L)

    private const val REFRESH_MAX_WAIT_MS = 15_000L
    private const val DEVICE_REG_PREFS = "brodu_device_reg"
    private val refreshGates = java.util.concurrent.ConcurrentHashMap<String, RefreshGateState>()

    /** Returns remaining wait ms when limited, or 0 when this attempt may run. */
    private fun tryAcquireManualRefresh(key: String): Long {
        synchronized(refreshGates) {
            val state = refreshGates.getOrPut(key) { RefreshGateState() }
            val now = System.currentTimeMillis()
            if (state.lastAt > 0L) {
                val elapsed = now - state.lastAt
                if (elapsed < state.waitMs) return state.waitMs - elapsed
            }
            state.lastAt = now
            return 0L
        }
    }

    private fun recordManualRefreshOutcome(key: String, changed: Boolean) {
        synchronized(refreshGates) {
            val state = refreshGates.getOrPut(key) { RefreshGateState() }
            if (changed) {
                state.streak = 0
                state.waitMs = 0L
            } else {
                state.streak = (state.streak + 1).coerceAtMost(15)
                state.waitMs = (state.streak * 1_000L).coerceAtMost(REFRESH_MAX_WAIT_MS)
            }
            if (state.lastAt == 0L) state.lastAt = System.currentTimeMillis()
        }
    }

    private fun rateLimitedResult(key: String): ManualRefreshResult {
        val waitSeconds = synchronized(refreshGates) {
            val state = refreshGates[key]
            if (state == null) 0 else {
                val remaining = state.waitMs - (System.currentTimeMillis() - state.lastAt)
                ((remaining + 999) / 1000).toInt().coerceAtLeast(1)
            }
        }
        return ManualRefreshResult.RateLimited(waitSeconds.coerceAtLeast(1))
    }

    suspend fun manualRefreshHome(context: Context): ManualRefreshResult {
        if (tryAcquireManualRefresh("home") > 0L) return rateLimitedResult("home")
        return try {
            when (restoreSyncedPersons(context)) {
                RestoreOutcome.CHANGED -> {
                    recordManualRefreshOutcome("home", changed = true)
                    ManualRefreshResult.Done
                }
                RestoreOutcome.UNCHANGED -> {
                    recordManualRefreshOutcome("home", changed = false)
                    ManualRefreshResult.Done
                }
                RestoreOutcome.FAILED -> {
                    recordManualRefreshOutcome("home", changed = false)
                    ManualRefreshResult.Failed
                }
            }
        } catch (_: Exception) {
            recordManualRefreshOutcome("home", changed = false)
            ManualRefreshResult.Failed
        }
    }

    suspend fun manualRefreshPerson(context: Context, person: Person): ManualRefreshResult {
        if (!person.syncEnabled) return ManualRefreshResult.Failed
        val key = "person:${person.id}"
        if (tryAcquireManualRefresh(key) > 0L) return rateLimitedResult(key)
        return when (val result = pullAndApplyResult(context, person)) {
            is PullResult.Applied -> {
                val outcome = result.outcome
                val changed = outcome.changedEntries.isNotEmpty() ||
                    outcome.deletedIds.isNotEmpty() ||
                    outcome.version > person.syncVersion
                recordManualRefreshOutcome(key, changed)
                ManualRefreshResult.Done
            }
            PullResult.Gone -> {
                // Discovered kicked/removed/disabled: local copy now frozen.
                recordManualRefreshOutcome(key, changed = true)
                ManualRefreshResult.Done
            }
            PullResult.Failed -> {
                recordManualRefreshOutcome(key, changed = false)
                ManualRefreshResult.Failed
            }
        }
    }

    /** Owner-only person details update (name/mobile/currency/sharedAsMe). */
    suspend fun updatePersonDetails(context: Context, person: Person): SyncResult {
        val body = JSONObject().apply {
            put("opId", Uuid7.newId())
            put("person", JSONObject().apply {
                put("name", person.name)
                put("mobile", person.mobile)
                put("currency", person.currency)
                put("sharedAsMe", person.sharedAsMe)
                // archived is local-only: never sent to the database.
            })
        }
        val (code, json) = call("PATCH", "/persons/${URLEncoder.encode(person.id, "UTF-8")}", body)
        if (code == -1) return SyncResult(SyncStatus.NOT_SIGNED_IN)
        if (code !in 200..299 || json == null) {
            val error = json?.optString("error").orEmpty()
            return SyncResult(
                when (error) {
                    "quota_full", "quota_exceeded" -> SyncStatus.QUOTA_FULL
                    "forbidden", "owner_only", "owner_only_snapshot" -> SyncStatus.FORBIDDEN
                    else -> SyncStatus.FAILED
                },
            )
        }
        val version = json.optJSONObject("person")?.optLong("version", 0L) ?: 0L
        return SyncResult(SyncStatus.SYNCED, version)
    }

    suspend fun registerDevice(context: Context, token: String): Boolean {
        // The launch-time call used to re-register (and re-read the user row
        // and quota) on every start. Skip the network entirely when this
        // exact account+token pair is already registered on the server;
        // profile refreshes still ride along on the regular sync calls.
        val uid = AuthManager.currentAccount()?.uid ?: return false
        val prefs = context.getSharedPreferences(DEVICE_REG_PREFS, Context.MODE_PRIVATE)
        if (prefs.getString("uid", null) == uid && prefs.getString("token", null) == token) return true
        val (code, _) = call("POST", "/auth/register", JSONObject().put("deviceToken", token))
        if (code in 200..299) {
            prefs.edit().putString("uid", uid).putString("token", token).apply()
        }
        return code in 200..299
    }
}
