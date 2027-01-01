// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.pages.logs

import com.akk.brodue.navigation.BroDueRoutes

import com.akk.brodue.pages.TransactionEntryRow
import com.akk.brodue.pages.amountToLong
import com.akk.brodue.pages.defaultCategories
import com.akk.brodue.pages.formatAmountInput
import com.akk.brodue.pages.minorUnitsToAmount
import com.akk.brodue.pages.orderedCategories
import com.akk.brodue.pages.sanitizeCategoryName
import com.akk.brodue.pages.timefilled

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import com.akk.brodue.auth.rememberAccount
import com.akk.brodue.common.AutoUnfocusOnPageChange
import com.akk.brodue.common.loadCachedBitmap
import com.akk.brodue.common.pushOnce
import com.akk.brodue.common.SearchAutoFocusScript
import com.akk.brodue.common.BroDueSheet
import com.akk.brodue.common.CategoryIcon
import com.akk.brodue.common.CategoryIcons
import com.akk.brodue.common.ShareOptionsContent
import com.akk.brodue.common.showEntryDeletedUndoToast
import com.akk.brodue.common.showPersonDeletedUndoToast
import com.akk.brodue.common.showRestoredToast
import com.akk.brodue.common.TransactionSheetPage
import com.akk.brodue.common.rememberKeyboardScripts
import com.akk.brodue.data.CategoryStore
import com.akk.brodue.data.CurrencyStore
import com.akk.brodue.icons.ionicons.IonIcons
import com.akk.brodue.data.PersonStore
import com.akk.brodue.data.Transaction
import com.akk.brodue.data.identityKey
import com.akk.brodue.auth.AuthManager
import com.akk.brodue.data.TransactionStore
import com.akk.brodue.data.sync.SyncManager
import com.akk.brodue.data.sync.SyncStatus
import com.akk.brodue.model.Category
import com.akk.brodue.model.Person
import com.akk.brodue.model.canEditEntry
import com.akk.brodue.model.effectiveDisplayName
import com.akk.brodue.model.key
import kotlinx.collections.immutable.persistentListOf
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Calendar
import ui.feice.mochi.anim.MochiSprings
import ui.feice.mochi.basic.MochiAvatar
import ui.feice.mochi.basic.MochiBarButton
import ui.feice.mochi.basic.MochiBarGroup
import ui.feice.mochi.basic.MochiBarGroupDropdownItem
import ui.feice.mochi.basic.MochiBarGroupItem
import ui.feice.mochi.basic.MochiBarIconButton
import ui.feice.mochi.basic.MochiButton
import ui.feice.mochi.basic.MochiButtonDefaults
import ui.feice.mochi.basic.MochiButtonStyle
import ui.feice.mochi.basic.MochiCarousel
import ui.feice.mochi.basic.MochiContextMenu
import ui.feice.mochi.basic.MochiDialog
import ui.feice.mochi.basic.MochiDialogDefaults
import ui.feice.mochi.basic.MochiDialogAction
import ui.feice.mochi.basic.MochiDialogActionRole
import ui.feice.mochi.basic.MochiEmptyState
import ui.feice.mochi.basic.MochiIconButton
import ui.feice.mochi.basic.MochiItem
import ui.feice.mochi.basic.MochiSheetHeader
import ui.feice.mochi.basic.MochiLazySheetScaffold
import ui.feice.mochi.basic.MochiSheetScaffold
import ui.feice.mochi.basic.MochiTextField
import ui.feice.mochi.basic.MochiToastHost
import ui.feice.mochi.basic.Text
import ui.feice.mochi.basic.rememberMochiSheetState
import ui.feice.mochi.basic.rememberMochiToastState
import ui.feice.mochi.effect.content.MochiCounterText
import ui.feice.mochi.effect.content.MochiMorphIcon
import ui.feice.mochi.icons.MochiIconStyle
import ui.feice.mochi.icons.MochiIonicon
import ui.feice.mochi.icons.rememberMochiIonicon
import ui.feice.mochi.ios.LocalIosPalette
import ui.feice.mochi.list.MochiListCard
import ui.feice.mochi.list.MochiListDefaults
import ui.feice.mochi.list.MochiListLeadingStyle
import ui.feice.mochi.list.MochiListRow
import ui.feice.mochi.list.mochiListSection
import ui.feice.mochi.list.withMochiItemAnimation
import ui.feice.mochi.list.mochiReorderable
import ui.feice.mochi.list.rememberMochiReorderState
import ui.feice.mochi.list.rows
import ui.feice.mochi.navigation.MochiBackButton
import ui.feice.mochi.navigation.MochiLazyLargeTitleScaffold
import ui.feice.mochi.navigation.MochiNavHost
import ui.feice.mochi.navigation.MochiNavigator
import ui.feice.mochi.navigation.rememberMochiNavigator
import ui.feice.mochi.shape.MochiRoundedRectangle
import ui.feice.mochi.picker.MochiDate
import ui.feice.mochi.picker.MochiTime
import ui.feice.mochi.theme.LocalContentColor
import ui.feice.mochi.theme.MochiDefaults
import ui.feice.mochi.theme.MochiTheme

private const val LogsTransactionRoute = "transaction"
private const val LogsCategoryRoute = "category"
private const val LogsAddCategoryRoute = "add-category"
private const val LogsEditCategoryRoute = "edit-category"
private const val ArchivedPersonRoute = "archived-person"
private const val ArchivedShareRoute = "archived-share"

// Currency symbols in CurrencyStore index order (same list as Settings).
private val defaultCurrencySymbols = listOf("₹", "$", "€", "£", "¥", "₽", "₩", "₺", "₱", "₫")

