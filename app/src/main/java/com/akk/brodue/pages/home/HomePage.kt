// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.pages.home

import com.akk.brodue.pages.formatAmountInput
import com.akk.brodue.pages.minorUnitsToAmount
import com.akk.brodue.pages.sanitizeCategoryName

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import com.akk.brodue.icons.ionicons.IonIcons
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.akk.brodue.common.PersonInfoDrawer
import com.akk.brodue.common.avatarInitials
import com.akk.brodue.common.SyncDrawer
import com.akk.brodue.common.pushOnce
import com.akk.brodue.common.showArchiveUndoToast
import com.akk.brodue.common.showRestoredToast
import com.akk.brodue.common.ShareDownloadDrawer
import com.akk.brodue.auth.AuthManager
import com.akk.brodue.data.PersonStore
import coil.compose.AsyncImage
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import com.akk.brodue.data.sync.SyncManager
import com.akk.brodue.model.effectiveDisplayName
import com.akk.brodue.model.showsOwnerPhoto
import com.akk.brodue.data.SeenStore
import com.akk.brodue.data.isUnseenBy
import com.akk.brodue.data.TransactionStore
import com.akk.brodue.model.Person
import com.akk.brodue.model.key
import ui.feice.mochi.anim.MochiSprings
import ui.feice.mochi.basic.MochiAvatar
import ui.feice.mochi.basic.MochiBadgedBox
import ui.feice.mochi.basic.MochiBarIconButton
import ui.feice.mochi.basic.MochiToastHost
import ui.feice.mochi.basic.rememberMochiToastState
import ui.feice.mochi.basic.rememberMochiSheetState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import ui.feice.mochi.basic.MochiButtonStyle
import ui.feice.mochi.basic.MochiChip
import ui.feice.mochi.basic.MochiContextMenu
import ui.feice.mochi.basic.MochiEmptyState
import ui.feice.mochi.basic.MochiCheckbox
import ui.feice.mochi.basic.MochiIconButton
import androidx.compose.foundation.layout.height
import ui.feice.mochi.basic.MochiSearchBar
import ui.feice.mochi.basic.MochiButton
import ui.feice.mochi.theme.LocalContentColor
import ui.feice.mochi.effect.content.MochiBlurCrossfade
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.ui.layout.layout
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardCapitalization
import com.akk.brodue.common.AutoUnfocusOnPageChange
import com.akk.brodue.common.SearchAutoFocusScript
import com.akk.brodue.common.BroDueSheet
import com.akk.brodue.data.FilterListStore
import com.akk.brodue.data.HomeSortStore
import com.akk.brodue.icons.material.KeyboardArrowDown
import com.akk.brodue.icons.material.KeyboardArrowUp
import com.akk.brodue.icons.material.Schedule
import com.akk.brodue.icons.material.Sort
import com.akk.brodue.icons.material.SortByAlpha
import ui.feice.mochi.basic.MochiChipDefaults
import ui.feice.mochi.basic.MochiDropdownDefaults
import ui.feice.mochi.basic.MochiIconDropdown
import com.akk.brodue.model.FilterList
import ui.feice.mochi.basic.MochiBarButton
import ui.feice.mochi.basic.MochiButtonDefaults
import ui.feice.mochi.basic.MochiSheetHeader
import ui.feice.mochi.basic.MochiSheetScaffold
import ui.feice.mochi.basic.MochiTextField
import ui.feice.mochi.effect.content.MochiMorphIcon
import ui.feice.mochi.icons.MochiIconStyle
import ui.feice.mochi.icons.rememberMochiIonicon
import ui.feice.mochi.list.MochiListCard
import ui.feice.mochi.list.mochiReorderable
import ui.feice.mochi.list.rememberMochiReorderState
import ui.feice.mochi.navigation.MochiBackButton
import ui.feice.mochi.navigation.MochiNavHost
import ui.feice.mochi.navigation.rememberMochiNavigator
import ui.feice.mochi.basic.MochiDialog
import ui.feice.mochi.basic.MochiDialogDefaults
import ui.feice.mochi.basic.MochiDialogAction
import ui.feice.mochi.basic.MochiDialogActionRole
import ui.feice.mochi.basic.MochiItem
import ui.feice.mochi.basic.Text
import ui.feice.mochi.effect.content.MochiCounterText
import ui.feice.mochi.icons.MochiIonicon
import ui.feice.mochi.ios.LocalIosPalette
import ui.feice.mochi.list.mochiListSection
import ui.feice.mochi.list.withMochiItemAnimation
import ui.feice.mochi.list.rows
import ui.feice.mochi.list.MochiListDefaults
import ui.feice.mochi.list.MochiListLeadingStyle
import ui.feice.mochi.list.MochiListRow
import ui.feice.mochi.navigation.MochiLazyLargeTitleScaffold
import ui.feice.mochi.navigation.MochiNavigator
import ui.feice.mochi.shape.MochiRoundedRectangle
import ui.feice.mochi.theme.MochiDefaults
import ui.feice.mochi.theme.MochiTheme

// Built-in filter lists (like the default categories): always first unless reordered/hidden.
private val defaultLists = listOf(
    FilterList("All"),
    FilterList("Favorite"),
)

private const val ListsRoute = "lists"
private const val AddListRoute = "add-list"
private const val EditListRoute = "edit-list"

// One selectable person row for the Add/Edit List pages: tap toggles membership,
// shown by a filled circle with a checkmark.
@Composable
private fun PersonSelectRow(person: Person, selected: Boolean, onToggle: () -> Unit) {
    // Two-letter initials, but only when the name has two words (max two).
    val initials = avatarInitials(person.effectiveDisplayName)
    MochiListRow(
        title = person.name,
        onClick = onToggle,
        leadingStyle = MochiListLeadingStyle.Tile,
        leadingSize = 40.dp,
        leading = {
            MochiAvatar(initials = initials, size = 40.dp)
        },
        trailing = {
            MochiCheckbox(
                checked = selected,
                onCheckedChange = { onToggle() },
            )
        },
    )
}

