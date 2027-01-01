// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.pages

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import com.akk.brodue.common.AutoFocusOnSheetSettle
import com.akk.brodue.common.pushOnce
import com.akk.brodue.common.AutoUnfocusOnPageChange
import com.akk.brodue.common.EntryDateTimeRule
import com.akk.brodue.common.BroDueSheet
import com.akk.brodue.common.MobileNumberField
import com.akk.brodue.common.PersonGraphDrawer
import com.akk.brodue.common.PersonInfoDrawer
import com.akk.brodue.common.showArchiveUndoToast
import com.akk.brodue.common.showEntryDeletedUndoToast
import com.akk.brodue.common.showRestoredToast
import com.akk.brodue.common.ShareDownloadDrawer
import com.akk.brodue.common.MakeEditableButton
import com.akk.brodue.common.SyncDrawer
import com.akk.brodue.common.ShareOptionsContent
import com.akk.brodue.common.ShareExport
import com.akk.brodue.icons.ionicons.IonIcons

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.background
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.rememberCoroutineScope
import androidx.core.content.ContextCompat
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import androidx.compose.ui.Alignment
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.drawText
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import androidx.compose.ui.unit.sp
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.text.DecimalFormat
import java.text.NumberFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import com.akk.brodue.common.CategoryIcon
import com.akk.brodue.common.CategoryIcons
import com.akk.brodue.common.TransactionSheetPage
import com.akk.brodue.common.rememberKeyboardScripts
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import com.akk.brodue.data.CategoryStore
import com.akk.brodue.data.Transaction
import com.akk.brodue.data.identityKey
import com.akk.brodue.data.isUnseenBy
import com.akk.brodue.data.PersonStore
import com.akk.brodue.data.SeenStore
import com.akk.brodue.data.TransactionStore
import com.akk.brodue.auth.AuthManager
import com.akk.brodue.data.Uuid7
import coil.compose.AsyncImage
import androidx.compose.ui.draw.clip
import com.akk.brodue.data.sync.SyncManager
import com.akk.brodue.data.sync.SyncStatus
import com.akk.brodue.model.Category
import com.akk.brodue.model.Person
import com.akk.brodue.model.canAddEntries
import com.akk.brodue.model.effectiveDisplayName
import com.akk.brodue.model.showsOwnerPhoto
import com.akk.brodue.model.canEditEntry
import com.akk.brodue.model.isSyncOwner
import com.akk.brodue.model.key
import ui.feice.mochi.basic.MochiEmptyState
import ui.feice.mochi.list.MochiListCard
import ui.feice.mochi.list.MochiListDefaults
import ui.feice.mochi.list.MochiListLeadingStyle
import ui.feice.mochi.list.MochiListRow
import ui.feice.mochi.list.MochiListSection
import ui.feice.mochi.list.mochiListSection
import ui.feice.mochi.list.mochiReorderable
import ui.feice.mochi.list.rows
import ui.feice.mochi.list.rememberMochiReorderState
import ui.feice.mochi.picker.MochiDate
import ui.feice.mochi.picker.MochiDateField
import ui.feice.mochi.picker.MochiTime
import ui.feice.mochi.picker.MochiTimeField
import ui.feice.mochi.shape.MochiRoundedRectangle
import ui.feice.mochi.anim.MochiSprings
import ui.feice.mochi.basic.MochiActivityIndicator
import ui.feice.mochi.basic.MochiBarButton
import ui.feice.mochi.basic.MochiAvatar
import ui.feice.mochi.basic.MochiBadgedBox
import ui.feice.mochi.basic.MochiButtonGroup
import ui.feice.mochi.basic.MochiButtonStyle
import ui.feice.mochi.basic.MochiBarGroup
import ui.feice.mochi.basic.MochiBarGroupDropdownItem
import ui.feice.mochi.basic.MochiBarGroupItem
import ui.feice.mochi.basic.MochiAlign
import ui.feice.mochi.basic.MochiBarIconButton
import ui.feice.mochi.basic.MochiDropdown
import ui.feice.mochi.basic.MochiDropdownDefaults
import ui.feice.mochi.basic.MochiDialog
import ui.feice.mochi.basic.MochiDialogDefaults
import ui.feice.mochi.basic.MochiDialogAction
import ui.feice.mochi.basic.MochiDialogActionRole
import ui.feice.mochi.basic.MochiContextMenu
import ui.feice.mochi.basic.MochiItem
import ui.feice.mochi.basic.MochiOpenMode
import ui.feice.mochi.basic.MochiPopoverButton
import ui.feice.mochi.basic.MochiButton
import ui.feice.mochi.basic.MochiButtonDefaults
import ui.feice.mochi.basic.MochiChip
import ui.feice.mochi.basic.MochiChipDefaults
import ui.feice.mochi.basic.MochiChipGroup
import ui.feice.mochi.basic.MochiHoldButton
import ui.feice.mochi.basic.MochiIconButton
import ui.feice.mochi.basic.MochiBottomToolbar
import ui.feice.mochi.basic.MochiSheet
import ui.feice.mochi.basic.MochiSegmentedControl
import ui.feice.mochi.basic.MochiSheetHeader
import ui.feice.mochi.basic.MochiSheetScaffold
import ui.feice.mochi.basic.MochiSwitch
import ui.feice.mochi.basic.MochiToastHost
import ui.feice.mochi.basic.rememberMochiToastState
import ui.feice.mochi.basic.MochiTextField
import ui.feice.mochi.basic.MochiTextFieldDefaults
import ui.feice.mochi.basic.Text
import ui.feice.mochi.basic.rememberMochiSheetState
import androidx.compose.animation.core.Animatable
import ui.feice.mochi.anim.MochiMotionTokens
import ui.feice.mochi.chart.MochiChartDefaults
import ui.feice.mochi.chart.MochiBarArrangement
import ui.feice.mochi.chart.MochiBarChart
import ui.feice.mochi.chart.MochiChartPoint
import ui.feice.mochi.chart.MochiSectorChart
import ui.feice.mochi.chart.MochiChartSeries
import androidx.compose.ui.graphics.lerp
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.ln
import kotlin.math.log10
import kotlin.math.pow
import kotlin.math.roundToInt
import ui.feice.mochi.effect.content.MochiBlurCrossfade
import ui.feice.mochi.effect.content.MochiBlurPortal
import ui.feice.mochi.effect.content.MochiBlurText
import ui.feice.mochi.effect.content.MochiCounterText
import ui.feice.mochi.effect.content.MochiBlurVisibility
import ui.feice.mochi.effect.content.MochiMorphIcon
import ui.feice.mochi.effect.elastic.mochiPressDeform
import ui.feice.mochi.effect.glass.LocalMochiBackdrop
import ui.feice.mochi.effect.glass.MochiGlassSurface
import ui.feice.mochi.icons.MochiIconStyle
import ui.feice.mochi.icons.MochiIonicon
import ui.feice.mochi.icons.rememberMochiIonicon
import ui.feice.mochi.ios.LocalIosPalette
import ui.feice.mochi.navigation.MochiBackButton
import ui.feice.mochi.navigation.MochiLazyCompactTitleScaffold
import ui.feice.mochi.navigation.MochiNavHost
import ui.feice.mochi.navigation.MochiNavigator
import ui.feice.mochi.navigation.rememberMochiNavigator
import ui.feice.mochi.theme.MochiDefaults
import ui.feice.mochi.theme.emphasized
import ui.feice.mochi.theme.LocalContentColor
import ui.feice.mochi.theme.MochiGlassDefaults
import ui.feice.mochi.theme.MochiTheme

private const val TransactionRoute = "transaction"
private const val CategoryRoute = "category"
private const val AddCategoryRoute = "add-category"
private const val EditCategoryRoute = "edit-category"

internal val defaultCategories = listOf(
    Category(name = "Online", icon = "icn-1"),
    Category(name = "Recharge", icon = "icn-2"),
    Category(name = "Cash", icon = "icn-3"),
    Category(name = "Item", icon = "icn-4"),
    Category(name = "Round off", icon = "icn-5"),
)

private val categoryWhitespace = Regex("\\s+")

internal fun orderedCategories(
    defaults: List<Category>,
    custom: List<Category>,
    order: List<String>,
): List<Category> {
    val base = defaults + custom
    val orderedNames = order.map { it.lowercase() }
    val ordered = orderedNames.mapNotNull { name -> base.firstOrNull { it.name.lowercase() == name } }
    val rest = base.filter { it.name.lowercase() !in orderedNames }
    return ordered + rest
}

internal fun timefilled(date: MochiDate, time: MochiTime): Long {
    val calendar = Calendar.getInstance()
    calendar.clear()
    calendar.set(date.year, date.month - 1, date.day, time.hour, time.minute, time.second)
    calendar.set(Calendar.MILLISECOND, 0)
    return calendar.timeInMillis
}

internal fun sanitizeCategoryName(input: String): String =
    input.replace(categoryWhitespace, " ").trimStart().take(15)

