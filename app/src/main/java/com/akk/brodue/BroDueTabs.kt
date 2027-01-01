// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue

import com.akk.brodue.common.AutoUnfocusOnPageChange
import com.akk.brodue.common.SearchAutoFocusScript
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import com.akk.brodue.common.BroDueSheet
import com.akk.brodue.common.JoinPage
import com.akk.brodue.common.pushOnce
import com.akk.brodue.common.formatMobile
import com.akk.brodue.icons.perm_contact_calendar
import android.content.Intent
import android.provider.ContactsContract
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.withFrameNanos
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.focus.FocusRequester
import android.content.Context
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import com.akk.brodue.auth.AuthManager
import com.akk.brodue.common.MobileNumberField
import com.akk.brodue.data.sync.SyncManager
import com.akk.brodue.data.CurrencyStore
import com.akk.brodue.data.PersonStore
import com.akk.brodue.icons.ionicons.IonIcons
import com.akk.brodue.model.Person
import com.akk.brodue.pages.home.HomePage
import com.akk.brodue.pages.logs.LogsPage
import com.akk.brodue.pages.currencyItem
import kotlinx.collections.immutable.persistentListOf
import ui.feice.mochi.basic.MochiBarButton
import ui.feice.mochi.basic.MochiButton
import ui.feice.mochi.basic.Text
import ui.feice.mochi.basic.MochiAlign
import ui.feice.mochi.basic.MochiBarIconButton
import ui.feice.mochi.basic.MochiButtonDefaults
import ui.feice.mochi.basic.MochiButtonStyle
import ui.feice.mochi.basic.MochiDropdown
import ui.feice.mochi.basic.MochiDropdownDefaults
import ui.feice.mochi.basic.MochiItem
import ui.feice.mochi.basic.MochiOpenMode
import ui.feice.mochi.basic.MochiSheet
import ui.feice.mochi.basic.MochiSheetContent
import ui.feice.mochi.basic.MochiSheetHeader
import ui.feice.mochi.basic.MochiTabBar
import ui.feice.mochi.basic.MochiTabBarSearch
import ui.feice.mochi.basic.MochiTabItem
import ui.feice.mochi.basic.MochiTextField
import ui.feice.mochi.basic.rememberMochiSheetState
import ui.feice.mochi.effect.content.MochiBlurText
import ui.feice.mochi.effect.glass.mochiBackdropSource
import ui.feice.mochi.effect.glass.rememberMochiBarBackdrop
import ui.feice.mochi.icons.MochiIconStyle
import ui.feice.mochi.icons.MochiIonicon
import ui.feice.mochi.list.MochiListCard
import ui.feice.mochi.list.MochiListRow
import ui.feice.mochi.navigation.LocalMochiBottomBarInset
import ui.feice.mochi.navigation.MochiNavHost
import ui.feice.mochi.navigation.rememberMochiNavigator
import ui.feice.mochi.theme.LocalContentColor
import ui.feice.mochi.theme.MochiDefaults
import ui.feice.mochi.theme.MochiTheme

private val TabBarInset = 104.dp

private const val AddPersonRoute = "add-person"
private const val JoinRoute = "join-group"

private val currencyOptions = persistentListOf(
    "Rupee", "Dollar", "Euro", "Pound", "Yen/Yuan", "Ruble", "Won", "Lira", "Peso", "Dong",
)

private val currencySymbols = listOf("₹", "$", "€", "£", "¥", "₽", "₩", "₺", "₱", "₫")

private val nameWhitespace = Regex("\\s+")

private fun sanitizeName(input: String): String =
    input.replace(nameWhitespace, " ").trimStart().take(30)