// Searchable checklist of persons for the Add/Edit List pages.
@Composable
private fun PersonSelectList(
    people: List<Person>,
    selectedIds: Set<String>,
    onToggle: (Person) -> Unit,
) {
    var query by remember { mutableStateOf("") }
    val filtered = if (query.isBlank()) {
        people
    } else {
        people.filter { it.name.contains(query.trim(), ignoreCase = true) }
    }
    MochiSearchBar(
        query = query,
        onQueryChange = { query = it },
        placeholder = "Search persons",
    )
    if (people.isEmpty()) {
        MochiEmptyState("No persons")
    } else if (filtered.isEmpty()) {
        MochiEmptyState("No persons found")
    } else {
        MochiListCard {
            filtered.forEach { person ->
                PersonSelectRow(
                    person = person,
                    selected = person.id in selectedIds,
                    onToggle = { onToggle(person) },
                )
            }
        }
    }
}

@Composable
fun HomePage(
    people: List<Person>,
    onAddPerson: () -> Unit,
    onPersonClick: (Person) -> Unit,
    modifier: Modifier = Modifier,
    isHomeTabSelected: Boolean = true,
    onPersonUpdated: (Person) -> Unit = {},
    onPeopleReload: () -> Unit = {},
    peopleRefreshKey: Int = 0,
    searchQuery: String = "",
    searchActive: Boolean = false,
) {
    // Root route + tab selection: reading them re-runs this page when we land back on the
    // Home tab, so balances refresh (and roll) instantly instead of staying stale.
    // Edits made from the Logs drawer don't change the route, so the tab flag is what
    // triggers the refresh when the user switches back to Home.
    val rootRoute = MochiNavigator.current?.current
    val context = LocalContext.current
    // Drawers hosted directly on Home (opened by long-press on a person row).
    val shareSheet = rememberMochiSheetState(detents = listOf(ui.feice.mochi.basic.MochiSheetDetent.Medium))
    val infoSheet = rememberMochiSheetState(detents = listOf(ui.feice.mochi.basic.MochiSheetDetent.Large))
    val peopleSheet = rememberMochiSheetState(detents = listOf(ui.feice.mochi.basic.MochiSheetDetent.Large))
    var drawerPerson by remember { mutableStateOf<Person?>(null) }
    var archiveConfirmPerson by remember { mutableStateOf<Person?>(null) }
    var homeShareMode by remember { mutableStateOf(false) }
    // Filter lists under the title (All/Favorite defaults + customs), selected by name.
    var customLists by remember { mutableStateOf(FilterListStore.load(context)) }
    var listOrder by remember { mutableStateOf(FilterListStore.loadOrder(context)) }
    var hiddenLists by remember { mutableStateOf(FilterListStore.loadHidden(context).toSet()) }
    // Lists can be replaced wholesale by a backup restore (peopleRefreshKey bumps):
    // reload from the store so chips/drawer reflect the restored data.
    LaunchedEffect(peopleRefreshKey) {
        if (peopleRefreshKey > 0) {
            customLists = FilterListStore.load(context)
            listOrder = FilterListStore.loadOrder(context)
            hiddenLists = FilterListStore.loadHidden(context).toSet()
        }
    }
    var selectedListName by rememberSaveable { mutableStateOf("All") }
    var homeSortMode by rememberSaveable { mutableIntStateOf(HomeSortStore.loadMode(context)) }
    var homeSortDescending by rememberSaveable { mutableStateOf(HomeSortStore.loadDescending(context)) }
    var sortExpanded by remember { mutableStateOf(false) }
    LaunchedEffect(homeSortMode, homeSortDescending) {
        HomeSortStore.save(context, homeSortMode, homeSortDescending)
    }
    var editingListName by remember { mutableStateOf("") }
    val listsSheet = rememberMochiSheetState(detents = listOf(ui.feice.mochi.basic.MochiSheetDetent.Large))
    val listsNav = rememberMochiNavigator(ListsRoute)
    val addMembersSheet = rememberMochiSheetState(detents = listOf(ui.feice.mochi.basic.MochiSheetDetent.Large))
    var addMembersListName by remember { mutableStateOf("") }
    val allLists = run {
        val base = defaultLists + customLists
        val orderedNames = listOrder.map { it.lowercase() }
        orderedNames.mapNotNull { name -> base.firstOrNull { it.name.lowercase() == name } } +
            base.filter { it.name.lowercase() !in orderedNames }
    }
    // "All" is never hidden, even if an older saved state had it in the hidden set.
    val visibleLists = allLists.filterNot { it.name in hiddenLists && it.name != "All" }
    val selectedList = visibleLists.firstOrNull { it.name == selectedListName } ?: visibleLists.firstOrNull()
    // Search auto-focus: drawer opens hide the keyboard but keep search focus.
    SearchAutoFocusScript(
        searching = searchActive,
        rootRoute = rootRoute,
        sheetStates = listOf(shareSheet, infoSheet, listsSheet, addMembersSheet, peopleSheet),
    )
    val shareToast = rememberMochiToastState()
    val homeListState = rememberLazyListState()

    // Opens the dialer for this person; without a saved number, shows a toast instead.
    fun callPerson(person: Person) {
        if (person.mobile.isBlank()) {
            shareToast.show(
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

    fun openDrawerFor(person: Person, action: Int) {
        drawerPerson = person
        when (action) {
            0 -> callPerson(person)
            1 -> {
                homeShareMode = false
                shareSheet.show()
            }
            2 -> {
                homeShareMode = true
                shareSheet.show()
            }
            3 -> infoSheet.show()
            4 -> if (person.syncEnabled) peopleSheet.show() else archiveConfirmPerson = person
        }
    }
    MochiLazyLargeTitleScaffold(
        title = "Home",
        modifier = modifier,
        listState = homeListState,
        // Swipe-to-refresh only while signed in with at least one synced
        // person; otherwise no pull gesture / loading indicator at all.
        onRefresh = if (AuthManager.currentAccount() != null && people.any { it.syncEnabled }) {
            {
                when (val result = SyncManager.manualRefreshHome(context)) {
                    SyncManager.ManualRefreshResult.Done -> onPeopleReload()
                    is SyncManager.ManualRefreshResult.RateLimited -> Unit
                    SyncManager.ManualRefreshResult.Failed -> Unit
                }
            }
        } else {
            null
        },
        actions = {
            MochiBarIconButton(
                onClick = onAddPerson,
                modifier = Modifier.semantics { contentDescription = "Add person" },
                navId = "app.trailing",
                contentKey = "add-outline",
            ) {
                MochiIonicon("add-outline")
            }
        },
    ) {
        // List filter chips under the title: visible lists + add-lists button,
        // horizontally scrollable with gradient fade at the edges.
        item(key = "filters") {
            val chipsState = rememberLazyListState()
            val chipsSpacingPx = with(LocalDensity.current) { 8.dp.roundToPx() }
            // Bounce-fill (same trick as the scaffold's): pad the row content to
            // viewport+1px so overscroll rubber engages even when very few chips fit.
            val chipsFill by remember(chipsState, chipsSpacingPx) {
                derivedStateOf {
                    val info = chipsState.layoutInfo
                    val items = info.visibleItemsInfo
                    if (items.isEmpty()) return@derivedStateOf 0
                    val first = items[0]
                    if (first.index != 0) return@derivedStateOf 0
                    val count = info.totalItemsCount
                    val lastItem = items[items.lastIndex]
                    if (lastItem.index < count - 2) return@derivedStateOf 0
                    val lastReal = if (lastItem.key != "chips-bounce-fill") {
                        lastItem
                    } else if (items.size >= 2) {
                        items[items.lastIndex - 1]
                    } else {
                        return@derivedStateOf 0
                    }
                    if (lastReal.index < count - 2) return@derivedStateOf 0
                    val realEnd = lastReal.offset + lastReal.size - first.offset
                    val room = info.viewportSize.width - info.beforeContentPadding - info.afterContentPadding
                    (room - realEnd - chipsSpacingPx + 1).coerceAtLeast(0)
                }
            }
            LazyRow(
                state = chipsState,
                modifier = Modifier
                    // Edge-to-edge: constrain the row to the full viewport width
                    // (parent padded width + the scaffold's 16dp content padding on
                    // each side), report the padded width, and place it shifted back
                    // by that padding. Extra height so chip press deform is not clipped.
                    .layout { m, c ->
                        val padPx = 16.dp.roundToPx()
                        val p = m.measure(
                            c.copy(
                                minWidth = c.maxWidth + padPx * 2,
                                maxWidth = c.maxWidth + padPx * 2,
                            ),
                        )
                        layout(c.maxWidth, p.height) { p.place(-padPx, 0) }
                    }
                    .height(44.dp),
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
              withMochiItemAnimation().apply {
                item(key = "sort-home") {
                    val chipColors = MochiChipDefaults.colors()
                    val orderLabels = when (homeSortMode) {
                        1 -> listOf("Receivable first", "Payable first")
                        2 -> listOf("Newest first", "Oldest first")
                        else -> listOf("A - Z", "Z - A")
                    }
                    val orderDescs = when (homeSortMode) {
                        1, 2 -> listOf(true, false)
                        else -> listOf(false, true)
                    }
                    MochiIconDropdown(
                        expanded = sortExpanded,
                        onExpandedChange = { sortExpanded = it },
                        items = persistentListOf(
                            MochiItem(
                                label = "Name",
                                checked = homeSortMode == 0,
                                icon = { tint ->
                                    Image(
                                        imageVector = SortByAlpha,
                                        contentDescription = null,
                                        colorFilter = ColorFilter.tint(tint),
                                        modifier = Modifier.size(24.dp),
                                    )
                                },
                            ),
                            MochiItem(
                                label = "Amount",
                                checked = homeSortMode == 1,
                                icon = { tint ->
                                    Image(
                                        imageVector = Sort,
                                        contentDescription = null,
                                        colorFilter = ColorFilter.tint(tint),
                                        modifier = Modifier.size(24.dp),
                                    )
                                },
                            ),
                            MochiItem(
                                label = "Recent",
                                checked = homeSortMode == 2,
                                icon = { tint ->
                                    Image(
                                        imageVector = Schedule,
                                        contentDescription = null,
                                        colorFilter = ColorFilter.tint(tint),
                                        modifier = Modifier.size(24.dp),
                                    )
                                },
                            ),
                            MochiItem(
                                label = when {
                                    homeSortMode == 1 -> if (homeSortDescending) "Receivable first" else "Payable first"
                                    homeSortMode == 2 -> if (homeSortDescending) "Newest first" else "Oldest first"
                                    else -> if (homeSortDescending) "Z - A" else "A - Z"
                                },
                                divider = true,
                                icon = { tint ->
                                    Image(
                                        imageVector = if (homeSortDescending) KeyboardArrowDown else KeyboardArrowUp,
                                        contentDescription = null,
                                        colorFilter = ColorFilter.tint(tint),
                                        modifier = Modifier.size(24.dp),
                                    )
                                },
                                submenu = persistentListOf(
                                    MochiItem(
                                        label = orderLabels[0],
                                        checked = homeSortDescending == orderDescs[0],
                                        onClick = { homeSortDescending = orderDescs[0] },
                                    ),
                                    MochiItem(
                                        label = orderLabels[1],
                                        checked = homeSortDescending == orderDescs[1],
                                        onClick = { homeSortDescending = orderDescs[1] },
                                    ),
                                ),
                            ),
                        ),
                        onItemClick = { index ->
                            when (index) {
                                0 -> {
                                    homeSortMode = 0
                                    homeSortDescending = false
                                }
                                1 -> {
                                    homeSortMode = 1
                                    homeSortDescending = true
                                }
                                2 -> {
                                    homeSortMode = 2
                                    homeSortDescending = true
                                }
                                else -> Unit
                            }
                        },
                        selectedIndex = homeSortMode,
                        colors = MochiDropdownDefaults.iconDropdownColors(
                            buttonColor = chipColors.container,
                            buttonContentColor = chipColors.content,
                        ),
                        size = 32.dp,
                        modifier = Modifier.semantics { contentDescription = "Sort" },
                    ) {
                        Image(
                            imageVector = when (homeSortMode) {
                                1 -> Sort
                                2 -> Schedule
                                else -> SortByAlpha
                            },
                            contentDescription = null,
                            colorFilter = ColorFilter.tint(chipColors.content),
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
                visibleLists.forEach { list ->
                    item(key = list.name) {
                        MochiChip(
                            label = list.name,
                            selected = selectedList?.name == list.name,
                            onClick = {
                                // Clicking the already-open custom list again: add persons
                                // to it. Default lists (All/Favorite) never open the drawer.
                                val isDefault = defaultLists.any { it.name == list.name }
                                if (selectedListName == list.name && !isDefault) {
                                    addMembersListName = list.name
                                    addMembersSheet.show()
                                } else {
                                    selectedListName = list.name
                                }
                            },
                        )
                    }
                }
                item(key = "add-list") {
                    MochiIconButton(
                        onClick = { listsSheet.show() },
                        modifier = Modifier.semantics { contentDescription = "Lists" },
                        style = MochiButtonStyle.Tonal,
                        size = 32.dp,
                    ) {
                        MochiIonicon("add", size = 18.dp)
                    }
                }
                item(key = "chips-bounce-fill") {
                    Spacer(
                        Modifier.height(1.dp).layout { m, c ->
                            val p = m.measure(c.copy(minWidth = 0, maxWidth = chipsFill.coerceAtLeast(0)))
                            layout(chipsFill, p.height) { p.place(0, 0) }
                        },
                    )
                }
              }
            }
        }
        // Archived people are no longer shown on Home; they live in the Logs archive drawer.
        // Search (tab-bar query) matches name, mobile number, or net balance.
        val searchText = searchQuery.trim()
        val visiblePeople = people.filter { person ->
            !person.archived && when (selectedList?.name) {
                null, "All" -> true
                "Favorite" -> person.favorite
                else -> selectedList?.memberIds?.contains(person.id) == true
            } && if (searchText.isEmpty()) {
                true
            } else {
                val net = TransactionStore.load(context, person.key).sumOf { tx ->
                    if (tx.type == "Receive") tx.amount else -tx.amount
                }
                val balanceText = formatAmountInput(minorUnitsToAmount(kotlin.math.abs(net)))
                person.name.contains(searchText, ignoreCase = true) ||
                    person.mobile.contains(searchText) ||
                    balanceText.contains(searchText) ||
                    net.toString().contains(searchText)
            }
        }
        // Primary sort (user direction) + fixed tie-break chains:
        // Name -> Amount (Receivable first) -> Recent (Newest first)
        // Amount -> Name (A-Z) -> Recent (Newest first)
        // Recent -> Name (A-Z) -> Amount (Receivable first)
        val sortStats = visiblePeople.associate { person ->
            val txs = TransactionStore.load(context, person.key)
            person.key to (
                txs.sumOf { tx -> if (tx.type == "Receive") tx.amount else -tx.amount } to
                    (txs.maxOfOrNull { it.timereal } ?: 0L)
                )
        }
        val byNameAsc = compareBy<Person> { it.name.lowercase() }
        fun amountGroupComparator(receivableFirst: Boolean): Comparator<Person> = Comparator { a, b ->
            val na = sortStats[a.key]?.first ?: 0L
            val nb = sortStats[b.key]?.first ?: 0L
            fun rank(net: Long): Int = when {
                net == 0L -> 2
                (net < 0) == receivableFirst -> 0
                else -> 1
            }
            val byGroup = rank(na).compareTo(rank(nb))
            if (byGroup != 0) byGroup else kotlin.math.abs(nb).compareTo(kotlin.math.abs(na))
        }
        val amountReceivableFirst = amountGroupComparator(receivableFirst = true)
        val amountPayableFirst = amountGroupComparator(receivableFirst = false)
        val byRecentNewest = compareByDescending<Person> { sortStats[it.key]?.second ?: 0L }
        val byRecentOldest = compareBy<Person> { sortStats[it.key]?.second ?: 0L }
        val sortComparator = when (homeSortMode) {
            1 -> (if (homeSortDescending) amountReceivableFirst else amountPayableFirst)
                .thenComparing(byNameAsc)
                .thenComparing(byRecentNewest)
            2 -> (if (homeSortDescending) byRecentNewest else byRecentOldest)
                .thenComparing(byNameAsc)
                .thenComparing(amountReceivableFirst)
            else -> (if (homeSortDescending) byNameAsc.reversed() else byNameAsc)
                .thenComparing(amountReceivableFirst)
                .thenComparing(byRecentNewest)
        }
        val sortedPeople = visiblePeople.sortedWith(sortComparator)
        if (visiblePeople.isNotEmpty()) {
            // Same lazy section rows as the entries list: stable keys give the
            // persons placement animation when the list changes (add/archive).
            mochiListSection(key = "people") {
                rows(sortedPeople, key = { it.key }) { person ->
                    HomePersonRow(person, rootRoute, isHomeTabSelected, peopleRefreshKey, { action -> openDrawerFor(person, action) }, isFirst = person == sortedPeople.firstOrNull()) { onPersonClick(person) }
                }
            }
        }
        // Empty states: if the (list-filtered) people themselves are empty, show
        // "No Persons" with the Add button for custom lists; if people exist but
        // the search matched none, show "No Result Found" without the button.
        val listPeople = people.filter { person ->
            !person.archived && when (selectedList?.name) {
                null, "All" -> true
                "Favorite" -> person.favorite
                else -> selectedList?.memberIds?.contains(person.id) == true
            }
        }
        val noMatch = searchText.isNotEmpty() && listPeople.isNotEmpty() && visiblePeople.isEmpty()
        // Genuinely no people yet (first run): the All list otherwise renders
        // nothing at all under the chips, so show a fuller welcome empty state
        // with an Add Person action instead of a blank page.
        val isFirstRunEmpty = searchText.isEmpty() && people.none { !it.archived }
        val showEmptyBlock = visiblePeople.isEmpty() &&
            (isFirstRunEmpty || (selectedList != null && (selectedList.name != "All" || noMatch)))
        if (showEmptyBlock) {
            item(key = "empty-list") {
                if (isFirstRunEmpty) {
                    MochiEmptyState(
                        title = "No Persons",
                        message = "Add a person to start tracking who owes whom.",
                        icon = {
                            Image(
                                imageVector = IonIcons.PersonAdd,
                                contentDescription = null,
                                colorFilter = ColorFilter.tint(LocalContentColor.current),
                                modifier = Modifier.size(56.dp),
                            )
                        },
                        action = {
                            MochiButton(onClick = onAddPerson) {
                                Text(text = "Add Person", minFontScale = 0.99f)
                            }
                        },
                        modifier = Modifier.padding(top = 64.dp),
                    )
                } else {
                    // Same styling as the Edit List empty states (MochiEmptyState slots).
                    MochiEmptyState(
                        title = if (noMatch) "No Result Found" else "No Persons",
                        icon = {
                            Image(
                                imageVector = IonIcons.PersonCircleOutline,
                                contentDescription = null,
                                colorFilter = ColorFilter.tint(LocalContentColor.current),
                                modifier = Modifier.size(56.dp),
                            )
                        },
                        action = {
                            // Blur-crossfade when switching between empty lists/search states
                            // (Favorite and no-match have no Add button, customs do).
                            MochiBlurCrossfade(selectedList!!.name == "Favorite" || noMatch) { isFavorite ->
                                if (!isFavorite) {
                                    MochiButton(
                                        onClick = {
                                            addMembersListName = selectedList!!.name
                                            addMembersSheet.show()
                                        },
                                    ) {
                                        MochiIonicon("add", size = 18.dp)
                                        Text(text = "Add", minFontScale = 0.99f)
                                    }
                                }
                            }
                        },
                    )
                }
            }
        }
    }

    MochiToastHost(state = shareToast)
    drawerPerson?.let { current ->
        val drawerTransactions = remember(current) {
            TransactionStore.load(context, current.key)
        }
        val drawerNet = drawerTransactions.sumOf { tx ->
            if (tx.type == "Receive") tx.amount else -tx.amount
        }
        val drawerSymbol = current.currency.ifBlank { "₹" }
        ShareDownloadDrawer(
            sheetState = shareSheet,
            downloadMode = homeShareMode,
            person = current,
            transactions = drawerTransactions,
            currencySymbol = drawerSymbol,
            netMinor = drawerNet,
            toastState = shareToast,
        )
        PersonInfoDrawer(
            sheetState = infoSheet,
            person = current,
            transactions = drawerTransactions,
            currencySymbol = drawerSymbol,
            netMinor = drawerNet,
            onPersonUpdated = { updated ->
                drawerPerson = updated
                onPersonUpdated(updated)
            },
            onArchived = { infoSheet.hide() },
            onArchiveUndoToast = { updated -> showArchiveUndoToast(shareToast, context, updated, onPersonUpdated) },
            onUnarchivedToast = { updated -> showRestoredToast(shareToast, updated) },
        )
        SyncDrawer(
            sheetState = peopleSheet,
            person = current,
            onPersonUpdated = { updated ->
                drawerPerson = updated
                onPersonUpdated(updated)
            },
        )
    }

    // Lists drawer (full-screen, like Categories): defaults + customs with
    // hide/show eye and reorder; tap a custom list to edit it.
    BroDueSheet(
        state = listsSheet,
        navigator = listsNav,
        onDismiss = { if (listsNav.canPop) listsNav.popTo(0) },
    ) {
        AutoUnfocusOnPageChange(navigator = listsNav, sheetState = listsSheet)
        MochiNavHost(listsNav) { route ->
        when (route) {
            AddListRoute -> {
                var newList by remember { mutableStateOf("") }
                var selectedIds by remember { mutableStateOf<Set<String>>(emptySet()) }
                val selectablePeople = people.filter { !it.archived }
                val trimmedName = newList.trim()
                val canAddList = newList.isNotBlank() &&
                    trimmedName !in defaultLists.map { it.name } &&
                    trimmedName !in customLists.map { it.name }
                val addColors = if (canAddList) {
                    MochiButtonDefaults.colors(MochiButtonStyle.Filled)
                } else {
                    MochiButtonDefaults.barColors()
                }
                MochiSheetScaffold(
                    header = {
                        MochiSheetHeader(
                            title = "Add List",
                            navigationIcon = {
                                MochiBackButton(onClick = {
                                    listsNav.pop()
                                })
                            },
                            actions = {
                                MochiBarButton(
                                    text = "Add",
                                    onClick = {
                                        val name = newList.trim()
                                        if (name.isEmpty() ||
                                            name in defaultLists.map { it.name } ||
                                            name in customLists.map { it.name }
                                        ) return@MochiBarButton
                                        val memberIds = selectablePeople.filter { it.id in selectedIds }.map { it.id }
                                        customLists = customLists + FilterList(name = name, memberIds = memberIds)
                                        FilterListStore.save(context, customLists)
                                        newList = ""
                                        selectedIds = emptySet()
                                        listsNav.pop()
                                    },
                                    enabled = canAddList,
                                    colors = addColors,
                                    navId = "save",
                                )
                            },
                        )
                    },
                ) {
                    MochiTextField(
                        value = newList,
                        onValueChange = { newList = sanitizeCategoryName(it) },
                        placeholder = "List Name",
                        leading = { MochiIonicon("create") },
                        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
                    )
                    PersonSelectList(
                        people = selectablePeople,
                        selectedIds = selectedIds,
                        onToggle = { person ->
                            selectedIds = if (person.id in selectedIds) selectedIds - person.id else selectedIds + person.id
                        },
                    )
                }
            }
            EditListRoute -> {
                val editingList = customLists.firstOrNull { it.name == editingListName }
                var newList by remember(editingList) { mutableStateOf(editingList?.name ?: "") }
                var selectedIds by remember(editingList) { mutableStateOf(editingList?.memberIds?.toSet() ?: emptySet()) }
                var deleteListDialog by remember { mutableStateOf(false) }
                val selectablePeople = people.filter { !it.archived }
                val oldName = editingList?.name.orEmpty()
                val trimmedName = newList.trim()
                val hasChanges = trimmedName != oldName
                val canEditList = newList.isNotBlank() &&
                    hasChanges &&
                    trimmedName !in defaultLists.map { it.name } &&
                    trimmedName !in customLists.filter { it.name != oldName }.map { it.name }
                val editColors = if (canEditList) {
                    MochiButtonDefaults.colors(MochiButtonStyle.Filled)
                } else {
                    MochiButtonDefaults.barColors()
                }
                MochiSheetScaffold(
                    header = {
                        MochiSheetHeader(
                            title = "Edit List",
                            navigationIcon = {
                                MochiBackButton(onClick = {
                                    listsNav.pop()
                                })
                            },
                            actions = {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    MochiBarIconButton(
                                        onClick = { deleteListDialog = true },
                                        modifier = Modifier.semantics { contentDescription = "Delete List" },
                                        navId = "delete-list",
                                        contentKey = "trash",
                                        colors = MochiButtonDefaults.barColors(),
                                    ) {
                                        MochiIonicon("trash", size = 22.dp, tint = LocalIosPalette.current.red)
                                    }
                                    MochiBarButton(
                                        text = "Save",
                                        onClick = {
                                            val name = newList.trim()
                                            if (name.isEmpty() ||
                                                name in defaultLists.map { it.name } ||
                                                name in customLists.filter { it.name != oldName }.map { it.name }
                                            ) return@MochiBarButton
                                            val memberIds = selectablePeople.filter { it.id in selectedIds }.map { it.id }
                                            customLists = customLists.map { list ->
                                                if (list.name == oldName) list.copy(name = name, memberIds = memberIds) else list
                                            }
                                            listOrder = listOrder.map { if (it == oldName) name else it }
                                            hiddenLists = hiddenLists.map { if (it == oldName) name else it }.toSet()
                                            FilterListStore.save(context, customLists)
                                            FilterListStore.saveOrder(context, listOrder)
                                            FilterListStore.saveHidden(context, hiddenLists.toList())
                                            editingListName = ""
                                            listsNav.pop()
                                        },
                                        enabled = canEditList,
                                        colors = editColors,
                                        navId = "save",
                                    )
                                }
                            },
                        )
                    },
                ) {
                    // Delete confirmation: removing the list leaves people unchanged.
                    MochiDialog(
                        visible = deleteListDialog,
                        onDismissRequest = { deleteListDialog = false },
                        title = "Delete list?",
                        message = "\"$oldName\" will be removed from your lists. This will not affect any person. They will remain unchanged.",
                            colors = MochiDialogDefaults.colors(container = MochiTheme.colorScheme.surfaceContainerLowest, message = MochiTheme.colorScheme.onSurfaceVariant),
                        actions = persistentListOf(
                            MochiDialogAction(
                                label = "Cancel",
                                role = MochiDialogActionRole.Cancel,
                                onClick = { deleteListDialog = false },
                            ),
                            MochiDialogAction(
                                label = "Delete",
                                role = MochiDialogActionRole.Destructive,
                                onClick = {
                                    deleteListDialog = false
                                    customLists = customLists.filterNot { it.name == oldName }
                                    listOrder = listOrder.filterNot { it == oldName }
                                    hiddenLists = hiddenLists - oldName
                                    FilterListStore.save(context, customLists)
                                    FilterListStore.saveOrder(context, listOrder)
                                    FilterListStore.saveHidden(context, hiddenLists.toList())
                                    editingListName = ""
                                    listsNav.pop()
                                },
                            ),
                        ),
                    )
                    MochiTextField(
                        value = newList,
                        onValueChange = { newList = sanitizeCategoryName(it) },
                        placeholder = "List Name",
                        leading = { MochiIonicon("create") },
                        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
                    )
                    PersonSelectList(
                        people = selectablePeople,
                        selectedIds = selectedIds,
                        onToggle = { person ->
                            selectedIds = if (person.id in selectedIds) selectedIds - person.id else selectedIds + person.id
                            // Selection applies instantly; Save below only commits renames.
                            val memberIds = selectablePeople.filter { it.id in selectedIds }.map { it.id }
                            customLists = customLists.map { list ->
                                if (list.name == oldName) list.copy(memberIds = memberIds) else list
                            }
                            FilterListStore.save(context, customLists)
                        },
                    )
                }
            }
            else -> {
                val reorderState = rememberMochiReorderState { from, to ->
                    val reordered = allLists.toMutableList().apply { add(to, removeAt(from)) }
                    val order = reordered.map { it.name }
                    listOrder = order
                    FilterListStore.saveOrder(context, order)
                }
                MochiSheetScaffold(
                    header = {
                        MochiSheetHeader(
                            title = "Lists",
                            navigationIcon = {
                                MochiBarIconButton(
                                    onClick = { listsSheet.hide() },
                                    modifier = Modifier.semantics { contentDescription = "Close" },
                                    navId = "mochi.back",
                                    contentKey = "close",
                                ) {
                                    MochiIonicon("close")
                                }
                            },
                            actions = {
                                MochiBarIconButton(
                                    onClick = { listsNav.pushOnce(AddListRoute) },
                                    enabled = true,
                                    modifier = Modifier.semantics { contentDescription = "Add List" },
                                    navId = "add-list",
                                    contentKey = "add",
                                ) {
                                    MochiIonicon("add", size = 22.dp)
                                }
                            },
                        )
                    },
                ) {
                    MochiListCard(showDividers = !reorderState.isDragging) {
                        allLists.forEachIndexed { index, list ->
                            val isCustom = customLists.any { it.name == list.name }
                            MochiListRow(
                                title = list.name,
                                modifier = Modifier.mochiReorderable(
                                    state = reorderState,
                                    key = list.name,
                                    index = index,
                                    liftedColor = MochiTheme.colorScheme.surfaceContainer,
                                ),
                                onClick = if (isCustom) {
                                    {
                                        editingListName = list.name
                                        listsNav.pushOnce(EditListRoute)
                                    }
                                } else null,
                                enabled = isCustom,

                                trailing = {
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        val hidden = list.name in hiddenLists
                                        // "All" cannot be hidden: no eye button for it.
                                        if (list.name != "All") {
                                        MochiIconButton(
                                            onClick = {
                                                val name = list.name
                                                hiddenLists = if (name in hiddenLists) {
                                                    hiddenLists - name
                                                } else {
                                                    hiddenLists + name
                                                }
                                                FilterListStore.saveHidden(context, hiddenLists.toList())
                                            },
                                            modifier = Modifier.semantics {
                                                contentDescription = if (hidden) "Unhide ${list.name}" else "Hide ${list.name}"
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
                                        }
                                        MochiIonicon("reorder-two", size = 20.dp, contentDescription = "Drag to reorder")
                                    }
                                },
                            )
                        }
                    }
                }
            }
        }
        }
    }

    // Add-persons drawer (from the empty-list Add button): like Edit List without
    // the name field; persons apply as they are picked, OK closes.
    BroDueSheet(state = addMembersSheet) {
        AutoUnfocusOnPageChange(sheetState = addMembersSheet)
        val targetList = customLists.firstOrNull { it.name == addMembersListName }
        var addSelectedIds by remember(addMembersListName, targetList?.memberIds) {
            mutableStateOf(targetList?.memberIds?.toSet() ?: emptySet())
        }
        val selectablePeople = people.filter { !it.archived }
        MochiSheetScaffold(
            header = {
                MochiSheetHeader(
                    title = "Add Persons",
                    navigationIcon = {
                        MochiBarIconButton(
                            onClick = { addMembersSheet.hide() },
                            modifier = Modifier.semantics { contentDescription = "Close" },
                            navId = "mochi.back",
                            contentKey = "close",
                        ) {
                            MochiIonicon("close")
                        }
                    },
                    actions = {
                        // OK: same accent checkmark button as the graph/archive headers.
                        MochiBarIconButton(
                            onClick = { addMembersSheet.hide() },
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
            PersonSelectList(
                people = selectablePeople,
                selectedIds = addSelectedIds,
                onToggle = { person ->
                    addSelectedIds = if (person.id in addSelectedIds) addSelectedIds - person.id else addSelectedIds + person.id
                    val memberIds = selectablePeople.filter { it.id in addSelectedIds }.map { it.id }
                    customLists = customLists.map { list ->
                        if (list.name == addMembersListName) list.copy(memberIds = memberIds) else list
                    }
                    FilterListStore.save(context, customLists)
                },
            )
        }
    }

    // Archive confirmation (plain tap): flag only, nothing deleted.
    archiveConfirmPerson?.let { target ->
        MochiDialog(
            visible = true,
            onDismissRequest = { archiveConfirmPerson = null },
            title = "Archive \"${target.name}\"?",
            message = "\"${target.name}\" will be moved to Archived and hidden from Home. Nothing will be deleted. All entries and data remain unchanged, and you can restore this person anytime from the Archived drawer in Logs.",
                colors = MochiDialogDefaults.colors(container = MochiTheme.colorScheme.surfaceContainerLowest, message = MochiTheme.colorScheme.onSurfaceVariant),
            actions = persistentListOf(
                MochiDialogAction(
                    label = "Cancel",
                    role = MochiDialogActionRole.Cancel,
                    onClick = { archiveConfirmPerson = null },
                ),
                MochiDialogAction(
                    label = "Archive",
                    role = MochiDialogActionRole.Destructive,
                    onClick = {
                        archiveConfirmPerson = null
                        val updated = target.copy(archived = true)
                        PersonStore.save(context, PersonStore.load(context).map { if (it.id == target.id) updated else it })
                        onPersonUpdated(updated)
                        showArchiveUndoToast(shareToast, context, updated, onPersonUpdated)
                    },
                ),
            ),
        )
    }
}
@Composable
private fun HomePersonRow(
    person: Person,
    rootRoute: String?,
    isHomeTabSelected: Boolean,
    peopleRefreshKey: Int,
    onAction: (Int) -> Unit,
    isFirst: Boolean = false,
    onClick: () -> Unit,
) {
    val context = LocalContext.current
    val palette = LocalIosPalette.current
                        // Net balance for this person, shown on the right in its accent color.
                        // Loaded freshly on every recomposition; the displayed value flips to it
                        // once Home lands again (root route back to "home") or when the balance
                        // itself changes (e.g. pull-to-refresh), rolling the digits then.
                        val personTxs = TransactionStore.load(context, person.key)
                        val actualBalance = personTxs.sumOf { tx ->
                            if (tx.type == "Receive") tx.amount else -tx.amount
                        }
                        val unseenCount = if (person.syncEnabled) {
                            val seenAt = SeenStore.load(context, person.key)
                            val seenIds = SeenStore.loadIds(context, person.key)
                            val uid = AuthManager.currentAccount()?.uid
                            personTxs.count { it.isUnseenBy(uid, seenAt, seenIds) }
                        } else {
                            0
                        }
                        var displayedBalance by remember(person.key) {
                            mutableStateOf(actualBalance)
                        }
                        LaunchedEffect(rootRoute, isHomeTabSelected, peopleRefreshKey, actualBalance) {
                            if (rootRoute == "home" && isHomeTabSelected) displayedBalance = actualBalance
                        }
                        val symbol = person.currency.ifBlank { "₹" }
                        // Frozen temp copies: same faded strength, but the
                        // red/green meaning stays correct (positive green,
                        // negative red, faded in both cases).
                        val balanceColor = when {
                            displayedBalance > 0 -> if (person.frozen) palette.green.copy(alpha = 0.6f) else palette.green
                            displayedBalance < 0 -> if (person.frozen) palette.red.copy(alpha = 0.6f) else palette.red
                            else -> MochiTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        }
                        val animatedBalanceColor by animateColorAsState(
                            targetValue = balanceColor,
                            animationSpec = MochiSprings.snappy(450),
                            label = "homeBalanceColor",
                        )
                        // Two-letter initials, but only when the name has two words (max two).
                        val initials = avatarInitials(person.effectiveDisplayName)
                        // Long-press menu: Call / Share / Download / Info / Archive.
                        MochiContextMenu(
                            items = persistentListOf(
                                MochiItem(
                                    label = "Call",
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
                                    divider = true,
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
                                    label = "Info",
                                    icon = { tint ->
                                        Image(
                                            imageVector = IonIcons.InformationCircleOutline,
                                            contentDescription = null,
                                            colorFilter = ColorFilter.tint(tint),
                                            modifier = Modifier.size(22.dp),
                                        )
                                    },
                                ),
                                MochiItem(
                                    label = "Archive",
                                    destructive = true,
                                    divider = true,
                                    icon = { tint ->
                                        Image(
                                            imageVector = IonIcons.ArchiveOutline,
                                            contentDescription = null,
                                            colorFilter = ColorFilter.tint(tint),
                                            modifier = Modifier.size(22.dp),
                                        )
                                    },
                                ),
                            ).let { base ->
                                // Synced persons cannot be archived: People (the
                                // sync drawer) takes Archive's place instead.
                                if (person.syncEnabled) {
                                    (base.subList(0, 4) + MochiItem(
                                        label = "Members",
                                        divider = true,
                                        icon = { tint ->
                                            Image(
                                                imageVector = IonIcons.PeopleOutline,
                                                contentDescription = null,
                                                colorFilter = ColorFilter.tint(tint),
                                                modifier = Modifier.size(22.dp),
                                            )
                                        },
                                    )).toImmutableList()
                                } else {
                                    base
                                }
                            },
                            onItemClick = { index -> onAction(index) },
                            // Invisible 1dp accessory: mochi only places the menu above the
                            // lifted card when there is no accessory. With one present it
                            // instead uplifts the card and shows the menu below it when
                            // there is no space underneath, while keeping the smooth
                            // fade-back into place on outside-tap dismiss.
                            accessory = { Spacer(Modifier.size(1.dp)) },
                        ) {
                        // First row only: 0.2dp vertical padding changes its anchor-height
                        // fraction, moving its menu placement off the sub-pixel clamp
                        // that made the panel scrollable with rubber effect.
                        Box(Modifier.then(if (isFirst) Modifier.padding(vertical = 0.2.dp) else Modifier)) {
                        PersonRowContent(
                            person = person,
                            displayedBalance = displayedBalance,
                            balanceColor = animatedBalanceColor,
                            initials = initials,
                            unseenCount = unseenCount,
                            onClick = onClick,
                        )
                        }
                        }
}


@Composable
private fun PersonRowContent(
    person: Person,
    displayedBalance: Long,
    balanceColor: Color,
    initials: String,
    unseenCount: Int = 0,
    onClick: () -> Unit,
) {
    val symbol = person.currency.ifBlank { "₹" }
    // Own card background: matches the host list card in normal state (invisible),
    // and travels with the row when the context menu lifts it. Inset 1dp top/bottom
    // so the list dividers at the row boundaries stay visible while the lifted
    // clone lands back into place instead of being covered by it.
    Box {
        Box(
            Modifier
                .matchParentSize()
                .padding(vertical = 1.dp)
                .background(
                    MochiDefaults.groupedContainer(),
                    MochiRoundedRectangle(MochiListDefaults.SectionCorner),
                ),
        )
    MochiListRow(
        title = "",
        // No grey press overlay when long-pressing for the context menu.
        colors = MochiListDefaults.colors(highlight = androidx.compose.ui.graphics.Color.Transparent),
        titleTrailing = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = person.effectiveDisplayName,
                    // Halve the avatar-to-name gap (15dp leading gap + 8dp trailing spacer).
                    modifier = Modifier.offset(x = (-11.5).dp),
                    style = MochiTheme.textStyles.bodyLarge.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        lineHeight = 24.sp,
                    ),
                    // Favorites get a very subtle gold tint on their name.
                    // Frozen temp copies are faded — a starred temp person
                    // keeps the gold tint, just faded with everything else.
                    color = when {
                        person.frozen && person.favorite -> {
                            if (MochiTheme.colorScheme.isDark) Color(0xFFE8B93C).copy(alpha = 0.48f) else Color(0xFF8A6D00).copy(alpha = 0.51f)
                        }
                        person.frozen -> MochiTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        person.favorite -> {
                            if (MochiTheme.colorScheme.isDark) Color(0xFFE8B93C).copy(alpha = 0.8f) else Color(0xFF8A6D00).copy(alpha = 0.85f)
                        }
                        else -> MochiTheme.colorScheme.onSurface
                    },
                    maxLines = 1,
                )
                if (person.syncEnabled || person.frozen) {
                    Spacer(Modifier.width(6.dp))
                    Image(
                        imageVector = if (person.frozen) IonIcons.CloudOfflineOutline else IonIcons.CloudOutline,
                        contentDescription = if (person.frozen) "Detached copy" else "Synced",
                        colorFilter = ColorFilter.tint(
                            if (person.frozen) {
                                MochiTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            } else {
                                MochiTheme.colorScheme.onSurfaceVariant
                            },
                        ),
                        modifier = Modifier.size(17.dp),
                    )
                }
            }
        },
        onClick = onClick,
        trailing = {
            MochiCounterText(
                value = displayedBalance,
                style = MochiTheme.textStyles.subhead.copy(fontWeight = FontWeight.Bold),
                color = balanceColor,
                format = { minor ->
                    val absText = formatAmountInput(
                        minorUnitsToAmount(kotlin.math.abs(minor)),
                    )
                    if (minor < 0) "-$symbol$absText" else "$symbol$absText"
                },
            )
        },
        leadingStyle = MochiListLeadingStyle.Tile,
        leadingSize = 40.dp,
        leading = {
            MochiBadgedBox(
                badge = unseenCount.takeIf { it > 0 }?.let { if (it > 99) "99+" else it.toString() },
            ) {
                // Frozen temp copies: avatar faded like the name/icon/amount.
                Box(modifier = if (person.frozen) Modifier.alpha(0.6f) else Modifier) {
                    MochiAvatar(
                        initials = initials,
                        size = 40.dp,
                    )
                    if (person.showsOwnerPhoto) {
                        AsyncImage(
                            model = person.ownerPhotoUrl,
                            contentDescription = person.effectiveDisplayName,
                            contentScale = androidx.compose.ui.layout.ContentScale.Crop,
                            modifier = Modifier.size(40.dp).clip(androidx.compose.foundation.shape.CircleShape),
                        )
                    }
                }
            }
        },
    )
    }
}