@Composable
fun PersonPage(person: Person?, modifier: Modifier = Modifier, onPersonUpdated: (Person) -> Unit = {}, peopleRefreshKey: Int = 0, undoToastState: ui.feice.mochi.basic.MochiToastState = rememberMochiToastState()) {
    val sheet = rememberMochiSheetState(detents = listOf(ui.feice.mochi.basic.MochiSheetDetent.Large))
    val entrySheet = rememberMochiSheetState(detents = listOf(ui.feice.mochi.basic.MochiSheetDetent.Large))
    // Medium only: half-height drawer that hugs its content instead of going full height.
    val infoSheet = rememberMochiSheetState(detents = listOf(ui.feice.mochi.basic.MochiSheetDetent.Large))
    val graphSheet = rememberMochiSheetState(detents = listOf(ui.feice.mochi.basic.MochiSheetDetent.Large))
    // Standalone options drawer used by the dropdown's Share/Download items.
    val shareSheet = rememberMochiSheetState(detents = listOf(ui.feice.mochi.basic.MochiSheetDetent.Medium))
    // Sync drawer (joining code + group people), opened from the dropdown's People item.
    val syncDrawerSheet = rememberMochiSheetState(detents = listOf(ui.feice.mochi.basic.MochiSheetDetent.Large))
    val sheetNav = rememberMochiNavigator(TransactionRoute)
    val entrySheetNav = rememberMochiNavigator(TransactionRoute)
    var amount by rememberSaveable { mutableStateOf("") }
    var note by rememberSaveable { mutableStateOf("") }
    var sheetType by rememberSaveable { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<Category?>(null) }
    var cleanDate by remember { mutableStateOf(MochiDate.today()) }
    var cleanTime by remember { mutableStateOf(MochiTime.now()) }
    var date by remember { mutableStateOf(cleanDate) }
    var time by remember { mutableStateOf(cleanTime) }
    // Set on save (entry-date-time rule): next open resets date/time to that exact moment.
    var resetEntryOnOpen by remember { mutableStateOf(false) }
    val keyboardScripts = rememberKeyboardScripts()
    val canReset = amount.isNotBlank() || note.isNotBlank() || date != cleanDate || time != cleanTime
    var entryAmount by remember { mutableStateOf("") }
    var entryNote by remember { mutableStateOf("") }
    var entrySheetType by remember { mutableStateOf("") }
    var entryDate by remember { mutableStateOf(cleanDate) }
    var entryTime by remember { mutableStateOf(cleanTime) }
    var entryCategory by remember { mutableStateOf<Category?>(null) }
    var entryEditing by remember { mutableStateOf(false) }
    var editingTransaction by remember { mutableStateOf<Transaction?>(null) }
    // Long-press Delete target for the confirm dialog.
    var deleteConfirmTx by remember { mutableStateOf<Transaction?>(null) }
    // Sync confirmation dialog (from the info dropdown's Sync item).
    var showSyncDialog by remember { mutableStateOf(false) }
    var syncInProgress by remember { mutableStateOf(false) }
    // Sync-off confirmation dialog (same dropdown item, shown when already synced).
    var showSyncOffDialog by remember { mutableStateOf(false) }
    var syncOffInProgress by remember { mutableStateOf(false) }
    // True while a synced entry save is uploading: Save shows its loading state.
    var entrySaving by remember { mutableStateOf(false) }
    var sortExpanded by rememberSaveable { mutableStateOf(false) }
    var infoExpanded by rememberSaveable { mutableStateOf(false) }
    var shareDownloadMode by rememberSaveable { mutableStateOf(false) }
    val shareToast = rememberMochiToastState()
    val syncScope = rememberCoroutineScope()
    val notificationPermissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { }
    var sortByRealTime by rememberSaveable { mutableStateOf(false) }
    val entryCanReset = entryAmount.isNotBlank() || entryNote.isNotBlank() || entryDate != cleanDate || entryTime != cleanTime
    LaunchedEffect(sheet.isVisible) {
        if (sheet.isVisible && resetEntryOnOpen) {
            // Entry-date-time rule: after a save, reopen at today + the exact open time.
            val freshDate = EntryDateTimeRule.freshDate()
            val freshTime = EntryDateTimeRule.freshTime()
            date = freshDate
            time = freshTime
            cleanDate = freshDate
            cleanTime = freshTime
            resetEntryOnOpen = false
        }
    }
    val context = LocalContext.current
    val nav = MochiNavigator.current
    var customCategories by remember { mutableStateOf(CategoryStore.load(context)) }
    var categoryOrder by remember { mutableStateOf(CategoryStore.loadOrder(context)) }
    var hiddenCategories by remember { mutableStateOf(CategoryStore.loadHidden(context)) }
    var editingCategoryName by remember { mutableStateOf("") }
    val allCategories = orderedCategories(defaultCategories, customCategories, categoryOrder)
    val visibleCategories = allCategories.filterNot { it.name in hiddenCategories }
    val personKey = person?.key ?: ""
    val currentUid = AuthManager.currentAccount()?.uid
    // Seen marker at open: entries by others saved after this show the new
    // dot badge for this visit; the stored marker advances after the pull.
    val seenAtOpen = remember(personKey) { SeenStore.load(context, personKey) }
    val seenIdsAtOpen = remember(personKey) { SeenStore.loadIds(context, personKey) }
    var transactions by remember(personKey, context) { mutableStateOf(TransactionStore.load(context, personKey)) }
    val netBalance = transactions.sumOf { tx ->
        if (tx.type == "Receive") tx.amount else -tx.amount
    }
    // Whole-page blur portal below is keyed by this counter, bumped only
    // when the displayed person's sync state actually flips (enable,
    // disable, freeze). Switching to another person never bumps it, so
    // page/person changes swap instantly with no blur.
    var syncAnimKey by remember { mutableIntStateOf(0) }
    var prevSyncState by remember { mutableStateOf<Pair<String, Pair<Boolean, Boolean>>?>(null) }
    LaunchedEffect(person?.key, person?.syncEnabled, person?.frozen) {
        val currentKey = person?.key ?: ""
        val flags = (person?.syncEnabled == true) to (person?.frozen == true)
        val prev = prevSyncState
        if (prev != null && prev.first == currentKey && prev.second != flags) {
            syncAnimKey++
        }
        prevSyncState = currentKey to flags
    }
    // Synced persons: pull only newer entries on open (0 rows when unchanged).
    LaunchedEffect(person?.id) {
        val current = person ?: return@LaunchedEffect
        if (!current.syncEnabled) return@LaunchedEffect
        when (val result = SyncManager.pullAndApplyResult(context, current)) {
            is SyncManager.PullResult.Applied -> {
                val outcome = result.outcome
                if (outcome.changedEntries.isNotEmpty() || outcome.deletedIds.isNotEmpty() || outcome.version != current.syncVersion) {
                    transactions = TransactionStore.load(context, personKey)
                    SeenStore.saveLastBalance(
                        context,
                        personKey,
                        transactions.sumOf { tx -> if (tx.type == "Receive") tx.amount else -tx.amount },
                    )
                    PersonStore.load(context).firstOrNull { it.id == current.id }?.let { onPersonUpdated(it) }
                }
            }
            SyncManager.PullResult.Gone -> {
                // Kicked/removed/group disabled: copy was frozen by the pull.
                PersonStore.load(context).firstOrNull { it.id == current.id }?.let { onPersonUpdated(it) }
            }
            SyncManager.PullResult.Failed -> Unit
        }
    }

    // A background pull may have updated the store while this page stays
    // open: reload the local list (no network request).
    LaunchedEffect(peopleRefreshKey) {
        if (peopleRefreshKey > 0 && person?.syncEnabled == true) {
            transactions = TransactionStore.load(context, personKey)
        }
    }

    // Rolling digits play only once the page has fully landed (no drawer open).
    // While a drawer is open the displayed values stay at the last landed ones;
    // when both drawers have closed they switch over and the counters roll.
    // Start unlanded at the last displayed balance, so a balance changed by
    // someone else rolls old -> new at the landing flip below instead of
    // appearing directly, even when the pull already landed in the store.
    // With no stored balance yet, seed it from the unseen entries' delta.
    var showLanded by remember { mutableStateOf(false) }
    var landedNet by remember(personKey) {
        mutableStateOf(
            SeenStore.loadLastBalance(context, personKey)
                ?: (netBalance - transactions.filter { it.isUnseenBy(currentUid, seenAtOpen, seenIdsAtOpen) }
                    .sumOf { tx -> if (tx.type == "Receive") tx.amount else -tx.amount }),
        )
    }
    var landedAmounts by remember(personKey) { mutableStateOf(transactions.associate { it.identityKey() to it.amount }) }
    var landedTypes by remember(personKey) { mutableStateOf(transactions.associate { it.identityKey() to it.type }) }
    var landedDates by remember(personKey) { mutableStateOf(transactions.associate { it.identityKey() to it.timefilled }) }
    var pendingRoll by remember(personKey) { mutableStateOf<Map<String, Long>>(emptyMap()) }
    var pendingTypes by remember(personKey) { mutableStateOf<Map<String, String>>(emptyMap()) }
    var pendingDates by remember(personKey) { mutableStateOf<Map<String, Long>>(emptyMap()) }
    var pendingOldTimereal by remember(personKey) { mutableStateOf<Map<String, Long>>(emptyMap()) }
    LaunchedEffect(sheet.isVisible, entrySheet.isVisible, shareSheet.isVisible, infoSheet.isVisible, graphSheet.isVisible) {
        if (sheet.isVisible || entrySheet.isVisible || shareSheet.isVisible || infoSheet.isVisible || graphSheet.isVisible) {
            showLanded = false
        } else {
            delay(300)
            val freshNet = transactions.sumOf { tx -> if (tx.type == "Receive") tx.amount else -tx.amount }
            landedNet = freshNet
            SeenStore.saveLastBalance(context, personKey, freshNet)
            landedAmounts = transactions.associate { it.identityKey() to it.amount }
            landedTypes = transactions.associate { it.identityKey() to it.type }
            landedDates = transactions.associate { it.identityKey() to it.timefilled }
            showLanded = true
            // The landed snapshots above are now the source of truth, so reopening
            // a drawer keeps the entry's new position. (pendingRoll is kept: the
            // amount roll direction still reads it at this flip.)
            pendingTypes = emptyMap()
            pendingDates = emptyMap()
            pendingOldTimereal = emptyMap()
        }
    }
    val displayedNet = if (showLanded) netBalance else landedNet
    // While not landed, ordering/grouping follow the displayed (pre-edit) values, so an
    // edited entry only changes position at the landing flip, with its animations.
    fun effectiveTimefilled(tx: Transaction): Long =
        if (showLanded) tx.timefilled else landedDates[tx.identityKey()] ?: pendingDates[tx.identityKey()] ?: tx.timefilled
    fun effectiveTimereal(tx: Transaction): Long =
        if (showLanded) tx.timereal else pendingOldTimereal[tx.identityKey()] ?: tx.timereal
    fun effectiveType(tx: Transaction): String =
        if (showLanded) tx.type else landedTypes[tx.identityKey()] ?: pendingTypes[tx.identityKey()] ?: tx.type
    fun effectiveAmount(tx: Transaction): Long =
        if (showLanded) tx.amount else landedAmounts[tx.identityKey()] ?: pendingRoll[tx.identityKey()] ?: tx.amount
    // Primary sort follows the selected mode; ties on timefilled fall back to timereal.
    val sortedTransactions = transactions.sortedWith(
        compareByDescending<Transaction> { if (sortByRealTime) effectiveTimereal(it) else effectiveTimefilled(it) }
            .thenByDescending { effectiveTimereal(it) },
    )
    // Filled Time mode only: split the entries into separate tables wherever the running
    // balance (in filled chronological order) returns to zero. Each group is its own card;
    // groups and their entries are shown newest first, like the flat list.
    val entryGroups: List<List<Transaction>> = if (sortByRealTime) {
        listOf(sortedTransactions)
    } else {
        val chronological = transactions.sortedWith(
            compareBy<Transaction> { effectiveTimefilled(it) }.thenBy { effectiveTimereal(it) },
        )
        val groups = mutableListOf<List<Transaction>>()
        var running = 0L
        var current = mutableListOf<Transaction>()
        for (tx in chronological) {
            current += tx
            running += if (effectiveType(tx) == "Receive") effectiveAmount(tx) else -effectiveAmount(tx)
            if (running == 0L) {
                groups += current
                current = mutableListOf()
            }
        }
        if (current.isNotEmpty()) groups += current
        groups.asReversed().map { it.asReversed() }
    }
    val currencySymbol = person?.currency ?: "₹"
    val palette = LocalIosPalette.current
    val receiveColor = palette.green
    val sendColor = palette.red
    val netBalanceColor = when {
        displayedNet > 0 -> receiveColor
        displayedNet < 0 -> sendColor
        else -> MochiTheme.colorScheme.onSurface.copy(alpha = 0.6f)
    }
    // Blend the net balance color smoothly while the digits roll to the new value.
    val animatedNetBalanceColor by animateColorAsState(
        targetValue = netBalanceColor,
        animationSpec = MochiSprings.snappy(450),
        label = "netBalanceColor",
    )

    // Cloud-first save for synced persons: the Save button stays in its
    // loading state until the entry is actually saved in the database, and
    // only then is it applied locally. No internet = entry is not added
    // (the sheet stays open so the user can retry). Local persons save
    // instantly as before.
    fun saveSyncedEntry(entry: Transaction, applyLocal: () -> Unit, onDone: () -> Unit) {
        val currentPerson = person
        if (currentPerson?.syncEnabled != true) {
            applyLocal()
            onDone()
            return
        }
        entrySaving = true
        syncScope.launch {
            val result = SyncManager.pushEntry(context, currentPerson, entry)
            entrySaving = false
            if (result.status == SyncStatus.SYNCED) {
                if (result.version > 0) {
                    val stored = PersonStore.load(context).firstOrNull { it.id == currentPerson.id }
                    if (stored != null && stored.syncVersion != result.version) {
                        val updatedPerson = stored.copy(syncVersion = result.version)
                        PersonStore.save(context, PersonStore.load(context).map { if (it.id == updatedPerson.id) updatedPerson else it })
                        onPersonUpdated(updatedPerson)
                    }
                }
                applyLocal()
                onDone()
            } else {
                val title = when (result.status) {
                    SyncStatus.NOT_SIGNED_IN -> "Couldn't save - sign in to sync"
                    SyncStatus.QUOTA_FULL -> "Couldn't save - sync limit reached"
                    SyncStatus.FORBIDDEN -> "Couldn't save - you are no longer in this group"
                    else -> "Couldn't save - check your internet and try again"
                }
                undoToastState.show(
                    title = title,
                    icon = { tint ->
                        Image(
                            imageVector = IonIcons.Refresh,
                            contentDescription = null,
                            colorFilter = ColorFilter.tint(tint),
                            modifier = Modifier.size(24.dp),
                        )
                    },
                    durationMillis = 5000,
                )
            }
        }
    }

    fun saveSendReceive(onDone: () -> Unit) {
        if (person?.frozen == true) return
        val updated = Transaction(
            type = sheetType.ifBlank { "Send" },
            amount = amountToLong(amount),
            note = note.trim(),
            timefilled = timefilled(date, time),
            timereal = System.currentTimeMillis(),
            category = selectedCategory?.name.orEmpty(),
            categoryIcon = selectedCategory?.icon.orEmpty(),
            id = Uuid7.newId(),
            createdBy = AuthManager.currentAccount()?.uid.orEmpty(),
            createdByName = AuthManager.currentAccount()?.name.orEmpty(),
            createdByPhotoUrl = AuthManager.currentAccount()?.photoUrl.orEmpty(),
            updatedBy = AuthManager.currentAccount()?.uid.orEmpty(),
            updatedByName = AuthManager.currentAccount()?.name.orEmpty(),
            updatedByPhotoUrl = AuthManager.currentAccount()?.photoUrl.orEmpty(),
        )
        saveSyncedEntry(updated, applyLocal = {
            transactions = transactions + updated
            TransactionStore.save(context, personKey, transactions)
            // Roll this new entry's amount up from zero once the page has fully landed.
            pendingRoll = pendingRoll + (updated.identityKey() to 0L)
            amount = ""
            note = ""
            sheetType = ""
            selectedCategory = null
            // Entry-date-time rule: next open starts fresh (today + exact open time).
            resetEntryOnOpen = true
        }, onDone = onDone)
    }

    // Opens the entry drawer for a transaction; long-press Edit goes straight to edit mode.
    fun openEntry(tx: Transaction, editing: Boolean) {
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = tx.timefilled
        editingTransaction = tx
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
        // Use the saved category (name + icon); extra chip is shown if not in visible list.
        entryCategory = if (tx.category.isBlank()) {
            null
        } else {
            Category(name = tx.category, icon = tx.categoryIcon)
        }
        entryEditing = editing
        entrySheet.show()
    }

    // Deletes an entry and offers Undo via toast ("<amount> - Deleted").
    fun deleteTransactionWithUndo(tx: Transaction) {
        transactions = transactions.filterNot { it.identityKey() == tx.identityKey() }
        TransactionStore.save(context, personKey, transactions)
        person?.let { current ->
            if (current.syncEnabled) {
                syncScope.launch { SyncManager.pushEntry(context, current, tx, deleted = true) }
            }
        }
        // Root-level host (MainActivity): survives this page popping back to Home,
        // so Undo stays available after leaving the person.
        showEntryDeletedUndoToast(
            undoToastState,
            currencySymbol + formatAmountInput(minorUnitsToAmount(tx.amount)),
        ) {
            transactions = transactions + tx
            TransactionStore.save(context, personKey, transactions)
            // Signal the change so Home balances refresh even if this page is gone.
            person?.let { current ->
                onPersonUpdated(current)
                if (current.syncEnabled) {
                    syncScope.launch { SyncManager.pushEntry(context, current, tx) }
                }
            }
        }
    }

    fun saveEntry(onDone: () -> Unit) {
        if (person?.frozen == true) return
        val updated = Transaction(
            type = entrySheetType.ifBlank { "Send" },
            amount = amountToLong(entryAmount),
            note = entryNote.trim(),
            timefilled = timefilled(entryDate, entryTime),
            // Always refresh the real saved time on edit.
            timereal = System.currentTimeMillis(),
            category = entryCategory?.name.orEmpty(),
            categoryIcon = entryCategory?.icon.orEmpty(),
            // Stable identity: edits keep the entry's id, new entries mint one.
            id = editingTransaction?.id?.takeIf { it.isNotBlank() } ?: Uuid7.newId(),
            createdBy = editingTransaction?.createdBy?.takeIf { it.isNotBlank() }
                ?: AuthManager.currentAccount()?.uid.orEmpty(),
            createdByName = editingTransaction?.createdByName?.takeIf { it.isNotBlank() }
                ?: AuthManager.currentAccount()?.name.orEmpty(),
            createdByPhotoUrl = editingTransaction?.createdByPhotoUrl?.takeIf { it.isNotBlank() }
                ?: AuthManager.currentAccount()?.photoUrl.orEmpty(),
            updatedBy = AuthManager.currentAccount()?.uid.orEmpty(),
            updatedByName = AuthManager.currentAccount()?.name.orEmpty(),
            updatedByPhotoUrl = AuthManager.currentAccount()?.photoUrl.orEmpty(),
        )
        val previousAmount = editingTransaction?.amount ?: 0L
        saveSyncedEntry(updated, applyLocal = {
            transactions = if (editingTransaction != null) {
                transactions.map { if (it.identityKey() == editingTransaction?.identityKey()) updated else it }
            } else {
                transactions + updated
            }
            TransactionStore.save(context, personKey, transactions)
            // Roll this entry's amount from its previous value once the page has fully landed.
            pendingRoll = pendingRoll + (updated.identityKey() to previousAmount)
            // Same landing for type/date: their blur transforms trigger with the amount roll.
            pendingTypes = pendingTypes + (updated.identityKey() to (editingTransaction?.type ?: updated.type))
            pendingDates = pendingDates + (updated.identityKey() to (editingTransaction?.timefilled ?: updated.timefilled))
            pendingOldTimereal = pendingOldTimereal + (updated.identityKey() to (editingTransaction?.timereal ?: updated.timereal))
            // Stay in the drawer after saving: show the just-saved entry read-only again.
            editingTransaction = updated
            entrySheetType = updated.type
            entryAmount = minorUnitsToAmount(updated.amount)
            entryNote = updated.note
            entryCategory = if (updated.category.isBlank()) null else Category(updated.category, updated.categoryIcon)
            entryEditing = false
        }, onDone = onDone)
    }

    // Send/Receive glass: accent-tinted control glass with a solid accent fallback.
    val baseGlass = MochiTheme.materials.controlGlass ?: MochiGlassDefaults.Regular
    val receiveGlass = baseGlass.copy(
        tint = receiveColor.copy(alpha = 0.12f),
        adaptive = false,
        fallback = receiveColor.copy(alpha = 0.12f),
    )
    val sendGlass = baseGlass.copy(
        tint = sendColor.copy(alpha = 0.12f),
        adaptive = false,
        fallback = sendColor.copy(alpha = 0.12f),
    )
    val receiveInteraction = remember { MutableInteractionSource() }
    val sendInteraction = remember { MutableInteractionSource() }
    // Entire page blur-transitions only when sync is enabled or disabled
    // for the displayed person (syncAnimKey above); switching persons
    // swaps instantly. The person is snapshotted per slot (remember by
    // portal key + person key) so the exiting side keeps rendering the
    // old sync state until it has blurred away.
    MochiBlurPortal(
        targetState = syncAnimKey,
        modifier = Modifier.fillMaxSize(),
        // Prominent blur: peak radius well past the 14.dp default, on a
        // slower settle so the blur is clearly felt.
        maxBlur = 30.dp,
        spec = MochiSprings.smooth(620, visibilityThreshold = 0.001f),
    ) { portalKey ->
        val person = remember(portalKey, person?.key) { person }
        // The scaffold's own top-bar backdrop, captured in its actions below so
        // the footer glass buttons reuse the same recording (no second capture).
        var scaffoldBackdrop by remember { mutableStateOf<ui.feice.mochi.effect.glass.MochiBackdrop?>(null) }
        val personListState = rememberSaveable(person?.key, saver = LazyListState.Saver) { LazyListState() }
        // Entries count as seen only once they actually scroll into view:
        // persist newly visible row identity keys as they appear. Dots this
        // visit still use the open-time snapshot, so they stay until the
        // page is reopened; entries below the viewport remain unseen.
        LaunchedEffect(personListState) {
            val seenThisVisit = mutableSetOf<String>()
            snapshotFlow {
                personListState.layoutInfo.visibleItemsInfo.mapNotNull { (it.key as? String)?.substringAfterLast(':') }
            }.distinctUntilChanged().collect { visibleKeys ->
                val currentIds = transactions.map { it.identityKey() }.toSet()
                val fresh = visibleKeys.filter { it in currentIds && seenThisVisit.add(it) }
                if (fresh.isNotEmpty()) {
                    SeenStore.addSeenIds(context, person?.key ?: "", fresh.toSet())
                }
            }
        }
    Box(modifier = Modifier.fillMaxSize().background(MochiDefaults.groupedBackground())) {
        Box(
            modifier = Modifier.fillMaxSize(),
        ) {
        MochiLazyCompactTitleScaffold(
            title = person?.effectiveDisplayName ?: "Person",
            contentSpacing = 15.dp,
            modifier = modifier,
            listState = personListState,
            // Swipe-to-refresh only for a synced person while signed in;
            // otherwise no pull gesture / loading indicator at all.
            onRefresh = if (person?.syncEnabled == true && AuthManager.currentAccount() != null) {
                {
                    val current = person
                    if (current?.syncEnabled == true) {
                        when (val result = SyncManager.manualRefreshPerson(context, current)) {
                            SyncManager.ManualRefreshResult.Done -> {
                                transactions = TransactionStore.load(context, personKey)
                                PersonStore.load(context).firstOrNull { it.id == current.id }?.let { onPersonUpdated(it) }
                            }
                            is SyncManager.ManualRefreshResult.RateLimited -> Unit
                            SyncManager.ManualRefreshResult.Failed -> Unit
                        }
                    }
                }
            } else {
                null
            },
            navigationIcon = {
                MochiBackButton()
            },
            actions = {
                val currentBackdrop = LocalMochiBackdrop.current
                SideEffect { scaffoldBackdrop = currentBackdrop }
                // Two header buttons merged into one MochiBarGroup: sort + info.
                MochiBarGroup(navId = "app.trailing") {
                    // One morphing button: sort icon (non-synced, tap opens the
                    // sort menu) blur-morphs into the Members icon (synced, tap
                    // opens the sync drawer; sort lives in the dropdown below).
                    MochiBarGroupDropdownItem(
                        expanded = sortExpanded,
                        onExpandedChange = { if (person?.syncEnabled != true) sortExpanded = it },
                        items = persistentListOf(
                            MochiItem(
                                label = "Filled Time",
                                icon = { tint ->
                                    Image(
                                        imageVector = IonIcons.CalendarOutline,
                                        contentDescription = null,
                                        colorFilter = ColorFilter.tint(tint),
                                        modifier = Modifier.size(22.dp),
                                    )
                                },
                            ),
                            MochiItem(
                                label = "Real Time",
                                icon = { tint ->
                                    Image(
                                        imageVector = IonIcons.TimeOutline,
                                        contentDescription = null,
                                        colorFilter = ColorFilter.tint(tint),
                                        modifier = Modifier.size(22.dp),
                                    )
                                },
                            ),
                        ),
                        onItemClick = { index -> sortByRealTime = index == 1 },
                        onClick = {
                            if (person?.syncEnabled == true) {
                                syncDrawerSheet.show()
                            } else {
                                sortExpanded = true
                            }
                        },
                        selectedIndex = if (sortByRealTime) 1 else 0,
                        navId = "app.trailing.sort",
                        contentKey = when {
                            person?.syncEnabled == true -> "people-outline"
                            sortByRealTime -> "time-outline"
                            else -> "calendar-outline"
                        },
                    ) {
                        MochiBlurCrossfade(person?.syncEnabled == true) { synced ->
                            Image(
                                imageVector = when {
                                    synced -> IonIcons.PeopleOutline
                                    sortByRealTime -> IonIcons.TimeOutline
                                    else -> IonIcons.CalendarOutline
                                },
                                contentDescription = null,
                                colorFilter = ColorFilter.tint(LocalContentColor.current),
                                modifier = Modifier.size(19.8.dp),
                            )
                        }
                    }
                    // Info button opens a dropdown; its items use the direct Ionicons vectors only.
                    MochiBarGroupDropdownItem(
                        expanded = infoExpanded,
                        onExpandedChange = { infoExpanded = it },
                        items = persistentListOf(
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
                                label = "Graph",
                                icon = { tint ->
                                    Image(
                                        imageVector = IonIcons.PieChartOutline,
                                        contentDescription = null,
                                        colorFilter = ColorFilter.tint(tint),
                                        modifier = Modifier.size(24.dp),
                                    )
                                },
                            ),
                            MochiItem(
                                label = "Info",
                                icon = { tint ->
                                    Image(
                                        imageVector = IonIcons.InformationCircleOutline,
                                        contentDescription = null,
                                        colorFilter = ColorFilter.tint(tint),
                                        modifier = Modifier.size(24.dp),
                                    )
                                },
                            ),
                            MochiItem(
                                label = when {
                                    person?.syncEnabled == true -> "Sync Off"
                                    syncInProgress -> "Syncing…"
                                    else -> "Sync"
                                },
                                icon = { tint ->
                                    if (syncInProgress && person?.syncEnabled != true) {
                                        MochiActivityIndicator(size = 20.dp, color = tint)
                                    } else {
                                        Image(
                                            imageVector = when {
                                                person?.frozen == true -> IonIcons.CloudOfflineOutline
                                                person?.syncEnabled == true -> IonIcons.CloudOutline
                                                else -> IonIcons.CloudUploadOutline
                                            },
                                            contentDescription = null,
                                            colorFilter = ColorFilter.tint(
                                                if (person?.frozen == true) {
                                                    MochiTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                                } else {
                                                    tint
                                                },
                                            ),
                                            modifier = Modifier.size(24.dp),
                                        )
                                    }
                                },
                            ),
                        ).let { base ->
                            if (person?.syncEnabled == true) {
                                // Synced: a Sort by submenu at the very top, then
                                // Share/Download/Graph/Info (no Sync Off here).
                                (persistentListOf(
                                    MochiItem(
                                        label = "Sort by",
                                        icon = { tint ->
                                            Image(
                                                imageVector = if (sortByRealTime) IonIcons.TimeOutline else IonIcons.CalendarOutline,
                                                contentDescription = null,
                                                colorFilter = ColorFilter.tint(tint),
                                                modifier = Modifier.size(24.dp),
                                            )
                                        },
                                        submenu = persistentListOf(
                                            MochiItem(
                                                label = "Filled Time",
                                                checked = !sortByRealTime,
                                                icon = { tint ->
                                                    Image(
                                                        imageVector = IonIcons.CalendarOutline,
                                                        contentDescription = null,
                                                        colorFilter = ColorFilter.tint(tint),
                                                        modifier = Modifier.size(24.dp),
                                                    )
                                                },
                                                onClick = { sortByRealTime = false },
                                            ),
                                            MochiItem(
                                                label = "Real Time",
                                                checked = sortByRealTime,
                                                icon = { tint ->
                                                    Image(
                                                        imageVector = IonIcons.TimeOutline,
                                                        contentDescription = null,
                                                        colorFilter = ColorFilter.tint(tint),
                                                        modifier = Modifier.size(24.dp),
                                                    )
                                                },
                                                onClick = { sortByRealTime = true },
                                            ),
                                        ),
                                    ),
                                    MochiItem(
                                        label = "Share",
                                        divider = true,
                                        icon = { tint ->
                                            Image(
                                                imageVector = IonIcons.ShareOutline,
                                                contentDescription = null,
                                                colorFilter = ColorFilter.tint(tint),
                                                modifier = Modifier.size(24.dp),
                                            )
                                        },
                                    ),
                                ) + base.subList(1, 3) + MochiItem(
                                    label = "Info",
                                    divider = true,
                                    icon = { tint ->
                                        Image(
                                            imageVector = IonIcons.InformationCircleOutline,
                                            contentDescription = null,
                                            colorFilter = ColorFilter.tint(tint),
                                            modifier = Modifier.size(24.dp),
                                        )
                                    },
                                )).toImmutableList()
                            } else if (person?.frozen == true) {
                                // Frozen temp copy: no Sync item at all — it can
                                // never be re-synced. Share/Download/Graph/Info only.
                                (base.subList(0, 3) + MochiItem(
                                    label = "Info",
                                    divider = true,
                                    icon = { tint ->
                                        Image(
                                            imageVector = IonIcons.InformationCircleOutline,
                                            contentDescription = null,
                                            colorFilter = ColorFilter.tint(tint),
                                            modifier = Modifier.size(24.dp),
                                        )
                                    },
                                )).toImmutableList()
                            } else {
                                // Non-synced: Sync at the very top, divider after
                                // it (on Share), and a divider above Info.
                                (persistentListOf(
                                    base[4],
                                    MochiItem(
                                        label = "Share",
                                        divider = true,
                                        icon = { tint ->
                                            Image(
                                                imageVector = IonIcons.ShareOutline,
                                                contentDescription = null,
                                                colorFilter = ColorFilter.tint(tint),
                                                modifier = Modifier.size(24.dp),
                                            )
                                        },
                                    ),
                                ) + base.subList(1, 3) + MochiItem(
                                    label = "Info",
                                    divider = true,
                                    icon = { tint ->
                                        Image(
                                            imageVector = IonIcons.InformationCircleOutline,
                                            contentDescription = null,
                                            colorFilter = ColorFilter.tint(tint),
                                            modifier = Modifier.size(24.dp),
                                        )
                                    },
                                )).toImmutableList()
                            }
                        },
                        selectedIndex = -1,
                        onItemClick = { index ->
                            if (person?.frozen == true) {
                                // Frozen menu has no Sync item: Share/Download/Graph/Info.
                                when (index) {
                                    0 -> {
                                        shareDownloadMode = false
                                        shareSheet.show()
                                    }
                                    1 -> {
                                        shareDownloadMode = true
                                        shareSheet.show()
                                    }
                                    2 -> graphSheet.show()
                                    3 -> infoSheet.show()
                                }
                            } else if (person?.syncEnabled == true) {
                                // Index 0 is the Sort by submenu (its picks fire
                                // their own onClick), so actions start at 1.
                                when (index) {
                                    1 -> {
                                        shareDownloadMode = false
                                        shareSheet.show()
                                    }
                                    2 -> {
                                        shareDownloadMode = true
                                        shareSheet.show()
                                    }
                                    3 -> graphSheet.show()
                                    4 -> infoSheet.show()
                                }
                            } else {
                                when (index) {
                                    0 -> showSyncDialog = true
                                    1 -> {
                                        shareDownloadMode = false
                                        shareSheet.show()
                                    }
                                    2 -> {
                                        shareDownloadMode = true
                                        shareSheet.show()
                                    }
                                    3 -> graphSheet.show()
                                    4 -> infoSheet.show()
                                }
                            }
                        },
                        modifier = Modifier.semantics { contentDescription = "Info" },
                        navId = "app.trailing.info",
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
        ) {
            item(key = "net-balance") {
            Column(
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp, bottom = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Net Balance",
                    style = MochiTheme.textStyles.subhead,
                )
                MochiCounterText(
                    value = displayedNet,
                    style = MochiTheme.textStyles.largeTitle,
                    color = animatedNetBalanceColor,
                    format = { minor ->
                        val absText = formatAmountInput(minorUnitsToAmount(kotlin.math.abs(minor)))
                        if (minor < 0) "-$currencySymbol$absText" else "$currencySymbol$absText"
                    },
                )
            }
            }
            if (transactions.isEmpty()) {
                item(key = "empty") { MochiEmptyState("No transactions") }
            } else {
                entryGroups.forEachIndexed { displayIndex, group ->
                    val chronologicalIndex = if (sortByRealTime) 0 else entryGroups.size - 1 - displayIndex
                    mochiListSection(key = "transactions-$chronologicalIndex") {
                    rows(group, key = { it.identityKey() }) { tx ->
                            val displayType = if (showLanded) {
                                tx.type
                            } else {
                                landedTypes[tx.identityKey()] ?: pendingTypes[tx.identityKey()] ?: tx.type
                            }
                            val displayTimefilled = if (showLanded) {
                                tx.timefilled
                            } else {
                                landedDates[tx.identityKey()] ?: pendingDates[tx.identityKey()] ?: tx.timefilled
                            }
                            val accent = if (displayType == "Send") sendColor else receiveColor
                            val fromAmount = pendingRoll[tx.identityKey()]
                            val displayAmount = if (showLanded) {
                                tx.amount
                            } else {
                                landedAmounts[tx.identityKey()] ?: fromAmount ?: tx.amount
                            }
                            val rollDirection = fromAmount?.let { tx.amount.compareTo(it) } ?: 0
                            TransactionEntryRow(
                                tx = tx,
                                accent = accent,
                                currencySymbol = currencySymbol,
                                displayAmount = displayAmount,
                                rollDirection = rollDirection,
                                displayType = displayType,
                                displayTimefilled = displayTimefilled,
                                onClick = { openEntry(tx, editing = false) },
                                onLongPressEdit = { openEntry(tx, editing = true) },
                                onLongPressDelete = { deleteConfirmTx = tx },
                                showLongPressMenu = person?.canEditEntry(tx, currentUid) == true,
                                authorName = if (person?.syncEnabled == true || person?.frozen == true) tx.updatedByName.ifBlank {
                                    if (tx.updatedBy.isNotBlank() && tx.updatedBy == currentUid) {
                                        AuthManager.currentAccount()?.name.orEmpty()
                                    } else {
                                        tx.createdByName.ifBlank {
                                            if (tx.createdBy.isNotBlank() && tx.createdBy == currentUid) {
                                                AuthManager.currentAccount()?.name.orEmpty()
                                            } else {
                                                person?.ownerName.orEmpty()
                                            }
                                        }
                                    }
                                } else "",
                                authorPhotoUrl = if (person?.syncEnabled == true || person?.frozen == true) tx.updatedByPhotoUrl.ifBlank {
                                    if (tx.updatedBy.isNotBlank() && tx.updatedBy == currentUid) {
                                        AuthManager.currentAccount()?.photoUrl.orEmpty()
                                    } else {
                                        tx.createdByPhotoUrl.ifBlank {
                                            if (tx.createdBy.isNotBlank() && tx.createdBy == currentUid) {
                                                AuthManager.currentAccount()?.photoUrl.orEmpty()
                                            } else {
                                                person?.ownerPhotoUrl.orEmpty()
                                            }
                                        }
                                    }
                                } else "",
                                showNewDot = person?.syncEnabled == true && tx.isUnseenBy(currentUid, seenAtOpen, seenIdsAtOpen),
                            )
                        }
                    }
                    }
                }
            // Space at the bottom so the last transactions aren't blocked by the Send/Receive buttons.
            item(key = "bottom-spacer") { Spacer(Modifier.height(if (person?.canAddEntries == true || person?.frozen == true) 96.dp + 33.dp else 24.dp)) }
        }
        }
        // Send/Receive footer overlay (lifted above the keyboard when it opens).
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .imePadding(),
            ) {
                // Gradient only (reduced 40%): covers the bottom 58dp, buttons unchanged.
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .height(58.dp)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, MochiDefaults.groupedBackground()),
                            ),
                        ),
                )
                MochiBottomToolbar(
                    modifier = Modifier.align(Alignment.BottomCenter),
                    edgeColor = Color.Transparent,
                ) {
                Spacer(Modifier.weight(1f))
                // Viewers (joined without create permission) cannot add entries.
                if (person?.canAddEntries == true) {
                MochiGlassSurface(
                    backdrop = scaffoldBackdrop,
                    material = receiveGlass,
                    cornerRadius = null,
                    interactionSource = receiveInteraction,
                    modifier = Modifier
                        .padding(bottom = 33.dp)
                        .size(64.dp)
                        .semantics { contentDescription = "Receive" }
                        .mochiPressDeform(scale = 1.16f)
                        .clickable(receiveInteraction, indication = null) {
                            sheetType = "Receive"
                            sheet.show()
                        },
                    contentAlignment = Alignment.Center,
                ) {
                    MochiIonicon("arrow-down", size = 28.dp, tint = receiveColor)
                }
                Spacer(Modifier.width(3.dp))
                MochiGlassSurface(
                    backdrop = scaffoldBackdrop,
                    material = sendGlass,
                    cornerRadius = null,
                    interactionSource = sendInteraction,
                    modifier = Modifier
                        .padding(bottom = 33.dp)
                        .size(64.dp)
                        .semantics { contentDescription = "Send" }
                        .mochiPressDeform(scale = 1.16f)
                        .clickable(sendInteraction, indication = null) {
                            sheetType = "Send"
                            sheet.show()
                        },
                    contentAlignment = Alignment.Center,
                ) {
                    MochiIonicon("arrow-up", size = 28.dp, tint = sendColor)
                }
                } else if (person?.frozen == true) {
                // Temp person: floating Make Editable button in place of
                // Send/Receive (the whole rule lives in TempPersonMakeEditable.kt).
                person?.let { frozenPerson ->
                    MakeEditableButton(
                        person = frozenPerson,
                        backdrop = scaffoldBackdrop,
                        onMadeEditable = { copy ->
                            // Swap the open page to the new editable copy
                            // instantly (no portal blur on person changes),
                            // then toast.
                            onPersonUpdated(copy)
                            syncScope.launch {
                                delay(700)
                                undoToastState.show(
                                    title = "${copy.name} - Editable copy created",
                                    icon = { tint ->
                                        Image(
                                            imageVector = IonIcons.CreateOutline,
                                            contentDescription = null,
                                            colorFilter = ColorFilter.tint(tint),
                                            modifier = Modifier.size(24.dp),
                                        )
                                    },
                                    durationMillis = 3500,
                                )
                            }
                        },
                    )
                }
                }
                Spacer(Modifier.weight(1f))
            }
            }
    }
    }

    // Save confirmations for the share drawer downloads (window overlay, above the drawer).
    MochiToastHost(state = shareToast)

    // Reset to the root page only once the close animation has fully finished
    // (onDismiss), so an inner page does not slide back during the exit.
    BroDueSheet(
        state = sheet,
        navigator = sheetNav,
        onDismiss = { if (sheetNav.canPop) sheetNav.popTo(0) },
    ) {
        AutoUnfocusOnPageChange(navigator = sheetNav, sheetState = sheet)
        // Amount autofocus fires from the sheet spring itself: when the opening
        // movement decays to ~zero at settle (position-driven, no timers).
        val amountSettleFocus = AutoFocusOnSheetSettle(sheet, keyboardScripts.amountFocus)
        Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(0.dp)) {
            Box(amountSettleFocus)
            MochiNavHost(sheetNav) { route ->
            when (route) {
                CategoryRoute -> {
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
                                        onClick = { sheetNav.pushOnce(AddCategoryRoute) },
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
                                            sheetNav.pushOnce(EditCategoryRoute)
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
                AddCategoryRoute -> {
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
                                        sheetNav.pop()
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
                                            sheetNav.popTo(1)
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
                EditCategoryRoute -> {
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
                                        sheetNav.pop()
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
                                                sheetNav.popTo(1)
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
                                        sheetNav.popTo(1)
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
                    sheetType = sheetType,
                    amount = amount,
                    note = note,
                    date = date,
                    time = time,
                    canReset = canReset,
                    sendColor = sendColor,
                    receiveColor = receiveColor,
                    currencySymbol = currencySymbol,
                    visibleCategories = visibleCategories,
                    selectedCategory = selectedCategory,
                    onClose = { sheet.hide() },
                    onReset = {
                        amount = ""
                        note = ""
                        date = cleanDate
                        time = cleanTime
                    },
                    saving = entrySaving,
                    onSave = { saveSendReceive { sheet.hide() } },
                    onAmountChange = { amount = it },
                    onNoteChange = { note = it },
                    onDateChange = { date = it },
                    onTimeChange = { time = it },
                    onCategorySelect = { selectedCategory = it },
                    onAddCategory = {
                        sheetNav.pushOnce(CategoryRoute)
                    },
                    amountModifier = keyboardScripts.amountModifier(),
                    noteModifier = keyboardScripts.noteModifier(),
                )
            }
        }
        }
    }

    BroDueSheet(state = entrySheet, navigator = entrySheetNav) {
        AutoUnfocusOnPageChange(navigator = entrySheetNav, sheetState = entrySheet)
        val entryKeyboardScripts = rememberKeyboardScripts()
        LaunchedEffect(entryEditing) {
            if (entryEditing) entryKeyboardScripts.requestAmountFocus()
        }
        MochiNavHost(entrySheetNav) { route ->
            when (route) {
                CategoryRoute -> {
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
                                        onClick = { entrySheetNav.pushOnce(AddCategoryRoute) },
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
                                            entrySheetNav.pushOnce(EditCategoryRoute)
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
                AddCategoryRoute -> {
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
                                        entrySheetNav.pop()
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
                                            entrySheetNav.popTo(1)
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
                EditCategoryRoute -> {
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
                                        entrySheetNav.pop()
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
                                                entrySheetNav.popTo(1)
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
                                        entrySheetNav.popTo(1)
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
                    currencySymbol = currencySymbol,
                    visibleCategories = visibleCategories,
                    selectedCategory = entryCategory,
                    onClose = { entrySheet.hide() },
                    onReset = {
                        entryAmount = ""
                        entryNote = ""
                        entryDate = cleanDate
                        entryTime = cleanTime
                    },
                    onSave = { saveEntry {} },
                    onAmountChange = { entryAmount = it },
                    onNoteChange = { entryNote = it },
                    onDateChange = { entryDate = it },
                    onTimeChange = { entryTime = it },
                    onCategorySelect = { entryCategory = it },
                    onAddCategory = {
                        entrySheetNav.pushOnce(CategoryRoute)
                    },
                    readOnly = !entryEditing,
                    showReset = false,
                    alwaysShowSelectedCategory = true,
                    savedAtMillis = editingTransaction?.timereal,
                    authorName = if (person?.syncEnabled == true || person?.frozen == true) editingTransaction?.let { tx ->
                        // Last editor first; then original author; then owner fallback.
                        tx.updatedByName.ifBlank {
                            if (tx.updatedBy.isNotBlank() && tx.updatedBy == currentUid) {
                                AuthManager.currentAccount()?.name.orEmpty()
                            } else {
                                tx.createdByName.ifBlank {
                                    if (tx.createdBy.isNotBlank() && tx.createdBy == currentUid) {
                                        AuthManager.currentAccount()?.name.orEmpty()
                                    } else {
                                        person?.ownerName.orEmpty()
                                    }
                                }
                            }
                        }
                    } ?: "" else "",
                    authorPhotoUrl = if (person?.syncEnabled == true || person?.frozen == true) editingTransaction?.let { tx ->
                        tx.updatedByPhotoUrl.ifBlank {
                            if (tx.updatedBy.isNotBlank() && tx.updatedBy == currentUid) {
                                AuthManager.currentAccount()?.photoUrl.orEmpty()
                            } else {
                                tx.createdByPhotoUrl.ifBlank {
                                    if (tx.createdBy.isNotBlank() && tx.createdBy == currentUid) {
                                        AuthManager.currentAccount()?.photoUrl.orEmpty()
                                    } else {
                                        person?.ownerPhotoUrl.orEmpty()
                                    }
                                }
                            }
                        }
                    } ?: "" else "",
                    debugNotificationTitle = person?.effectiveDisplayName,
                    debugNotificationPhotoUrl = if (person?.showsOwnerPhoto == true) person.ownerPhotoUrl else "",
                    showTypeSegment = true,
                    onTypeChange = { entrySheetType = it },
                    saving = entrySaving,
                    onEdit = if (editingTransaction != null && person?.canEditEntry(editingTransaction!!, currentUid) == true) {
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
                    onDelete = {
                        // Delete this entry without saving; persist and leave the drawer.
                        val target = editingTransaction
                        if (target != null) {
                            deleteTransactionWithUndo(target)
                        }
                        editingTransaction = null
                        entryEditing = false
                        entrySheet.hide()
                    },
                    amountModifier = entryKeyboardScripts.amountModifier(),
                    noteModifier = entryKeyboardScripts.noteModifier(),
                )
            }
        }
    }

    // Standalone share/download options drawer (from the info dropdown's Share/Download).
    person?.let { currentPerson ->
        ShareDownloadDrawer(
            sheetState = shareSheet,
            downloadMode = shareDownloadMode,
            person = currentPerson,
            transactions = transactions,
            currencySymbol = currencySymbol,
            netMinor = netBalance,
            toastState = shareToast,
        )
    }

    person?.let { currentPerson ->
        PersonInfoDrawer(
            sheetState = infoSheet,
            person = currentPerson,
            transactions = transactions,
            currencySymbol = currencySymbol,
            netMinor = netBalance,
            onPersonUpdated = onPersonUpdated,
            onArchived = {
                infoSheet.hide()
                nav?.pop()
            },
            onArchiveUndoToast = { updated -> showArchiveUndoToast(undoToastState, context, updated, onPersonUpdated) },
            onUnarchivedToast = { updated -> showRestoredToast(undoToastState, updated) },
        )
    }
    PersonGraphDrawer(
        sheetState = graphSheet,
        transactions = transactions,
        currencySymbol = currencySymbol,
    )
    person?.let { currentPerson ->
        SyncDrawer(
            sheetState = syncDrawerSheet,
            person = currentPerson,
            onPersonUpdated = onPersonUpdated,
        )
    }

    // Long-press Delete confirmation: hold-to-confirm, same as the drawer delete.
    deleteConfirmTx?.let { target ->
        MochiDialog(
            visible = true,
            onDismissRequest = { deleteConfirmTx = null },
            title = "Delete entry?",
            message = "You can't undo this.",
                colors = MochiDialogDefaults.colors(container = MochiTheme.colorScheme.surfaceContainerLowest, message = MochiTheme.colorScheme.onSurfaceVariant),
            actions = persistentListOf(
                MochiDialogAction(
                    label = "Cancel",
                    role = MochiDialogActionRole.Cancel,
                    onClick = { deleteConfirmTx = null },
                ),
                MochiDialogAction(
                    label = "Delete",
                    role = MochiDialogActionRole.Destructive,
                    holdToConfirm = true,
                    onClick = {
                        deleteConfirmTx = null
                        deleteTransactionWithUndo(target)
                    },
                ),
            ),
        )
    }

    // Sync confirmation (info dropdown -> Sync): Yes opts in only this person.
    // Frozen temp copies never show it (and SyncManager refuses them too).
    if (showSyncDialog && person?.frozen != true) {
        person?.let { currentPerson ->
            MochiDialog(
                visible = true,
                onDismissRequest = { if (!syncInProgress) showSyncDialog = false },
                title = "Sync this person?",
                message = if (currentPerson.syncEnabled) {
                    "${currentPerson.name} is already enabled for sync."
                } else {
                    "Syncing uploads ${currentPerson.name} and its entries to your account, so they stay backed up and available on your devices. Your other persons stay only on this device."
                },
                colors = MochiDialogDefaults.colors(container = MochiTheme.colorScheme.surfaceContainerLowest, message = MochiTheme.colorScheme.onSurfaceVariant),
                actions = persistentListOf(
                    MochiDialogAction(
                        label = "Cancel",
                        role = MochiDialogActionRole.Cancel,
                        onClick = { if (!syncInProgress) showSyncDialog = false },
                    ),
                    MochiDialogAction(
                        label = if (syncInProgress) "Syncing…" else "Sync",
                        role = MochiDialogActionRole.Primary,
                        onClick = {
                            if (syncInProgress) return@MochiDialogAction
                            syncInProgress = true
                            val toSync = currentPerson.copy(syncEnabled = true)
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
                            ) {
                                notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                            }
                            syncScope.launch {
                                val result = SyncManager.syncPerson(context, toSync, transactions)
                                syncInProgress = false
                                showSyncDialog = false
                                if (result.status == SyncStatus.SYNCED) {
                                    // Only now mark synced locally (cloud-first):
                                    // enabling sync is the snapshot owner.
                                    val stored = PersonStore.load(context).firstOrNull { it.id == toSync.id }
                                    if (stored != null) {
                                        val updatedPerson = stored.copy(
                                            syncEnabled = true,
                                            frozen = false,
                                            syncVersion = result.version.coerceAtLeast(stored.syncVersion),
                                            myRole = "owner",
                                            myCanCreate = true,
                                            myEditScope = 2,
                                            myCanManageMembers = true,
                                            sharedAsMe = true,
                                            ownerName = AuthManager.currentAccount()?.name.orEmpty(),
                                            ownerPhotoUrl = AuthManager.currentAccount()?.photoUrl.orEmpty(),
                                        )
                                        PersonStore.save(context, PersonStore.load(context).map { if (it.id == updatedPerson.id) updatedPerson else it })
                                        onPersonUpdated(updatedPerson)
                                    }
                                }
                                val title = when (result.status) {
                                    SyncStatus.SYNCED -> "${toSync.name} - Synced"
                                    SyncStatus.NOT_SIGNED_IN -> "${toSync.name} - Sign in to sync"
                                    SyncStatus.QUOTA_FULL -> "${toSync.name} - Sync limit reached"
                                    SyncStatus.FORBIDDEN -> "${toSync.name} - You are no longer in this group"
                                    SyncStatus.FAILED -> "${toSync.name} - Sync failed, try again"
                                }
                                undoToastState.show(
                                    title = title,
                                    icon = { tint ->
                                        Image(
                                            imageVector = if (result.status == SyncStatus.SYNCED) IonIcons.CloudUploadOutline else IonIcons.Refresh,
                                            contentDescription = null,
                                            colorFilter = ColorFilter.tint(tint),
                                            modifier = Modifier.size(24.dp),
                                        )
                                    },
                                    durationMillis = if (result.status == SyncStatus.SYNCED) 3500 else 5000,
                                )
                            }
                        },
                    ),
                ),
            )
        }
    }

    // Sync-off confirmation (same dropdown item, when already synced):
    // removes the cloud copy on the server (owner unsync / member leave),
    // then clears the local sync flag. The local copy stays on this device.
    if (showSyncOffDialog) {
        person?.let { currentPerson ->
            MochiDialog(
                visible = true,
                onDismissRequest = { if (!syncOffInProgress) showSyncOffDialog = false },
                title = "Turn off sync?",
                message = "Syncing will stop for ${currentPerson.name}. Its cloud copy will be removed for everyone in the group. A copy stays on this device.",
                colors = MochiDialogDefaults.colors(container = MochiTheme.colorScheme.surfaceContainerLowest, message = MochiTheme.colorScheme.onSurfaceVariant),
                actions = persistentListOf(
                    MochiDialogAction(
                        label = "Cancel",
                        role = MochiDialogActionRole.Cancel,
                        onClick = { if (!syncOffInProgress) showSyncOffDialog = false },
                    ),
                    MochiDialogAction(
                        label = if (syncOffInProgress) {
                            if (currentPerson.isSyncOwner) "Disabling…" else "Leaving…"
                        } else {
                            "Sync Off"
                        },
                        role = MochiDialogActionRole.Destructive,
                        onClick = {
                            if (syncOffInProgress) return@MochiDialogAction
                            syncOffInProgress = true
                            syncScope.launch {
                                val storedPerson = PersonStore.load(context).firstOrNull { it.id == currentPerson.id } ?: currentPerson
                                if (!SyncManager.fetchPendingBeforeDetach(context, storedPerson)) {
                                    syncOffInProgress = false
                                    showSyncOffDialog = false
                                    undoToastState.show(
                                        title = "Couldn't fetch latest entries - check your internet and try again",
                                        durationMillis = 4000,
                                    )
                                    return@launch
                                }
                                transactions = TransactionStore.load(context, personKey)
                                val result = SyncManager.unsyncPerson(context, currentPerson.id)
                                syncOffInProgress = false
                                showSyncOffDialog = false
                                if (result.status == SyncStatus.SYNCED || result.status == SyncStatus.NOT_SIGNED_IN) {
                                    if (currentPerson.syncEnabled) {
                                        val updated = storedPerson.copy(syncEnabled = false, frozen = true)
                                        PersonStore.save(context, PersonStore.load(context).map { if (it.key == updated.key) updated else it })
                                        onPersonUpdated(updated)
                                    }
                                    undoToastState.show(
                                        title = "${currentPerson.name} - Sync off",
                                        icon = { tint ->
                                            Image(
                                                imageVector = IonIcons.CloudOfflineOutline,
                                                contentDescription = null,
                                                colorFilter = ColorFilter.tint(tint),
                                                modifier = Modifier.size(24.dp),
                                            )
                                        },
                                        durationMillis = 3500,
                                    )
                                } else {
                                    undoToastState.show(
                                        title = "${currentPerson.name} - Sync off failed",
                                        icon = { tint ->
                                            Image(
                                                imageVector = IonIcons.Refresh,
                                                contentDescription = null,
                                                colorFilter = ColorFilter.tint(tint),
                                                modifier = Modifier.size(24.dp),
                                            )
                                        },
                                        durationMillis = 5000,
                                    )
                                }
                            }
                        },
                    ),
                ),
            )
        }
    }
}

@Composable
internal fun AmountField(
    value: String,
    onValueChange: (String) -> Unit,
    currencySymbol: String,
    amountModifier: Modifier,
    modifier: Modifier = Modifier,
) {
    // Keep the cursor at the end of the amount once the field is focused,
    // so auto-focus lands at the very last position.
    var fieldState by remember { mutableStateOf(TextFieldValue(value, TextRange(value.length))) }
    LaunchedEffect(value) {
        fieldState = fieldState.copy(
            text = value,
            selection = TextRange(value.length),
            composition = null,
        )
    }
    val baseFontSize = 80.sp
    val baseLineHeight = 88.sp
    val baseAmountStyle = MochiTheme.textStyles.body.copy(fontSize = baseFontSize, lineHeight = baseLineHeight)
    val fieldColors = MochiTextFieldDefaults.colors(container = Color.Transparent)
    val textMeasurer = rememberTextMeasurer()
    val density = LocalDensity.current
    val symbolWidthPx = textMeasurer.measure(currencySymbol, baseAmountStyle).size.width.toFloat()
    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .height(120.dp)
            .background(MochiDefaults.fill(), MochiTextFieldDefaults.Shape)
            .padding(start = 16.dp, top = 8.dp, end = 6.dp, bottom = 8.dp),
    ) {
        val availableWidthPx = with(density) {
            (maxWidth.toPx() - symbolWidthPx - MochiTextFieldDefaults.HorizontalPadding.toPx() * 2f - 10.dp.toPx())
                .coerceAtLeast(1f)
        }
        val textWidthPx = textMeasurer.measure(
            text = formatAmountInput(value),
            style = baseAmountStyle,
            constraints = Constraints(maxWidth = Int.MAX_VALUE),
        ).size.width.toFloat()
        // No animation, no horizontal scrolling: when it does not fit, shrink the font synchronously to exactly fit.
        val fontScale = if (textWidthPx <= availableWidthPx) 1f else (availableWidthPx / textWidthPx).coerceIn(0.45f, 1f)
        val amountStyle = baseAmountStyle.copy(fontSize = baseFontSize * fontScale)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = currencySymbol,
                style = amountStyle,
                color = fieldColors.placeholder,
                maxLines = 1,
            )
            val amountInputStyle = amountStyle.copy(color = fieldColors.content)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(104.dp)
                    .padding(start = MochiTextFieldDefaults.HorizontalPadding),
                contentAlignment = Alignment.CenterStart,
            ) {
                BasicTextField(
                    value = fieldState,
                    onValueChange = { v ->
                        val sanitized = sanitizeAmount(v.text)
                        fieldState = if (sanitized == v.text) {
                            v
                        } else {
                            TextFieldValue(sanitized, TextRange(sanitized.length), null)
                        }
                        onValueChange(sanitized)
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    textStyle = amountInputStyle,
                    cursorBrush = SolidColor(fieldColors.cursor),
                    singleLine = true,
                    maxLines = 1,
                    visualTransformation = AmountGroupingTransformation,
                    modifier = Modifier.fillMaxWidth().then(amountModifier),
                )
            }
        }
    }
}