@Composable
fun LogsPage(
    people: List<Person>,
    onPersonClick: (Person) -> Unit = {},
    onPersonUpdated: (Person) -> Unit = {},
    isLogsTabSelected: Boolean = true,
    searchQuery: String = "",
    searchActive: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val nav = MochiNavigator.current
    val rootRoute = nav?.current
    val context = LocalContext.current
    val palette = LocalIosPalette.current
    val receiveColor = palette.green
    val sendColor = palette.red

    // Signed in account for the header profile avatar; the photo loads
    // through the same cache as changelog images.
    val account = rememberAccount()
    var accountPhoto by remember(account?.photoUrl) { mutableStateOf<ImageBitmap?>(null) }
    LaunchedEffect(account?.photoUrl) {
        val url = account?.photoUrl
        accountPhoto = if (url.isNullOrBlank()) null else loadCachedBitmap(context, url)
    }

    var refreshKey by remember { mutableIntStateOf(0) }
    // All entries from unarchived people together, newest filled time first.
    // Archived persons' entries stay out of Logs (still reachable in the Archive drawer).
    val allEntries = remember(people, refreshKey, rootRoute) {
        people.filter { !it.archived }.flatMap { person ->
            TransactionStore.load(context, person.key).map { person to it }
        }.sortedWith(
            compareByDescending<Pair<Person, Transaction>> { it.second.timefilled }
                .thenByDescending { it.second.timereal },
        )
    }
    // Net balances are grouped by currency symbol: amounts in different currencies are never
    // summed together, so each currency gets its own carousel page below. Only unarchived
    // people count: a currency whose people are all archived gets no carousel page.
    val distinctSymbols = people.filter { !it.archived }.map { it.currency.ifBlank { "₹" } }.distinct()
    // No unarchived person: show the current default currency (not always ₹).
    val fallbackSymbol = defaultCurrencySymbols[
        CurrencyStore.load(context).coerceIn(0, defaultCurrencySymbols.lastIndex)
    ]
    val currencySymbols = if (distinctSymbols.isEmpty()) listOf(fallbackSymbol) else distinctSymbols
    val actualNetByCurrency = currencySymbols.associateWith { symbol ->
        allEntries.sumOf { (person, tx) ->
            if (person.archived || person.currency.ifBlank { "₹" } != symbol) {
                0L
            } else if (tx.type == "Receive") {
                tx.amount
            } else {
                -tx.amount
            }
        }
    }
    // Rolling digits (combined balances + edited entry) play only once this page has fully
    // landed: Home route, Logs tab selected, and no drawer open. Until then the displayed
    // values stay at the last landed ones; saving registers a pending roll from the old amount.
    var showLanded by remember { mutableStateOf(true) }
    var landedNetByCurrency by remember { mutableStateOf(actualNetByCurrency) }
    var landedAmounts by remember {
        mutableStateOf(
            allEntries.associate { (p, tx) -> "${p.key}|${tx.identityKey()}" to tx.amount },
        )
    }
    var pendingRoll by remember { mutableStateOf<Map<String, Long>>(emptyMap()) }

    // Entry drawer state (same edit flow as on the Person page, titled with the person's name).
    val entrySheet = rememberMochiSheetState(detents = listOf(ui.feice.mochi.basic.MochiSheetDetent.Large))
    val entryNav = rememberMochiNavigator(LogsTransactionRoute)
    // Archive drawer (all archived people); its pages are hosted in its own
    // NavHost: list -> read-only person -> share/download or info pages.
    val archiveSheet = rememberMochiSheetState(detents = listOf(ui.feice.mochi.basic.MochiSheetDetent.Large))
    val archiveNav = rememberMochiNavigator("archived")
    var archivePerson by remember { mutableStateOf<Person?>(null) }
    var archivePersonMenuExpanded by remember { mutableStateOf(false) }
    var archiveSortByRealTime by remember { mutableStateOf(false) }
    var archiveSharePerson by remember { mutableStateOf<Person?>(null) }
    var archiveDownloadMode by remember { mutableStateOf(false) }
    val archiveShareToast = rememberMochiToastState()
    val archiveScope = rememberCoroutineScope()
    // True while a synced entry save is uploading: Save shows its loading state.
    var entrySaving by remember { mutableStateOf(false) }
    // Search auto-focus: drawer opens hide the keyboard but keep search focus.
    SearchAutoFocusScript(
        searching = searchActive,
        rootRoute = rootRoute,
        sheetStates = listOf(entrySheet, archiveSheet),
    )
    // Long-press Delete target for the permanent-delete confirm dialog.
    var deletePersonTarget by remember { mutableStateOf<Person?>(null) }
    // Restore target for the restore confirm dialog.
    var restoreConfirmTarget by remember { mutableStateOf<Person?>(null) }
    // Flip to the latest values (rolling them) only once fully landed on this page.
    LaunchedEffect(rootRoute, entrySheet.isVisible, isLogsTabSelected) {
        if (rootRoute == "home" && isLogsTabSelected && !entrySheet.isVisible) {
            delay(300)
            landedNetByCurrency = actualNetByCurrency
            landedAmounts = allEntries.associate { (p, tx) -> "${p.key}|${tx.identityKey()}" to tx.amount }
            showLanded = true
        } else {
            showLanded = false
        }
    }
    var editingPerson by remember { mutableStateOf<Person?>(null) }
    var editingTx by remember { mutableStateOf<Transaction?>(null) }
    // Long-press Delete target (this entry's person + transaction) for the confirm dialog.
    var deleteConfirmEntry by remember { mutableStateOf<Pair<Person, Transaction>?>(null) }
    var entryAmount by remember { mutableStateOf("") }
    var entryNote by remember { mutableStateOf("") }
    var entrySheetType by remember { mutableStateOf("") }
    var entryCategory by remember { mutableStateOf<Category?>(null) }
    var entryEditing by remember { mutableStateOf(false) }
    val cleanDate = remember { MochiDate.today() }
    val cleanTime = remember { MochiTime.now() }
    var entryDate by remember { mutableStateOf(cleanDate) }
    var entryTime by remember { mutableStateOf(cleanTime) }
    val entryCanReset = entryAmount.isNotBlank() || entryNote.isNotBlank() || entryDate != cleanDate || entryTime != cleanTime
    val keyboardScripts = rememberKeyboardScripts()
    LaunchedEffect(entryEditing) {
        if (entryEditing) keyboardScripts.requestAmountFocus()
    }
    var customCategories by remember { mutableStateOf(CategoryStore.load(context)) }
    var categoryOrder by remember { mutableStateOf(CategoryStore.loadOrder(context)) }
    var hiddenCategories by remember { mutableStateOf(CategoryStore.loadHidden(context)) }
    var editingCategoryName by remember { mutableStateOf("") }
    val allCategories = orderedCategories(defaultCategories, customCategories, categoryOrder)
    val visibleCategories = allCategories.filterNot { it.name in hiddenCategories }

    // Opens the entry drawer; long-press Edit goes straight to edit mode.
    fun openEntry(person: Person, tx: Transaction, editing: Boolean = false) {
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = tx.timefilled
        editingPerson = person
        editingTx = tx
        entrySheetType = tx.type
        entryAmount = minorUnitsToAmount(tx.amount)
        entryNote = tx.note
        entryDate = MochiDate(
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH) + 1,
            calendar.get(Calendar.DAY_OF_MONTH),
        )
        entryTime = MochiTime(
            calendar.get(Calendar.HOUR_OF_DAY),
            calendar.get(Calendar.MINUTE),
            calendar.get(Calendar.SECOND),
        )
        entryCategory = if (tx.category.isBlank()) null else Category(tx.category, tx.categoryIcon)
        entryEditing = editing
        entrySheet.show()
    }

    fun saveEntry() {
        val person = editingPerson ?: return
        if (person.frozen) return
        val old = editingTx ?: return
        val updated = Transaction(
            type = entrySheetType.ifBlank { "Send" },
            amount = amountToLong(entryAmount),
            note = entryNote.trim(),
            timefilled = timefilled(entryDate, entryTime),
            // Always refresh the real saved time on edit.
            timereal = System.currentTimeMillis(),
            category = entryCategory?.name.orEmpty(),
            categoryIcon = entryCategory?.icon.orEmpty(),
            id = old.id,
            createdBy = old.createdBy,
            createdByName = old.createdByName,
            createdByPhotoUrl = old.createdByPhotoUrl,
            updatedBy = AuthManager.currentAccount()?.uid.orEmpty(),
            updatedByName = AuthManager.currentAccount()?.name.orEmpty(),
            updatedByPhotoUrl = AuthManager.currentAccount()?.photoUrl.orEmpty(),
        )
        val key = person.key
        val stored = TransactionStore.load(context, key)
        val newList = stored.map { if (it.identityKey() == old.identityKey()) updated else it }
        fun applyLocal() {
            TransactionStore.save(context, key, newList)
            refreshKey++
            // Roll this entry's amount from its previous value once the drawer has closed.
            pendingRoll = pendingRoll + ("${person.key}|${updated.identityKey()}" to old.amount)
            // Stay in the drawer after saving: show the just-saved entry read-only again.
            editingTx = updated
            entrySheetType = updated.type
            entryAmount = minorUnitsToAmount(updated.amount)
            entryNote = updated.note
            entryCategory = if (updated.category.isBlank()) null else Category(updated.category, updated.categoryIcon)
            entryEditing = false
        }
        if (person.syncEnabled) {
            // Cloud-first: keep the Save button loading until the entry is
            // actually saved in the database; only then apply it locally.
            // No internet = entry is not added, the drawer stays in edit mode.
            entrySaving = true
            archiveScope.launch {
                val result = SyncManager.pushEntry(context, person, updated)
                entrySaving = false
                if (result.status == SyncStatus.SYNCED) {
                    if (result.version > 0) {
                        val storedPerson = PersonStore.load(context).firstOrNull { it.id == person.id }
                        if (storedPerson != null && storedPerson.syncVersion != result.version) {
                            val updatedPerson = storedPerson.copy(syncVersion = result.version)
                            PersonStore.save(context, PersonStore.load(context).map { if (it.id == updatedPerson.id) updatedPerson else it })
                            onPersonUpdated(updatedPerson)
                        }
                    }
                    applyLocal()
                } else {
                    val title = when (result.status) {
                        SyncStatus.NOT_SIGNED_IN -> "Couldn't save - sign in to sync"
                        SyncStatus.QUOTA_FULL -> "Couldn't save - sync limit reached"
                        SyncStatus.FORBIDDEN -> "Couldn't save - you are no longer in this group"
                        else -> "Couldn't save - check your internet and try again"
                    }
                    archiveShareToast.show(title = title, durationMillis = 5000)
                }
            }
        } else {
            applyLocal()
        }
    }

    // Runs an archive dropdown action only after the close morph has fully landed
    // (150ms dismiss pause + 500ms tween): mutating state or opening anything at
    // tap time recomposes the sheet content mid-morph and the person flickers out
    // for a couple of frames instead of smoothly returning into place.
    fun archiveDelayed(action: () -> Unit) {
        archiveScope.launch {
            delay(750)
            action()
        }
    }

    // Opens the dialer for this person (same as the info page call button);
    // without a saved number, shows a no-number toast instead.
    fun callPerson(person: Person) {
        if (person.mobile.isBlank()) {
            archiveShareToast.show(
                title = "No number",
                icon = { tint ->
                    Image(
                        imageVector = IonIcons.CallOutline,
                        contentDescription = null,
                        colorFilter = ColorFilter.tint(tint),
                        modifier = Modifier.size(24.dp),
                    )
                },
                durationMillis = 3500,
            )
            return
        }
        runCatching {
            context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:${person.mobile}")))
        }
    }

    // Restore from the archive: only the archived flag flips back.
    fun restorePerson(person: Person) {
        val updated = person.copy(archived = false)
        PersonStore.save(context, PersonStore.load(context).map { if (it.id == person.id) updated else it })
        onPersonUpdated(updated)
        showRestoredToast(archiveShareToast, updated)
    }

    // Permanent delete: removes the person and all of their entries, with an
    // Undo toast ("<name> - Deleted") that restores both at the original position.
    fun deletePerson(person: Person) {
        val people = PersonStore.load(context)
        val index = people.indexOfFirst { it.id == person.id }
        val key = person.key
        val deletedTransactions = TransactionStore.load(context, key)
        PersonStore.save(context, people.filterNot { it.id == person.id })
        TransactionStore.remove(context, key)
        onPersonUpdated(person)
        showPersonDeletedUndoToast(archiveShareToast, person.name) {
            TransactionStore.save(context, key, deletedTransactions)
            val current = PersonStore.load(context).toMutableList()
            if (current.none { it.id == person.id }) {
                current.add(index.coerceIn(0, current.size), person)
                PersonStore.save(context, current)
            }
            onPersonUpdated(person)
        }
    }

    // Deletes an entry and offers Undo via toast ("<amount> - Deleted").
    fun deleteEntryWithUndo(person: Person, tx: Transaction) {
        val key = person.key
        val stored = TransactionStore.load(context, key)
        TransactionStore.save(context, key, stored.filterNot { it.identityKey() == tx.identityKey() })
        refreshKey++
        val symbol = person.currency.ifBlank { "₹" }
        showEntryDeletedUndoToast(
            archiveShareToast,
            symbol + formatAmountInput(minorUnitsToAmount(tx.amount)),
        ) {
            val current = TransactionStore.load(context, key)
            TransactionStore.save(context, key, current + tx)
            refreshKey++
            // Signal the change so Home balances refresh immediately.
            onPersonUpdated(person)
        }
    }

    fun deleteEntry() {
        val person = editingPerson ?: return
        val old = editingTx ?: return
        deleteEntryWithUndo(person, old)
        editingTx = null
        entryEditing = false
        entrySheet.hide()
    }

    MochiLazyLargeTitleScaffold(
        title = "Logs",
        modifier = modifier,
        actions = {
            // Archive + Settings merged into one connected button group, registered
            // for the shared-bar morph: opening Settings morphs this group into
            // the Settings header's GitHub button (the settings item shares its
            // id, so the gear crossfades into the logo). Safe to register now
            // that the tab switcher composes only the selected page, so this
            // group is never registered while Home is showing.
            MochiBarGroup(navId = "logs.trailing") {
                MochiBarGroupItem(
                    onClick = { archiveSheet.show() },
                    modifier = Modifier.semantics { contentDescription = "Archived" },
                    navId = "logs.trailing.archive",
                    contentKey = "archive",
                ) {
                    Image(
                        imageVector = IonIcons.ArchiveOutline,
                        contentDescription = null,
                        colorFilter = ColorFilter.tint(LocalContentColor.current),
                        modifier = Modifier.size(20.9.dp),
                    )
                }
                MochiBarGroupItem(
                    onClick = { nav?.pushOnce(BroDueRoutes.Settings) },
                    modifier = Modifier.semantics {
                        contentDescription = if (account != null) "Account" else "Settings"
                    },
                    navId = "logs.trailing.settings",
                    contentKey = "settings",
                ) {
                    if (account != null) {
                        // Signed in: profile avatar in place of the gear. It still
                        // opens Settings (account and sign out live there) and
                        // keeps the same nav id so the shared-bar morph is unchanged.
                        val initials = account.name?.trim()?.takeIf { it.isNotBlank() }
                            ?.split(Regex("\\s+"))
                            ?.filter { it.isNotEmpty() }
                            ?.take(2)
                            ?.joinToString("") { it.first().uppercase() }
                            ?.takeIf { it.isNotEmpty() }
                            ?: account.email?.trim()?.firstOrNull()?.let { "${it.uppercase()}" }
                            ?: "?"
                        if (accountPhoto != null) {
                            MochiAvatar(size = 28.dp) {
                                Image(
                                    painter = BitmapPainter(accountPhoto!!),
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize(),
                                )
                            }
                        } else {
                            MochiAvatar(initials = initials, size = 28.dp)
                        }
                    } else {
                        Image(
                            imageVector = IonIcons.SettingsOutline,
                            contentDescription = null,
                            colorFilter = ColorFilter.tint(LocalContentColor.current),
                            modifier = Modifier.size(20.9.dp),
                        )
                    }
                }
            }
        },
    ) {
        item(key = "net-balance", contentType = null) {
            if (currencySymbols.size == 1) {
                val symbol = currencySymbols.first()
                MochiListCard {
                    LogsNetBalanceContent(
                        symbol = symbol,
                        displayedNet = if (showLanded) {
                            actualNetByCurrency[symbol] ?: 0L
                        } else {
                            landedNetByCurrency[symbol] ?: 0L
                        },
                        receiveColor = receiveColor,
                        sendColor = sendColor,
                        modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                    )
                }
            } else {
                // One page per currency; keyed by page count so the pager resets if currencies appear or go away.
                key(currencySymbols.size) {
                    MochiCarousel(
                        pageCount = currencySymbols.size,
                        height = 104.dp,
                        cornerRadius = 26.dp,
                    ) { page ->
                        val symbol = currencySymbols[page]
                        Box(
                            modifier = Modifier.fillMaxSize()
                                .background(MochiDefaults.groupedContainer()),
                        ) {
                            LogsNetBalanceContent(
                                symbol = symbol,
                                displayedNet = if (showLanded) {
                                    actualNetByCurrency[symbol] ?: 0L
                                } else {
                                    landedNetByCurrency[symbol] ?: 0L
                                },
                                receiveColor = receiveColor,
                                sendColor = sendColor,
                                modifier = Modifier.fillMaxSize().padding(vertical = 16.dp),
                            )
                        }
                    }
                }
            }
        }
        val searchText = searchQuery.trim()
        val shownEntries = if (searchText.isEmpty()) {
            allEntries
        } else {
            // Search matches entry amount (formatted or raw) or note.
            allEntries.filter { (_, tx) ->
                tx.note.contains(searchText, ignoreCase = true) ||
                    formatAmountInput(minorUnitsToAmount(tx.amount)).contains(searchText) ||
                    tx.amount.toString().contains(searchText)
            }
        }
        if (shownEntries.isEmpty()) {
            item(key = "empty") {
                if (searchText.isNotEmpty() && allEntries.isNotEmpty()) {
                    // Entries exist but none match: icon + text, like Home.
                    MochiEmptyState(
                        title = "No Result Found",
                        icon = {
                            Image(
                                imageVector = IonIcons.PersonCircleOutline,
                                contentDescription = null,
                                colorFilter = ColorFilter.tint(LocalContentColor.current),
                                modifier = Modifier.size(56.dp),
                            )
                        },
                    )
                } else {
                    MochiEmptyState("No logs")
                }
            }
        } else {
            mochiListSection(key = "all-logs") {
                rows(shownEntries, key = { (person, tx) -> "${person.key}|${tx.identityKey()}" }) { (person, tx) ->
                    val entryKey = "${person.key}|${tx.identityKey()}"
                    val fromAmount = pendingRoll[entryKey]
                    val displayAmount = if (showLanded) {
                        tx.amount
                    } else {
                        landedAmounts[entryKey] ?: fromAmount ?: tx.amount
                    }
                    val rollDirection = fromAmount?.let { tx.amount.compareTo(it) } ?: 0
                    TransactionEntryRow(
                        tx = tx,
                        accent = if (tx.type == "Send") sendColor else receiveColor,
                        currencySymbol = person.currency.ifBlank { "₹" },
                        displayAmount = displayAmount,
                        rollDirection = rollDirection,
                        titleLabel = person.name,
                        onClick = { openEntry(person, tx) },
                        onLongPressEdit = { openEntry(person, tx, editing = true) },
                        onLongPressDelete = { deleteConfirmEntry = person to tx },
                        showLongPressMenu = person.canEditEntry(tx, AuthManager.currentAccount()?.uid),
                        authorName = if (person.syncEnabled || person.frozen) tx.updatedByName.ifBlank {
                            if (tx.updatedBy.isNotBlank() && tx.updatedBy == AuthManager.currentAccount()?.uid) {
                                AuthManager.currentAccount()?.name.orEmpty()
                            } else {
                                tx.createdByName.ifBlank {
                                    if (tx.createdBy.isNotBlank() && tx.createdBy == AuthManager.currentAccount()?.uid) {
                                        AuthManager.currentAccount()?.name.orEmpty()
                                    } else {
                                        person.ownerName
                                    }
                                }
                            }
                        } else "",
                        authorPhotoUrl = if (person.syncEnabled || person.frozen) tx.updatedByPhotoUrl.ifBlank {
                            if (tx.updatedBy.isNotBlank() && tx.updatedBy == AuthManager.currentAccount()?.uid) {
                                AuthManager.currentAccount()?.photoUrl.orEmpty()
                            } else {
                                tx.createdByPhotoUrl.ifBlank {
                                    if (tx.createdBy.isNotBlank() && tx.createdBy == AuthManager.currentAccount()?.uid) {
                                        AuthManager.currentAccount()?.photoUrl.orEmpty()
                                    } else {
                                        person.ownerPhotoUrl
                                    }
                                }
                            }
                        } else "",
                    )
                }
            }
        }
    }

    // Reset to the root page only once the close animation has fully finished
    // (onDismiss), so an inner page does not slide back during the exit.
    BroDueSheet(
        state = entrySheet,
        navigator = entryNav,
        onDismiss = { if (entryNav.canPop) entryNav.popTo(0) },
    ) {
        AutoUnfocusOnPageChange(navigator = entryNav, sheetState = entrySheet)
        MochiNavHost(entryNav) { route ->
            when (route) {
                LogsCategoryRoute -> {
                    val reorderState = rememberMochiReorderState { from, to ->
                        val reordered = allCategories.toMutableList().apply { add(to, removeAt(from)) }
                        val order = reordered.map { it.name }
                        categoryOrder = order
                        CategoryStore.saveOrder(context, order)
                    }
                    MochiSheetScaffold(
                        header = {
                            MochiSheetHeader(
                                title = "Categories",
                                navigationIcon = { MochiBackButton() },
                                actions = {
                                    MochiBarIconButton(
                                        onClick = { entryNav.pushOnce(LogsAddCategoryRoute) },
                                        enabled = true,
                                        modifier = Modifier.semantics { contentDescription = "Add Category" },
                                        navId = "add-category",
                                        contentKey = "add",
                                    ) {
                                        MochiIonicon("add", size = 22.dp)
                                    }
                                },
                            )
                        },
                    ) {
                        MochiListCard(showDividers = !reorderState.isDragging) {
                            allCategories.forEachIndexed { index, category ->
                                val isCustom = customCategories.any { it.name == category.name }
                                MochiListRow(
                                    title = category.name,
                                    modifier = Modifier.mochiReorderable(
                                        state = reorderState,
                                        key = category.name,
                                        index = index,
                                        liftedColor = MochiTheme.colorScheme.surfaceContainer,
                                    ),
                                    onClick = if (isCustom) {
                                        {
                                            editingCategoryName = category.name
                                            entryNav.pushOnce(LogsEditCategoryRoute)
                                        }
                                    } else null,
                                    enabled = isCustom,
                                    leadingStyle = MochiListLeadingStyle.Tile,
                                    leading = { CategoryIcon(category.icon, size = 24.dp) },
                                    trailing = {
                                        Row(
                                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                        ) {
                                            val hidden = category.name in hiddenCategories
                                            MochiIconButton(
                                                onClick = {
                                                    val name = category.name
                                                    hiddenCategories = if (name in hiddenCategories) {
                                                        hiddenCategories - name
                                                    } else {
                                                        hiddenCategories + name
                                                    }
                                                    CategoryStore.saveHidden(context, hiddenCategories)
                                                },
                                                modifier = Modifier.semantics {
                                                    contentDescription = if (hidden) "Unhide ${category.name}" else "Hide ${category.name}"
                                                },
                                                style = MochiButtonStyle.Tonal,
                                                colors = MochiButtonDefaults.colors(MochiButtonStyle.Tonal).copy(
                                                    container = Color.Transparent,
                                                    pressedContainer = Color.Transparent,
                                                    disabledContainer = Color.Transparent,
                                                    outline = Color.Transparent,
                                                ),
                                                size = 32.dp,
                                            ) {
                                                val eyeIcon = rememberMochiIonicon(if (hidden) "eye-off" else "eye", MochiIconStyle.Outline)
                                                eyeIcon?.let { MochiMorphIcon(it, size = 24.dp) }
                                            }
                                            MochiIonicon("reorder-two", size = 20.dp, contentDescription = "Drag to reorder")
                                        }
                                    },
                                )
                            }
                        }
                    }
                }
                LogsAddCategoryRoute -> {
                    var newCategory by remember { mutableStateOf("") }
                    var selectedIcon by remember { mutableStateOf<String?>(null) }
                    val trimmedName = newCategory.trim()
                    val canAddCategory = newCategory.isNotBlank() &&
                        selectedIcon != null &&
                        trimmedName !in defaultCategories.map { it.name } &&
                        trimmedName !in customCategories.map { it.name }
                    val addColors = if (canAddCategory) {
                        MochiButtonDefaults.colors(MochiButtonStyle.Filled)
                    } else {
                        MochiButtonDefaults.barColors()
                    }
                    MochiSheetScaffold(
                        header = {
                            MochiSheetHeader(
                                title = "Add Category",
                                navigationIcon = {
                                    MochiBackButton(onClick = {
                                        entryNav.pop()
                                    })
                                },
                                actions = {
                                    MochiBarButton(
                                        text = "Add",
                                        onClick = {
                                            val name = newCategory.trim()
                                            val icon = selectedIcon ?: return@MochiBarButton
                                            if (name.isEmpty() ||
                                                name in defaultCategories.map { it.name } ||
                                                name in customCategories.map { it.name }
                                            ) return@MochiBarButton
                                            customCategories = customCategories + Category(name = name, icon = icon)
                                            CategoryStore.save(context, customCategories)
                                            newCategory = ""
                                            selectedIcon = null
                                            entryNav.popTo(1)
                                        },
                                        enabled = canAddCategory,
                                        colors = addColors,
                                        navId = "save",
                                    )
                                },
                            )
                        },
                    ) {
                        MochiTextField(
                            value = newCategory,
                            onValueChange = { newCategory = sanitizeCategoryName(it) },
                            placeholder = "Category Name",
                            leading = { MochiIonicon("create") },
                            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
                        )
                        CategoryIcons.list.chunked(5).forEach { rowIcons ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                rowIcons.forEach { icon ->
                                    MochiButton(
                                        onClick = { selectedIcon = icon.key },
                                        modifier = Modifier.weight(1f).aspectRatio(1f),
                                        style = if (selectedIcon == icon.key) MochiButtonStyle.Filled else MochiButtonStyle.Tonal,
                                        contentPadding = PaddingValues(0.dp),
                                        minHeight = 0.dp,
                                        cornerRadius = 20.dp,
                                    ) {
                                        CategoryIcon(icon.key, size = 24.dp)
                                    }
                                }
                                repeat(5 - rowIcons.size) {
                                    Spacer(Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
                LogsEditCategoryRoute -> {
                    val editingCategory = customCategories.firstOrNull { it.name == editingCategoryName }
                    var newCategory by remember(editingCategory) { mutableStateOf(editingCategory?.name ?: "") }
                    var selectedIcon by remember(editingCategory) { mutableStateOf(editingCategory?.icon) }
                    var deleteCategoryDialog by remember { mutableStateOf(false) }
                    val oldName = editingCategory?.name.orEmpty()
                    val originalIcon = editingCategory?.icon.orEmpty()
                    val trimmedName = newCategory.trim()
                    val hasChanges = trimmedName != oldName || selectedIcon != originalIcon
                    val canEditCategory = newCategory.isNotBlank() &&
                        selectedIcon != null &&
                        hasChanges &&
                        trimmedName !in defaultCategories.map { it.name } &&
                        trimmedName !in customCategories.filter { it.name != oldName }.map { it.name }
                    val editColors = if (canEditCategory) {
                        MochiButtonDefaults.colors(MochiButtonStyle.Filled)
                    } else {
                        MochiButtonDefaults.barColors()
                    }
                    MochiSheetScaffold(
                        header = {
                            MochiSheetHeader(
                                title = "Edit Category",
                                navigationIcon = {
                                    MochiBackButton(onClick = {
                                        entryNav.pop()
                                    })
                                },
                                actions = {
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        MochiBarIconButton(
                                            onClick = { deleteCategoryDialog = true },
                                            modifier = Modifier.semantics { contentDescription = "Delete Category" },
                                            navId = "delete-category",
                                            contentKey = "trash",
                                            colors = MochiButtonDefaults.barColors(),
                                        ) {
                                            MochiIonicon("trash", size = 22.dp, tint = sendColor)
                                        }
                                        MochiBarButton(
                                            text = "Save",
                                            onClick = {
                                                val name = newCategory.trim()
                                                val icon = selectedIcon ?: return@MochiBarButton
                                                if (name.isEmpty() ||
                                                    name in defaultCategories.map { it.name } ||
                                                    name in customCategories.filter { it.name != oldName }.map { it.name }
                                                ) return@MochiBarButton
                                                customCategories = customCategories.map { category ->
                                                    if (category.name == oldName) Category(name = name, icon = icon) else category
                                                }
                                                categoryOrder = categoryOrder.map { if (it == oldName) name else it }
                                                CategoryStore.save(context, customCategories)
                                                CategoryStore.saveOrder(context, categoryOrder)
                                                editingCategoryName = ""
                                                entryNav.popTo(1)
                                            },
                                            enabled = canEditCategory,
                                            colors = editColors,
                                            navId = "save",
                                        )
                                    }
                                },
                            )
                        },
                    ) {
                        // Delete confirmation: removing the category leaves saved entries unchanged.
                        MochiDialog(
                            visible = deleteCategoryDialog,
                            onDismissRequest = { deleteCategoryDialog = false },
                            title = "Delete category?",
                            message = "\"$oldName\" will be removed from your categories. This will not affect entries already saved with it. They will remain unchanged.",
                                colors = MochiDialogDefaults.colors(container = MochiTheme.colorScheme.surfaceContainerLowest, message = MochiTheme.colorScheme.onSurfaceVariant),
                            actions = persistentListOf(
                                MochiDialogAction(
                                    label = "Cancel",
                                    role = MochiDialogActionRole.Cancel,
                                    onClick = { deleteCategoryDialog = false },
                                ),
                                MochiDialogAction(
                                    label = "Delete",
                                    role = MochiDialogActionRole.Destructive,
                                    onClick = {
                                        deleteCategoryDialog = false
                                        customCategories = customCategories.filterNot { it.name == oldName }
                                        categoryOrder = categoryOrder.filterNot { it == oldName }
                                        CategoryStore.save(context, customCategories)
                                        CategoryStore.saveOrder(context, categoryOrder)
                                        editingCategoryName = ""
                                        entryNav.popTo(1)
                                    },
                                ),
                            ),
                        )
                        MochiTextField(
                            value = newCategory,
                            onValueChange = { newCategory = sanitizeCategoryName(it) },
                            placeholder = "Category Name",
                            leading = { MochiIonicon("create") },
                            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
                        )
                        CategoryIcons.list.chunked(5).forEach { rowIcons ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                rowIcons.forEach { icon ->
                                    MochiButton(
                                        onClick = { selectedIcon = icon.key },
                                        modifier = Modifier.weight(1f).aspectRatio(1f),
                                        style = if (selectedIcon == icon.key) MochiButtonStyle.Filled else MochiButtonStyle.Tonal,
                                        contentPadding = PaddingValues(0.dp),
                                        minHeight = 0.dp,
                                        cornerRadius = 20.dp,
                                    ) {
                                        CategoryIcon(icon.key, size = 24.dp)
                                    }
                                }
                                repeat(5 - rowIcons.size) {
                                    Spacer(Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
                else -> TransactionSheetPage(
                    sheetType = entrySheetType,
                    amount = entryAmount,
                    note = entryNote,
                    date = entryDate,
                    time = entryTime,
                    canReset = entryCanReset,
                    sendColor = sendColor,
                    receiveColor = receiveColor,
                    currencySymbol = editingPerson?.currency?.ifBlank { "₹" } ?: "₹",
                    visibleCategories = visibleCategories,
                    selectedCategory = entryCategory,
                    onClose = { entrySheet.hide() },
                    onReset = {
                        entryAmount = ""
                        entryNote = ""
                        entryDate = cleanDate
                        entryTime = cleanTime
                    },
                    onSave = { saveEntry() },
                    onAmountChange = { entryAmount = it },
                    onNoteChange = { entryNote = it },
                    onDateChange = { entryDate = it },
                    onTimeChange = { entryTime = it },
                    onCategorySelect = { entryCategory = it },
                    onAddCategory = {
                        entryNav.pushOnce(LogsCategoryRoute)
                    },
                    readOnly = !entryEditing,
                    showReset = false,
                    alwaysShowSelectedCategory = true,
                    savedAtMillis = editingTx?.timereal,
                    authorName = if (editingPerson?.syncEnabled == true || editingPerson?.frozen == true) editingTx?.let { tx ->
                        // Last editor first; then original author; then owner fallback.
                        tx.updatedByName.ifBlank {
                            if (tx.updatedBy.isNotBlank() && tx.updatedBy == AuthManager.currentAccount()?.uid) {
                                AuthManager.currentAccount()?.name.orEmpty()
                            } else {
                                tx.createdByName.ifBlank {
                                    if (tx.createdBy.isNotBlank() && tx.createdBy == AuthManager.currentAccount()?.uid) {
                                        AuthManager.currentAccount()?.name.orEmpty()
                                    } else {
                                        editingPerson?.ownerName.orEmpty()
                                    }
                                }
                            }
                        }
                    } ?: "" else "",
                    authorPhotoUrl = if (editingPerson?.syncEnabled == true || editingPerson?.frozen == true) editingTx?.let { tx ->
                        tx.updatedByPhotoUrl.ifBlank {
                            if (tx.updatedBy.isNotBlank() && tx.updatedBy == AuthManager.currentAccount()?.uid) {
                                AuthManager.currentAccount()?.photoUrl.orEmpty()
                            } else {
                                tx.createdByPhotoUrl.ifBlank {
                                    if (tx.createdBy.isNotBlank() && tx.createdBy == AuthManager.currentAccount()?.uid) {
                                        AuthManager.currentAccount()?.photoUrl.orEmpty()
                                    } else {
                                        editingPerson?.ownerPhotoUrl.orEmpty()
                                    }
                                }
                            }
                        }
                    } ?: "" else "",
                    headerTitle = editingPerson?.effectiveDisplayName,
                    entryPersonName = editingPerson?.effectiveDisplayName,
                    showTypeSegment = true,
                    onTypeChange = { entrySheetType = it },
                    saving = entrySaving,
                    onEdit = if (editingTx != null && editingPerson?.canEditEntry(editingTx!!, AuthManager.currentAccount()?.uid) == true) {
                        { entryEditing = true }
                    } else {
                        null
                    },
                    onExitEdit = { orig ->
                        // Exit editing without saving; restore the original values captured on entering edit mode.
                        entryEditing = false
                        entryAmount = orig.amount
                        entryNote = orig.note
                        entryDate = orig.date
                        entryTime = orig.time
                        entryCategory = orig.selectedCategory
                        if (orig.type.isNotBlank()) entrySheetType = orig.type
                    },
                    onDelete = { deleteEntry() },
                    amountModifier = keyboardScripts.amountModifier(),
                    noteModifier = keyboardScripts.noteModifier(),
                )
            }
        }
    }

    // Archive drawer: every archived person, same row look as Home (avatar, name,
    // net balance). Tapping a person pushes their read-only page (net balance +
    // entries; restore first to add/edit/delete). Reset to the list on dismiss,
    // only after the close animation finishes (onDismiss).
    BroDueSheet(
        state = archiveSheet,
        navigator = archiveNav,
        onDismiss = { if (archiveNav.canPop) archiveNav.popTo(0) },
    ) {
        AutoUnfocusOnPageChange(navigator = archiveNav, sheetState = archiveSheet)
        MochiNavHost(archiveNav) { route ->
        when (route) {
        ArchivedPersonRoute -> {
            val person = archivePerson
            if (person == null) {
                MochiEmptyState("No archived people")
            } else {
                val personSymbol = person.currency.ifBlank { "₹" }
                val allTxs = remember(person) {
                    TransactionStore.load(context, person.key)
                }
                // Same sorting rule as PersonPage: Filled Time groups entries into
                // separate tables wherever the chronological running balance returns
                // to zero (shown newest first); Real Time is one flat list.
                val entryGroups: List<List<Transaction>> = remember(allTxs, archiveSortByRealTime) {
                    val sorted = allTxs.sortedWith(
                        compareByDescending<Transaction> { if (archiveSortByRealTime) it.timereal else it.timefilled }
                            .thenByDescending { it.timereal },
                    )
                    if (archiveSortByRealTime) {
                        listOf(sorted)
                    } else {
                        val chronological = allTxs.sortedWith(
                            compareBy<Transaction> { it.timefilled }.thenBy { it.timereal },
                        )
                        val groups = mutableListOf<List<Transaction>>()
                        var running = 0L
                        var current = mutableListOf<Transaction>()
                        for (tx in chronological) {
                            current += tx
                            running += if (tx.type == "Receive") tx.amount else -tx.amount
                            if (running == 0L) {
                                groups += current
                                current = mutableListOf<Transaction>()
                            }
                        }
                        if (current.isNotEmpty()) groups += current
                        groups.asReversed().map { it.asReversed() }
                    }
                }
                val personNet = allTxs.sumOf { tx -> if (tx.type == "Receive") tx.amount else -tx.amount }
                val netColor = when {
                    personNet > 0 -> receiveColor
                    personNet < 0 -> sendColor
                    else -> MochiTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                }
                // Same opaque card color as the archive list: shared by the list
                // card and every entry row background, so entry rows match the
                // card exactly inside this (possibly glass) sheet.
                val cardBg = MochiTheme.colorScheme.run { if (isDark) surfaceContainerHigh else surfaceContainerLowest }
                val entryColors = MochiListDefaults.colors(container = cardBg)
                MochiLazySheetScaffold(
                    header = {
                        MochiSheetHeader(
                            title = person.name,
                            navigationIcon = { MochiBackButton() },
                            actions = {
                                // Same trailing group as PersonPage, with the sort button
                                // replaced by restore; dropdown menu holds the sort submenu
                                // at the top (divider below it), then Share/Download, and
                                // Delete at the very bottom (red, divider). No info in archive.
                                MochiBarGroup(navId = "archived.trailing") {
                                    MochiBarGroupItem(
                                        onClick = { restoreConfirmTarget = person },
                                        modifier = Modifier.semantics { contentDescription = "Restore" },
                                        navId = "archived.trailing.restore",
                                        contentKey = "refresh",
                                    ) {
                                        Image(
                                            imageVector = IonIcons.Refresh,
                                            contentDescription = null,
                                            colorFilter = ColorFilter.tint(LocalContentColor.current),
                                            modifier = Modifier.size(19.8.dp),
                                        )
                                    }
                                    MochiBarGroupDropdownItem(
                                        expanded = archivePersonMenuExpanded,
                                        onExpandedChange = { archivePersonMenuExpanded = it },
                                        items = persistentListOf(
                                            MochiItem(
                                                label = "Sort by",
                                                icon = { tint ->
                                                    Image(
                                                        imageVector = if (archiveSortByRealTime) IonIcons.TimeOutline else IonIcons.CalendarOutline,
                                                        contentDescription = null,
                                                        colorFilter = ColorFilter.tint(tint),
                                                        modifier = Modifier.size(24.dp),
                                                    )
                                                },
                                                submenu = persistentListOf(
                                                    MochiItem(
                                                        label = "Filled Time",
                                                        checked = !archiveSortByRealTime,
                                                        icon = { tint ->
                                                            Image(
                                                                imageVector = IonIcons.CalendarOutline,
                                                                contentDescription = null,
                                                                colorFilter = ColorFilter.tint(tint),
                                                                modifier = Modifier.size(24.dp),
                                                            )
                                                        },
                                                        onClick = { archiveSortByRealTime = false },
                                                    ),
                                                    MochiItem(
                                                        label = "Real Time",
                                                        checked = archiveSortByRealTime,
                                                        icon = { tint ->
                                                            Image(
                                                                imageVector = IonIcons.TimeOutline,
                                                                contentDescription = null,
                                                                colorFilter = ColorFilter.tint(tint),
                                                                modifier = Modifier.size(24.dp),
                                                            )
                                                        },
                                                        onClick = { archiveSortByRealTime = true },
                                                    ),
                                                ),
                                            ),
                                            MochiItem(
                                                label = "Call",
                                                divider = true,
                                                icon = { tint ->
                                                    Image(
                                                        imageVector = IonIcons.CallOutline,
                                                        contentDescription = null,
                                                        colorFilter = ColorFilter.tint(tint),
                                                        modifier = Modifier.size(24.dp),
                                                    )
                                                },
                                            ),
                                            MochiItem(
                                                label = "Share",
                                                icon = { tint ->
                                                    Image(
                                                        imageVector = IonIcons.ShareOutline,
                                                        contentDescription = null,
                                                        colorFilter = ColorFilter.tint(tint),
                                                        modifier = Modifier.size(24.dp),
                                                    )
                                                },
                                            ),
                                            MochiItem(
                                                label = "Download",
                                                icon = { tint ->
                                                    Image(
                                                        imageVector = IonIcons.DownloadOutline,
                                                        contentDescription = null,
                                                        colorFilter = ColorFilter.tint(tint),
                                                        modifier = Modifier.size(24.dp),
                                                    )
                                                },
                                            ),
                                            MochiItem(
                                                label = "Delete",
                                                destructive = true,
                                                divider = true,
                                                icon = { tint ->
                                                    Image(
                                                        imageVector = IonIcons.TrashOutline,
                                                        contentDescription = null,
                                                        colorFilter = ColorFilter.tint(tint),
                                                        modifier = Modifier.size(24.dp),
                                                    )
                                                },
                                            ),
                                        ),
                                        onItemClick = { index ->
                                            when (index) {
                                                1 -> archiveDelayed { callPerson(person) }
                                                2 -> archiveDelayed {
                                                    archiveSharePerson = person
                                                    archiveDownloadMode = false
                                                    archiveNav.pushOnce(ArchivedShareRoute)
                                                }
                                                3 -> archiveDelayed {
                                                    archiveSharePerson = person
                                                    archiveDownloadMode = true
                                                    archiveNav.pushOnce(ArchivedShareRoute)
                                                }
                                                else -> archiveDelayed { deletePersonTarget = person }
                                            }
                                        },
                                        navId = "archived.trailing.info",
                                        contentKey = "ellipsis-vertical",
                                    ) {
                                        Image(
                                            imageVector = IonIcons.EllipsisVertical,
                                            contentDescription = null,
                                            colorFilter = ColorFilter.tint(LocalContentColor.current),
                                            modifier = Modifier.size(19.8.dp),
                                        )
                                    }
                                }
                            },
                        )
                    },
                ) {
                    withMochiItemAnimation().apply {
                            item(key = "net-balance") {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(top = 16.dp, bottom = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            text = "Net Balance",
                            style = MochiTheme.textStyles.subhead,
                        )
                        Text(
                            text = if (personNet < 0) {
                                "-$personSymbol${formatAmountInput(minorUnitsToAmount(-personNet))}"
                            } else {
                                "$personSymbol${formatAmountInput(minorUnitsToAmount(personNet))}"
                            },
                            style = MochiTheme.textStyles.largeTitle,
                            color = netColor,
                        )
                    }
                            }
                    if (allTxs.isEmpty()) {
                        item(key = "empty") { MochiEmptyState("No transactions") }
                    } else {
                        entryGroups.forEachIndexed { displayIndex, group ->
                            val chronologicalIndex = if (archiveSortByRealTime) 0 else entryGroups.size - 1 - displayIndex
                            mochiListSection(
                                key = "archived-transactions-$chronologicalIndex",
                                colors = entryColors,
                            ) {
                                rows(group, key = { it.identityKey() }) { tx ->
                                    TransactionEntryRow(
                                        tx = tx,
                                        accent = if (tx.type == "Send") sendColor else receiveColor,
                                        currencySymbol = personSymbol,
                                        displayAmount = tx.amount,
                                        rollDirection = 0,
                                        onClick = {},
                                        showLongPressMenu = false,
                                        rowBackground = cardBg,
                                    )
                                }
                            }
                        }
                    }
                            }
                }
            }
        }
        ArchivedShareRoute -> {
            val sharePerson = archiveSharePerson
            if (sharePerson == null) {
                MochiEmptyState("No archived people")
            } else {
                val shareTxs = remember(sharePerson) {
                    TransactionStore.load(context, sharePerson.key)
                }
                val shareNet = shareTxs.sumOf { tx -> if (tx.type == "Receive") tx.amount else -tx.amount }
                Column(Modifier.fillMaxSize().navigationBarsPadding()) {
                    MochiSheetHeader(
                        title = if (archiveDownloadMode) "Download" else "Share",
                        navigationIcon = { MochiBackButton() },
                    )
                    ShareOptionsContent(
                        personName = sharePerson.name,
                        transactions = shareTxs,
                        currencySymbol = sharePerson.currency.ifBlank { "₹" },
                        netMinor = shareNet,
                        downloadMode = archiveDownloadMode,
                        toastState = archiveShareToast,
                        onClose = { archiveNav.pop() },
                    )
                }
            }
        }
        else -> {
        val archivedPeople = people.filter { it.archived }
        // Opaque card color (groupedContainer's core token, no glass alpha),
        // shared by the list card and the lifted row background: a translucent
        // groupedContainer double-composites in place (row over card over glass)
        // but composites once in the lifted clone, so the shades can never match.
        val cardBg = MochiTheme.colorScheme.run { if (isDark) surfaceContainerHigh else surfaceContainerLowest }
        val listColors = MochiListDefaults.colors(container = cardBg)
        MochiLazySheetScaffold(
            header = {
                MochiSheetHeader(
                    title = "Archived",
                    navigationIcon = {
                        MochiBarIconButton(
                            onClick = { archiveSheet.hide() },
                            modifier = Modifier.semantics { contentDescription = "Close" },
                            navId = "mochi.back",
                            contentKey = "close",
                        ) {
                            MochiIonicon("close")
                        }
                    },
                    actions = {
                        // OK: same accent checkmark button as the graph header.
                        MochiBarIconButton(
                            onClick = { archiveSheet.hide() },
                            modifier = Modifier.semantics { contentDescription = "OK" },
                            colors = MochiButtonDefaults.colors(MochiButtonStyle.Filled),
                            navId = "done",
                            contentKey = "checkmark",
                        ) {
                            MochiIonicon("checkmark")
                        }
                    },
                )
            },
        ) {
            withMochiItemAnimation().apply {
            if (archivedPeople.isEmpty()) {
                item(key = "empty") { MochiEmptyState("No archived people") }
            } else {
                mochiListSection(key = "archived-people", colors = listColors) {
                    rows(archivedPeople, key = { it.key }) { person ->
                        val net = TransactionStore.load(context, person.key).sumOf { tx ->
                            if (tx.type == "Receive") tx.amount else -tx.amount
                        }
                        val symbol = person.currency.ifBlank { "₹" }
                        val balanceColor = when {
                            net > 0 -> receiveColor
                            net < 0 -> sendColor
                            else -> MochiTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        }
                        // Two-letter initials, but only when the name has two words (max two).
                        val initials = person.name.trim().split(Regex("\\s+"))
                            .filter { it.isNotEmpty() }
                            .take(2)
                            .joinToString("") { it.first().uppercase() }
                        // Long-press menu, same lifted-card behaviour as Home rows:
                        // Restore / Share / Download / Delete.
                        MochiContextMenu(
                            items = persistentListOf(
                                MochiItem(
                                    label = "Restore",
                                    icon = { tint ->
                                        Image(
                                            imageVector = IonIcons.Refresh,
                                            contentDescription = null,
                                            colorFilter = ColorFilter.tint(tint),
                                            modifier = Modifier.size(22.dp),
                                        )
                                    },
                                ),
                                MochiItem(
                                    label = "Call",
                                    divider = true,
                                    icon = { tint ->
                                        Image(
                                            imageVector = IonIcons.CallOutline,
                                            contentDescription = null,
                                            colorFilter = ColorFilter.tint(tint),
                                            modifier = Modifier.size(22.dp),
                                        )
                                    },
                                ),
                                MochiItem(
                                    label = "Share",
                                    icon = { tint ->
                                        Image(
                                            imageVector = IonIcons.ShareOutline,
                                            contentDescription = null,
                                            colorFilter = ColorFilter.tint(tint),
                                            modifier = Modifier.size(22.dp),
                                        )
                                    },
                                ),
                                MochiItem(
                                    label = "Download",
                                    icon = { tint ->
                                        Image(
                                            imageVector = IonIcons.DownloadOutline,
                                            contentDescription = null,
                                            colorFilter = ColorFilter.tint(tint),
                                            modifier = Modifier.size(22.dp),
                                        )
                                    },
                                ),
                                MochiItem(
                                    label = "Delete",
                                    destructive = true,
                                    divider = true,
                                    icon = { tint ->
                                        Image(
                                            imageVector = IonIcons.TrashOutline,
                                            contentDescription = null,
                                            colorFilter = ColorFilter.tint(tint),
                                            modifier = Modifier.size(22.dp),
                                        )
                                    },
                                ),
                            ),
                            onItemClick = { index ->
                                when (index) {
                                    0 -> archiveDelayed { restoreConfirmTarget = person }
                                    1 -> archiveDelayed { callPerson(person) }
                                    2 -> archiveDelayed {
                                        archiveSharePerson = person
                                        archiveDownloadMode = false
                                        archiveNav.pushOnce(ArchivedShareRoute)
                                    }
                                    3 -> archiveDelayed {
                                        archiveSharePerson = person
                                        archiveDownloadMode = true
                                        archiveNav.pushOnce(ArchivedShareRoute)
                                    }
                                    else -> archiveDelayed { deletePersonTarget = person }
                                }
                            },
                            // Invisible 1dp accessory: forces mochi to uplift the card
                            // with the menu below it when there is no space underneath.
                            accessory = { Spacer(Modifier.size(1.dp)) },
                        ) {
                            // Own card background (inset 1dp top/bottom so the list
                            // dividers stay visible while the lifted clone lands).
                            // The 3dp vertical padding shifts the anchor-height fraction
                            // off the sub-pixel clamp that made every archive panel
                            // scrollable with rubber effect (same fix as Home).
                            Box(Modifier.padding(vertical = 3.dp)) {
                                Box(
                                    Modifier
                                        .matchParentSize()
                                        .padding(vertical = 1.dp)
                                        .background(
                                            cardBg,
                                            MochiRoundedRectangle(MochiListDefaults.SectionCorner),
                                        ),
                                )
                        MochiListRow(
                            title = person.name,
                            // No grey press overlay when long-pressing for the context menu.
                            colors = MochiListDefaults.colors(highlight = Color.Transparent),
                            onClick = {
                                archivePerson = person
                                archiveNav.pushOnce(ArchivedPersonRoute)
                            },
                            trailing = {
                                Text(
                                    text = if (net < 0) {
                                        "-$symbol${formatAmountInput(minorUnitsToAmount(-net))}"
                                    } else {
                                        "$symbol${formatAmountInput(minorUnitsToAmount(net))}"
                                    },
                                    style = MochiTheme.textStyles.subhead.copy(fontWeight = FontWeight.Bold),
                                    color = balanceColor,
                                )
                            },
                            leadingStyle = MochiListLeadingStyle.Tile,
                            leadingSize = 40.dp,
                            leading = {
                                MochiAvatar(
                                    initials = initials,
                                    size = 40.dp,
                                )
                            },
                        )
                            }
                        }
                    }
                    }
                }
            }
        }
        }
        }
        }
    }


    MochiToastHost(state = archiveShareToast)

    // Restore confirmation: hold-to-confirm primary action, like Archive/Unarchive.
    restoreConfirmTarget?.let { target ->
        MochiDialog(
            visible = true,
            onDismissRequest = { restoreConfirmTarget = null },
            title = "Restore \"${target.name}\"?",
            message = "\"${target.name}\" will be restored to Home. All entries and data remain unchanged, and you can add, edit and delete entries again.",
                colors = MochiDialogDefaults.colors(container = MochiTheme.colorScheme.surfaceContainerLowest, message = MochiTheme.colorScheme.onSurfaceVariant),
            actions = persistentListOf(
                MochiDialogAction(
                    label = "Cancel",
                    role = MochiDialogActionRole.Cancel,
                    onClick = { restoreConfirmTarget = null },
                ),
                MochiDialogAction(
                    label = "Restore",
                    role = MochiDialogActionRole.Primary,
                    holdToConfirm = true,
                    onClick = {
                        restoreConfirmTarget = null
                        restorePerson(target)
                        // Restored while viewing their page: pop back to the list.
                        if (archivePerson == target && archiveNav.canPop) archiveNav.pop()
                    },
                ),
            ),
        )
    }

    // Permanent-delete confirmation for an archived person: hold-to-confirm.
    deletePersonTarget?.let { target ->
        MochiDialog(
            visible = true,
            onDismissRequest = { deletePersonTarget = null },
            title = "Delete \"${target.name}\"?",
            message = "\"${target.name}\" and all their entries will be deleted. You can't undo this.",
                colors = MochiDialogDefaults.colors(container = MochiTheme.colorScheme.surfaceContainerLowest, message = MochiTheme.colorScheme.onSurfaceVariant),
            actions = persistentListOf(
                MochiDialogAction(
                    label = "Cancel",
                    role = MochiDialogActionRole.Cancel,
                    onClick = { deletePersonTarget = null },
                ),
                MochiDialogAction(
                    label = "Delete",
                    role = MochiDialogActionRole.Destructive,
                    holdToConfirm = true,
                    onClick = {
                        deletePersonTarget = null
                        deletePerson(target)
                        // Deleting the person whose page is open: pop back to the list.
                        if (archivePerson == target && archiveNav.canPop) archiveNav.pop()
                    },
                ),
            ),
        )
    }

    // Long-press Delete confirmation: hold-to-confirm, same as the drawer delete.
    // Deletes only from that person's entries; other people are untouched.
    deleteConfirmEntry?.let { (person, tx) ->
        MochiDialog(
            visible = true,
            onDismissRequest = { deleteConfirmEntry = null },
            title = "Delete entry?",
            message = "You can't undo this.",
                colors = MochiDialogDefaults.colors(container = MochiTheme.colorScheme.surfaceContainerLowest, message = MochiTheme.colorScheme.onSurfaceVariant),
            actions = persistentListOf(
                MochiDialogAction(
                    label = "Cancel",
                    role = MochiDialogActionRole.Cancel,
                    onClick = { deleteConfirmEntry = null },
                ),
                MochiDialogAction(
                    label = "Delete",
                    role = MochiDialogActionRole.Destructive,
                    holdToConfirm = true,
                    onClick = {
                        deleteConfirmEntry = null
                        deleteEntryWithUndo(person, tx)
                    },
                ),
            ),
        )
    }
}

// One currency's net balance: label plus rolling amount, tinted by sign
// (green positive, red negative, faded zero) with a smooth color animation.
@Composable
private fun LogsNetBalanceContent(
    symbol: String,
    displayedNet: Long,
    receiveColor: Color,
    sendColor: Color,
    modifier: Modifier = Modifier,
) {
    val balanceColor = when {
        displayedNet > 0 -> receiveColor
        displayedNet < 0 -> sendColor
        else -> MochiTheme.colorScheme.onSurface.copy(alpha = 0.6f)
    }
    val animatedBalanceColor by animateColorAsState(
        targetValue = balanceColor,
        animationSpec = MochiSprings.snappy(450),
        label = "logsBalanceColor",
    )
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = "Net Balance",
            style = MochiTheme.textStyles.subhead,
        )
        MochiCounterText(
            value = displayedNet,
            style = MochiTheme.textStyles.largeTitle,
            color = animatedBalanceColor,
            format = { minor ->
                val absText = formatAmountInput(minorUnitsToAmount(kotlin.math.abs(minor)))
                if (minor < 0) "-$symbol$absText" else "$symbol$absText"
            },
        )
    }
}