@Composable
fun BroDueTabs(
    onPersonClick: (Person) -> Unit,
    modifier: Modifier = Modifier,
    peopleRefreshKey: Int = 0,
    onPersonUpdated: (Person) -> Unit = {},
) {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var searching by rememberSaveable { mutableStateOf(false) }
    var query by rememberSaveable { mutableStateOf("") }
    val context = LocalContext.current
    var people by remember { mutableStateOf(PersonStore.load(context)) }
    // Reload after a person is edited on their page, so Home/Logs show the update.
    LaunchedEffect(peopleRefreshKey) {
        if (peopleRefreshKey > 0) people = PersonStore.load(context)
    }
    // After (re)install + sign-in, restore this account's synced persons from
    // the server into the local stores so they reappear on Home automatically.
    var accountUid by remember { mutableStateOf(AuthManager.currentAccount()?.uid) }
    DisposableEffect(Unit) {
        val removeListener = AuthManager.addAuthStateListener { accountUid = it?.uid }
        onDispose { removeListener() }
    }
    LaunchedEffect(accountUid) {
        // Sign-out freezes synced persons locally; reload so Home shows the
        // temp copies right away instead of the stale synced state.
        people = PersonStore.load(context)
        if (accountUid == null) return@LaunchedEffect
        if (SyncManager.restoreSyncedPersons(context) == SyncManager.RestoreOutcome.CHANGED) {
            people = PersonStore.load(context)
        }
    }
    var name by rememberSaveable { mutableStateOf("") }
    var mobile by rememberSaveable { mutableStateOf("") }
    val defaultCurrencyIndex = CurrencyStore.load(context).coerceIn(0, currencyOptions.lastIndex)
    var currencyIndex by rememberSaveable { mutableStateOf(defaultCurrencyIndex) }
    var currencyExpanded by remember { mutableStateOf(false) }
    val currencyItems = remember {
        persistentListOf(
            currencyItem("Rupee", "₹"),
            currencyItem("Dollar", "$"),
            currencyItem("Euro", "€"),
            currencyItem("Pound", "£"),
            currencyItem("Yen/Yuan", "¥"),
            currencyItem("Ruble", "₽"),
            currencyItem("Won", "₩"),
            currencyItem("Lira", "₺"),
            currencyItem("Peso", "₱"),
            currencyItem("Dong", "₫"),
        )
    }

    val sheet = rememberMochiSheetState()
    val addPersonNav = rememberMochiNavigator(AddPersonRoute)
    val mobileFocus = remember { FocusRequester() }

    // Contacts button: system contact picker (no contacts permission needed),
    // fills the Add Person name/mobile fields from the picked contact.
    val contactPicker = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val uri = result.data?.data ?: return@rememberLauncherForActivityResult
        try {
            context.contentResolver.query(
                uri,
                arrayOf(
                    ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
                    ContactsContract.CommonDataKinds.Phone.NUMBER,
                ),
                null,
                null,
                null,
            )?.use { cursor ->
                if (cursor.moveToFirst()) {
                    val pickedName = cursor.getString(0)?.trim().orEmpty()
                    val pickedNumber = cursor.getString(1)?.trim().orEmpty()
                    if (pickedName.isNotBlank()) name = sanitizeName(pickedName)
                    if (pickedNumber.isNotBlank()) mobile = formatMobile(pickedNumber)
                }
            }
        } catch (_: Exception) {
            // Picker read failed; leave the fields untouched.
        }
    }
    fun launchContactPicker() {
        try {
            contactPicker.launch(Intent(Intent.ACTION_PICK, ContactsContract.CommonDataKinds.Phone.CONTENT_URI))
        } catch (_: Exception) {
            Toast.makeText(context, "No contacts app found", Toast.LENGTH_SHORT).show()
        }
    }


    val items = remember {
        persistentListOf(
            MochiTabItem(
                label = "Home",
                selectedIcon = { tint -> MochiIonicon("home", tint = tint, style = MochiIconStyle.Filled) },
            ) { tint -> MochiIonicon("home-outline", tint = tint) },
            MochiTabItem(
                label = "Logs",
                selectedIcon = { tint -> MochiIonicon("file-tray-full", tint = tint, style = MochiIconStyle.Filled) },
            ) { tint -> MochiIonicon("file-tray-full-outline", tint = tint) },
        )
    }

    // Custom switcher shell (keeps the tab-bar search pill, which MochiTabScaffold has no slot for);
    // the page slide itself is AnimatedContent's shared-element-free slide/fade.
    // Its tab bar gets a real backdrop like the demo: the pages container is recorded.
    // The backdrop stays applied even while a person page covers Home, so opening a person
    // doesn't switch the tab bar (or its search pill) to the solid fallback color.
    val tabBackdrop = rememberMochiBarBackdrop(MochiDefaults.groupedBackground())
    // Search auto-focus: opening any page/drawer hides the keyboard (focus kept).
    val rootRouteNow = ui.feice.mochi.navigation.MochiNavigator.current?.current
    SearchAutoFocusScript(
        searching = searching,
        rootRoute = rootRouteNow,
        sheetStates = listOf(sheet),
    )
    // Always-present gated keyboard controller: while searching, hide() from the
    // title scaffold's scroll-drag dismissal is swallowed; toggling search must
    // not rebuild the pages subtree (which blinked the tab bar glass).
    val realKeyboard = LocalSoftwareKeyboardController.current
    val gatedKeyboard = remember(realKeyboard) {
        com.akk.brodue.common.GatedKeyboardController(realKeyboard)
    }
    // Non-adaptive bar glass, remembered once: the theme bar material samples
    // the background and shifts color with it (visible in search); pin it fixed.
    val barMaterials = MochiTheme.materials
    val tabBarMaterial = remember(barMaterials.bar) { barMaterials.bar?.copy(adaptive = false) }
    // The tab bar (and its search bar) only lift with the keyboard when the
    // keyboard belongs to the search bar itself (search active); keyboards for
    // other fields (amount/note/name in sheets) leave the bar at the bottom.
    BoxWithConstraints(
        modifier.fillMaxSize()
            .then(if (searching) Modifier.imePadding() else Modifier)
            .clipToBounds(),
    ) {
        // While searching, absorb keyboard hide() calls (the title scaffold hides
        // the keyboard on scroll drag): scrolling must not dismiss the keyboard.
        @Composable
        fun PagesBox() {
            Box(
                // Page background behind the sliding pages, so the uncovered
                // strip during the transition matches the pages exactly.
                modifier = Modifier.fillMaxSize()
                    .background(MochiDefaults.groupedBackground())
                    .mochiBackdropSource(tabBackdrop),
            ) {
                CompositionLocalProvider(LocalMochiBottomBarInset provides TabBarInset) {
                    AnimatedContent(
                        targetState = selectedTab,
                        modifier = Modifier.fillMaxSize(),
                        transitionSpec = {
                            // Direction-aware slide: forward tabs enter from the
                            // right, backward tabs from the left.
                            val direction = if (targetState > initialState) 1 else -1
                            (slideInHorizontally(
                                animationSpec = tween(350),
                                initialOffsetX = { it * direction },
                            ) + fadeIn(animationSpec = tween(200))) togetherWith
                                (slideOutHorizontally(
                                    animationSpec = tween(350),
                                    targetOffsetX = { -it * direction },
                                ) + fadeOut(animationSpec = tween(200)))
                        },
                        label = "homeLogsSlide",
                    ) { tab ->
                        when (tab) {
                            0 -> HomePage(
                                people = people,
                                isHomeTabSelected = tab == 0,
                                onPersonUpdated = onPersonUpdated,
                                onPeopleReload = { people = PersonStore.load(context) },
                                peopleRefreshKey = peopleRefreshKey,
                                searchQuery = query,
                                searchActive = searching,
                                onAddPerson = {
                                    currencyIndex = CurrencyStore.load(context).coerceIn(0, currencyOptions.lastIndex)
                                    sheet.show()
                                },
                                onPersonClick = onPersonClick,
                            )

                            else -> LogsPage(people = people, onPersonClick = onPersonClick, onPersonUpdated = onPersonUpdated, isLogsTabSelected = tab == 1, searchQuery = query, searchActive = searching)
                        }
                    }
                }
            }
        }
        CompositionLocalProvider(LocalSoftwareKeyboardController provides gatedKeyboard) {
            PagesBox()
        }
        MochiTabBar(
            selectedIndex = selectedTab,
            onSelect = { selectedTab = it },
            items = items,
            material = tabBarMaterial,
            backdrop = tabBackdrop,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 24.dp, vertical = 12.dp),
            search = MochiTabBarSearch(
                active = searching,
                onActiveChange = { active ->
                    searching = active
                    // Closing search resets it (query cleared, full lists back).
                    if (!active) query = ""
                },
                query = query,
                onQueryChange = { query = it },
                placeholder = "Search",
            ),
        )
    }

    BroDueSheet(
        state = sheet,
        navigator = addPersonNav,
        onDismiss = { if (addPersonNav.canPop) addPersonNav.popTo(0) },
    ) {
        AutoUnfocusOnPageChange(navigator = addPersonNav, sheetState = sheet)
        MochiNavHost(addPersonNav) { route ->
        when (route) {
            JoinRoute -> {
                JoinPage(
                    onBack = { addPersonNav.pop() },
                    onJoined = { joined ->
                        people = people.filter { it.id != joined.id } + joined
                        sheet.hide()
                        onPersonClick(joined)
                    },
                )
            }
            else -> {
        // NavHost pages stack their children, so the page lays itself out
        // in a Column like the sheet content did before the nav host.
        Column(Modifier.fillMaxSize()) {
        // Remount Save once after the first frame: mochi's button text autosizes
        // to fit its first (cold, capped) intrinsic measure, which otherwise
        // sticks as a shrunk label when the drawer is first opened.
        var saveMountTick by remember { mutableIntStateOf(0) }
        LaunchedEffect(Unit) {
            withFrameNanos { }
            saveMountTick = 1
        }
        MochiSheetHeader(
            title = "Add Person",
            navigationIcon = {
                MochiBarIconButton(
                    onClick = { sheet.hide() },
                    modifier = Modifier.semantics { contentDescription = "Close" },
                    navId = "mochi.back",
                    contentKey = "close",
                ) {
                    MochiIonicon("close")
                }
            },
            actions = {
                // Active (name entered): accent-filled like the other Save buttons.
                val saveColors = if (name.isNotBlank()) {
                    MochiButtonDefaults.colors(MochiButtonStyle.Filled)
                } else {
                    MochiButtonDefaults.barColors()
                }
                key(saveMountTick) {
                MochiBarButton(
                    text = "Save",
                    colors = saveColors,
                    onClick = {
                        people = people + Person(name.trim(), mobile.trim(), currencySymbols[currencyIndex], id = java.util.UUID.randomUUID().toString())
                        PersonStore.save(context, people)
                        name = ""
                        mobile = ""
                        currencyIndex = CurrencyStore.load(context).coerceIn(0, currencyOptions.lastIndex)
                        sheet.hide()
                    },
                    enabled = name.isNotBlank(),
                    navId = "done",
                )
                }
            },
        )
        MochiSheetContent {
            MochiTextField(
                value = name,
                onValueChange = { name = sanitizeName(it) },
                placeholder = "Name",
                leading = { MochiIonicon("person", style = MochiIconStyle.Filled) },
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    imeAction = ImeAction.Next,
                ),
                keyboardActions = KeyboardActions(onNext = { mobileFocus.requestFocus() }),
            )
            MobileNumberField(
                value = mobile,
                onValueChange = { mobile = it },
                focusRequester = mobileFocus,
            )
            // Same card background as the Edit Person currency row in the info drawer.
            MochiListCard {
                MochiListRow(
                    title = "Currency",
                trailing = {
                    MochiDropdown(
                        expanded = currencyExpanded,
                        onExpandedChange = { currencyExpanded = it },
                        items = currencyItems,
                        onItemClick = { currencyIndex = it },
                        selectedIndex = currencyIndex,
                        colors = MochiDropdownDefaults.dropdownColors(
                            buttonColor = MochiDefaults.fill(),
                            buttonContentColor = MochiTheme.colorScheme.onSurface,
                        ),
                        behavior = MochiDropdownDefaults.behavior(
                            openMode = MochiOpenMode.Cover,
                            align = MochiAlign.End,
                            liquidCover = true,
                        ),
                        buttonMinHeight = 34.dp,
                        buttonPadding = PaddingValues(start = 12.dp, end = 10.dp),
                    ) {
                        MochiBlurText(
                            currencySymbols[currencyIndex],
                            color = MochiTheme.colorScheme.onSurface,
                            style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.SemiBold),
                            minFontScale = 0.99f,
                        )
                        Spacer(Modifier.width(8.dp))
                        MochiBlurText(
                            currencyItems[currencyIndex].label,
                            style = MochiTheme.textStyles.body,
                            maxLines = 1,
                            minFontScale = 0.99f,
                        )
                        Spacer(Modifier.width(6.dp))
                        MochiIonicon("chevron-expand", size = 13.dp)
                    }
                },
                )
            }
        }
        // Bottom actions: Contacts fills the fields above from the contact
        // book; Join opens the join-a-group page. Save in the header above
        // still works exactly as before.
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(bottom = 16.dp)
                .navigationBarsPadding(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            MochiButton(
                onClick = { launchContactPicker() },
                colors = MochiButtonDefaults.colors(MochiButtonStyle.Tonal),
                modifier = Modifier.weight(1f),
            ) {
                Image(
                    imageVector = perm_contact_calendar,
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(LocalContentColor.current),
                    modifier = Modifier.size(22.dp),
                )
                Text(
                    text = "Contacts",
                    style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.Bold),
                    minFontScale = 0.99f,
                )
            }
            MochiButton(
                onClick = { addPersonNav.pushOnce(JoinRoute) },
                colors = MochiButtonDefaults.colors(MochiButtonStyle.Tonal),
                modifier = Modifier.weight(1f),
            ) {
                Image(
                    imageVector = IonIcons.LinkOutline,
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(LocalContentColor.current),
                    modifier = Modifier.size(22.dp),
                )
                Text(
                    text = "Join",
                    style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.Bold),
                    minFontScale = 0.99f,
                )
            }
        }
        }
            }
        }
        }
    }
}