internal fun formatAmountInput(amount: String): String {
    if (amount.isEmpty()) return ""
    val dot = amount.indexOf('.')
    val whole = if (dot >= 0) amount.substring(0, dot) else amount
    val fraction = if (dot >= 0) amount.substring(dot + 1) else ""
    val groupedWhole = if (whole.isEmpty()) {
        ""
    } else {
        val formatter = NumberFormat.getIntegerInstance(Locale.getDefault()) as DecimalFormat
        formatter.minimumIntegerDigits = whole.length
        formatter.format(whole.toLongOrNull() ?: 0L)
    }
    return if (dot >= 0) "$groupedWhole.$fraction" else groupedWhole
}

internal fun amountToLong(amount: String): Long {
    val sanitized = sanitizeAmount(amount.trim())
    if (sanitized.isEmpty()) return 0L
    val dot = sanitized.indexOf('.')
    val whole = (if (dot >= 0) sanitized.substring(0, dot) else sanitized).ifEmpty { "0" }
    val fraction = if (dot >= 0) sanitized.substring(dot + 1) else ""
    val cents = fraction.filter { it in '0'..'9' }.take(2).padEnd(2, '0').ifEmpty { "0" }
    return whole.toLongOrNull()?.times(100L)?.plus(cents.toLongOrNull() ?: 0L) ?: 0L
}

internal fun minorUnitsToAmount(minorUnits: Long): String {
    val whole = kotlin.math.abs(minorUnits / 100L)
    val cents = kotlin.math.abs(minorUnits % 100L)
    // Drop the decimal when there are no cents: 100, not 100.00
    return if (cents == 0L) "$whole" else "$whole.${cents.toString().padStart(2, '0')}"
}

internal fun sanitizeAmount(input: String): String {
    var whole = ""
    var fraction = ""
    var dotSeen = false
    for (char in input) {
        when {
            char == '.' && !dotSeen -> dotSeen = true
            char in '0'..'9' -> {
                if (dotSeen) {
                    if (fraction.length < 2) fraction += char
                } else if (whole.length < 6) {
                    whole += char
                }
            }
        }
    }
    return when {
        dotSeen && whole.isEmpty() -> "0.$fraction"
        dotSeen -> "$whole.$fraction"
        else -> whole
    }
}
/** Adds device thousand separators to the raw amount while keeping the cursor mapped correctly. */
private object AmountGroupingTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val original = text.text
        val formatted = formatAmountInput(original)
        val mapping = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int {
                var raw = 0
                var transformed = 0
                while (raw < offset && raw < original.length) {
                    if (transformed < formatted.length && formatted[transformed] == ',') transformed++
                    transformed++
                    raw++
                }
                return transformed.coerceAtMost(formatted.length)
            }

            override fun transformedToOriginal(offset: Int): Int {
                var transformed = 0
                var raw = 0
                while (transformed < offset && transformed < formatted.length) {
                    if (formatted[transformed] != ',') raw++
                    transformed++
                }
                return raw.coerceAtMost(original.length)
            }
        }
        return TransformedText(AnnotatedString(formatted), mapping)
    }
}


/** One transaction row, extracted so each entry keeps a stable identity during sort reordering. */
@Composable
internal fun TransactionEntryRow(
    tx: Transaction,
    accent: Color,
    currencySymbol: String,
    displayAmount: Long,
    rollDirection: Int,
    amountStyle: TextStyle? = null,
    titleLabel: String? = null,
    displayType: String = tx.type,
    displayTimefilled: Long = tx.timefilled,
    onClick: () -> Unit,
    onLongPressEdit: () -> Unit = {},
    onLongPressDelete: () -> Unit = {},
    showLongPressMenu: Boolean = true,
    rowBackground: Color? = null,
    authorName: String = "",
    authorPhotoUrl: String = "",
    showNewDot: Boolean = false,
) {
    // Filled date only (no time), in the device default date format.
    val filledDateText = remember(displayTimefilled) {
        DateFormat.getDateInstance(DateFormat.MEDIUM, Locale.getDefault()).format(Date(displayTimefilled))
    }
    val labelText = titleLabel ?: displayType
    // Type-driven colors follow the displayed type and animate smoothly when it flips at landing.
    val animatedAccent by animateColorAsState(
        targetValue = accent,
        animationSpec = MochiSprings.snappy(450),
        label = "entryAccent",
    )
    // Long-press menu (Edit / Delete), same lifted-card behaviour as the Home rows.
    MochiContextMenu(
        items = persistentListOf(
            MochiItem(
                label = "Edit",
                icon = { tint ->
                    Image(
                        imageVector = IonIcons.CreateOutline,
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
        onItemClick = { index -> if (index == 0) onLongPressEdit() else onLongPressDelete() },
        enabled = showLongPressMenu,
        // Invisible 1dp accessory: forces mochi to uplift the card with the menu
        // below it when there is no space underneath (see the Home rows).
        accessory = { Spacer(Modifier.size(1.dp)) },
    ) {
        // Own card background: matches the host list card normally, and travels
        // with the row when the context menu lifts it. Inset 1dp top/bottom so
        // the section dividers at the row boundaries stay visible while the
        // lifted clone lands back into place instead of being covered by it.
        Box {
            Box(
                Modifier
                    .matchParentSize()
                    .padding(vertical = 1.dp)
                    .background(
                        rowBackground ?: MochiDefaults.groupedContainer(),
                        MochiRoundedRectangle(MochiListDefaults.SectionCorner),
                    ),
            )
            MochiListRow(
                // No grey press overlay when long-pressing for the context menu.
                colors = MochiListDefaults.colors(highlight = Color.Transparent),
                onClick = onClick,
                title = "",
            titleTrailing = {
                Column(horizontalAlignment = Alignment.Start) {
                    // Blur-transforms when the displayed Send/Receive text changes at landing.
                    MochiBlurCrossfade(labelText, contentAlignment = Alignment.CenterStart) { text ->
                        Text(
                            text = text,
                            style = MochiTheme.textStyles.subhead.copy(fontWeight = FontWeight.Bold),
                            color = MochiTheme.colorScheme.onSurface.copy(alpha = 0.75f),
                        )
                    }
                    // Avatar only, immediately before the date.
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (authorPhotoUrl.isNotBlank()) {
                            AsyncImage(
                                model = authorPhotoUrl,
                                contentDescription = authorName,
                                contentScale = androidx.compose.ui.layout.ContentScale.Crop,
                                modifier = Modifier.size(16.dp).clip(androidx.compose.foundation.shape.CircleShape),
                            )
                            Spacer(Modifier.width(4.dp))
                        } else if (authorName.isNotBlank()) {
                            Box(
                                Modifier
                                    .size(16.dp)
                                    .background(MochiDefaults.fill(), androidx.compose.foundation.shape.CircleShape),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = authorName.trim().firstOrNull()?.uppercase() ?: "?",
                                    style = MochiTheme.textStyles.footnote.copy(fontSize = 8.sp, fontWeight = FontWeight.Bold),
                                    color = MochiTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Spacer(Modifier.width(4.dp))
                        }
                        // Blur-transforms when the displayed date changes at landing.
                        MochiBlurCrossfade(filledDateText, contentAlignment = Alignment.CenterStart) { text ->
                            Text(
                                text = text,
                                style = MochiTheme.textStyles.footnote,
                                color = MochiTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            },
            trailing = {
                MochiCounterText(
                    text = currencySymbol + formatAmountInput(minorUnitsToAmount(displayAmount)),
                    direction = rollDirection,
                    style = amountStyle ?: MochiTheme.textStyles.subhead.copy(fontWeight = FontWeight.Bold),
                    color = animatedAccent,
                )
            },
            leadingSize = 34.dp,
            leadingStyle = MochiListLeadingStyle.Tile,
            leading = {
                MochiBadgedBox(badge = if (showNewDot) "" else null) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .background(
                                animatedAccent.copy(alpha = 0.18f),
                                MochiRoundedRectangle(MochiListDefaults.LeadingCorner),
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        // Blur-transforms (with its accent tint) when the displayed type flips.
                        MochiBlurCrossfade(displayType, contentAlignment = Alignment.Center) { type ->
                            MochiIonicon(
                                if (type == "Send") "arrow-up" else "arrow-down",
                                tint = animatedAccent,
                                size = 18.dp,
                            )
                        }
                    }
                }
            },
            )
        }
    }
}
