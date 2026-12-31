// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.pages

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.content.FileProvider
import java.io.File
import java.io.IOException
import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.ui.zIndex
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.akk.brodue.BuildConfig
import com.akk.brodue.common.ChangelogImageCache
import com.akk.brodue.common.loadCachedBitmap
import androidx.compose.ui.graphics.painter.BitmapPainter
import com.akk.brodue.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import ui.feice.mochi.effect.content.MochiRoomAxis
import ui.feice.mochi.effect.content.MochiRoomVisibility
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.geometry.Offset
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.layout.positionInWindow
import kotlin.math.abs
import ui.feice.mochi.effect.content.MochiCounterText
import ui.feice.mochi.ios.LocalIosPalette
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.akk.brodue.data.AppearanceStore
import com.akk.brodue.auth.AuthManager
import com.akk.brodue.auth.GoogleSignInButton
import com.akk.brodue.auth.rememberAccount
import com.akk.brodue.common.BetaDialog
import com.akk.brodue.common.RestoreChoiceDialog
import com.akk.brodue.common.InfoPopoverButton
import com.akk.brodue.common.fetchLatestRelease
import com.akk.brodue.common.isNewerVersion
import androidx.compose.runtime.rememberCoroutineScope
import com.akk.brodue.common.AutoUnfocusOnPageChange
import com.akk.brodue.common.BroDueSheet
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.foundation.layout.navigationBarsPadding
import ui.feice.mochi.theme.LocalContentColor
import androidx.activity.result.contract.ActivityResultContracts
import com.akk.brodue.data.BackupStore
import com.akk.brodue.icons.ionicons.IonIcons
import ui.feice.mochi.basic.MochiButton
import ui.feice.mochi.basic.MochiBarIconButton
import ui.feice.mochi.basic.MochiButtonDefaults
import ui.feice.mochi.basic.MochiButtonStyle
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import ui.feice.mochi.list.MochiListCard
import ui.feice.mochi.basic.MochiSheetHeader
import androidx.compose.foundation.layout.height
import ui.feice.mochi.basic.MochiSheetScaffold
import ui.feice.mochi.basic.MochiLazySheetScaffold
import ui.feice.mochi.basic.MochiTabRow
import ui.feice.mochi.effect.content.MochiBlurCrossfade
import ui.feice.mochi.list.mochiListSection
import ui.feice.mochi.list.rows
import ui.feice.mochi.basic.MochiToastHost
import ui.feice.mochi.basic.rememberMochiSheetState
import ui.feice.mochi.basic.rememberMochiToastState
import ui.feice.mochi.navigation.MochiBackButton
import java.net.HttpURLConnection
import java.net.URL
import java.text.DateFormat
import java.util.Date
import java.util.Locale
import com.akk.brodue.data.CurrencyStore
import com.akk.brodue.data.PersonStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import com.akk.brodue.icons.material.LensBlur
import com.akk.brodue.icons.material.Palette
import com.akk.brodue.icons.material.SwipeLeft
import com.akk.brodue.icons.material.RotateAuto
import com.akk.brodue.icons.material.TopPanelClose
import com.akk.brodue.icons.material.WaterDrop
import androidx.compose.ui.graphics.vector.ImageVector
import com.akk.brodue.theme.ThemeSetting
import kotlinx.collections.immutable.persistentListOf
import ui.feice.mochi.basic.MochiAlign
import ui.feice.mochi.basic.MochiDropdown
import ui.feice.mochi.basic.MochiDropdownDefaults
import ui.feice.mochi.basic.MochiDialog
import ui.feice.mochi.basic.MochiDialogAction
import ui.feice.mochi.basic.MochiDialogActionRole
import ui.feice.mochi.basic.MochiDialogDefaults
import ui.feice.mochi.basic.MochiEmptyState
import ui.feice.mochi.basic.MochiActivityIndicator
import ui.feice.mochi.basic.MochiItem
import ui.feice.mochi.basic.MochiLightbox
import ui.feice.mochi.basic.mochiLightboxSource
import ui.feice.mochi.basic.rememberMochiLightboxState
import ui.feice.mochi.basic.MochiOpenMode
import ui.feice.mochi.basic.MochiTrigger
import ui.feice.mochi.basic.MochiSearchToolbar
import ui.feice.mochi.effect.glass.LocalMochiBackdrop
import ui.feice.mochi.basic.MochiSelectFrame
import ui.feice.mochi.basic.MochiSelectionCheck
import ui.feice.mochi.basic.MochiSwitch
import ui.feice.mochi.basic.Text
import ui.feice.mochi.effect.content.MochiBlurText
import ui.feice.mochi.icons.MochiIconStyle
import ui.feice.mochi.icons.MochiIonicon
import ui.feice.mochi.list.MochiListDefaults
import ui.feice.mochi.list.MochiListLeadingStyle
import ui.feice.mochi.list.MochiListRow
import ui.feice.mochi.list.mochiListDivider
import ui.feice.mochi.list.MochiListSection
import ui.feice.mochi.navigation.MochiBackButton
import ui.feice.mochi.navigation.MochiLazyCompactTitleScaffold
import ui.feice.mochi.shape.MochiRoundedRectangle
import ui.feice.mochi.theme.MochiDefaults
import ui.feice.mochi.theme.MochiTheme
import ui.feice.mochi.theme.MochiTopBarStyle
import ui.feice.mochi.theme.emphasized

fun currencyItem(label: String, symbol: String): MochiItem = MochiItem(
    label = label,
    icon = { tint ->
                Text(
            symbol,
            color = tint,
            style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.SemiBold),
        )
    },
)

// Settings Version row check latch: process-lifetime (not saved), fully
// independent of the launch/cache update checks. First tap in a run always
// performs a real check; later taps repeat the result without rechecking.
private var settingsVersionCheckedThisRun = false
private var settingsVersionFoundThisRun = false

// A settings row that wraps automatically: the control sits next to the title
// while it fits, and moves to its own line underneath when it would overlap.
// Decided from measured widths: title intrinsic width + gap + control intrinsic
// width vs the row's available width.
@Composable
private fun AutoWrapRow(
    title: String,
    subtitle: String? = null,
    leadingIcon: (@Composable () -> Unit)? = null,
    infoDescription: String? = null,
    control: @Composable () -> Unit,
) {
    val density = LocalDensity.current
    val textMeasurer = rememberTextMeasurer()
    val bodyStyle = MochiTheme.textStyles.body
    val titleWidthPx = remember(title, bodyStyle, density) {
        textMeasurer.measure(title, bodyStyle, maxLines = 1).size.width
    }
    val leadingPx = if (leadingIcon != null) {
        with(density) { (MochiListDefaults.LeadingSize + MochiListDefaults.LeadingGap).roundToPx() }
    } else {
        0
    }
    val rowPaddingPx = with(density) { (MochiListDefaults.RowPadding * 2).roundToPx() }
    val gapPx = with(density) { 12.dp.roundToPx() }
    // Include the info button (6dp spacer + 24dp minimum button box) in the fit
    // calculation. Omitting it made the row flip layout when the popover opened.
    val infoPx = if (infoDescription != null) {
        with(density) { (6.dp + 24.dp).roundToPx() }
    } else {
        0
    }
    var controlWidthPx by remember { mutableIntStateOf(0) }
    var availablePx by remember { mutableIntStateOf(0) }
    val wrapped = controlWidthPx > 0 && availablePx > 0 &&
        leadingPx + titleWidthPx + infoPx + gapPx + controlWidthPx > availablePx - rowPaddingPx
    // Report the text start to the list card so divider lines begin under the text.
    val dividerInset = if (leadingIcon != null) {
        MochiListDefaults.RowPadding + MochiListDefaults.LeadingSize + MochiListDefaults.LeadingGap
    } else {
        MochiListDefaults.RowPadding
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .mochiListDivider(dividerInset)
            // Same vertical inset (and min height) as a standard MochiListRow.
            .heightIn(min = MochiListDefaults.RowMinHeight)
            .padding(horizontal = MochiListDefaults.RowPadding, vertical = MochiListDefaults.RowVerticalPadding)
            .onSizeChanged { availablePx = it.width },
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (leadingIcon != null) {
                leadingIcon()
                Spacer(Modifier.width(MochiListDefaults.LeadingGap))
            }
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = title,
                        style = MochiTheme.textStyles.body,
                        color = MochiTheme.colorScheme.onSurface,
                        maxLines = 1,
                    )
                    if (infoDescription != null) {
                        Spacer(Modifier.width(6.dp))
                        InfoPopoverButton(
                            heading = title,
                            description = infoDescription,
                        )
                    }
                }
                if (subtitle != null) {
                    Text(
                        text = subtitle,
                        style = MochiTheme.textStyles.footnote,
                        color = MochiTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                    )
                }
            }
            if (!wrapped) {
                Spacer(Modifier.width(12.dp))
                Box(Modifier.onSizeChanged { controlWidthPx = it.width }) { control() }
            }
        }
        if (wrapped) {
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
            ) {
                // Keep reporting the width while wrapped so the decision cannot
                // oscillate back inline during popover animations.
                Box(Modifier.onSizeChanged { controlWidthPx = it.width }) { control() }
            }
        }
    }
}

@Composable
fun SettingsPage(
    themeSetting: ThemeSetting,
    onThemeSettingChange: (ThemeSetting) -> Unit,
    pureBlackDark: Boolean? = null,
    onPureBlackDarkChange: (Boolean) -> Unit = {},
    liquidGlass: Boolean = true,
    onLiquidGlassChange: (Boolean) -> Unit = {},
    predictiveBack: Boolean = true,
    onPredictiveBackChange: (Boolean) -> Unit = {},
    frostedGlass: Boolean = false,
    onGlassOpticsChange: (Boolean) -> Unit = {},
    topBarStyle: MochiTopBarStyle = MochiTopBarStyle.TranslucentFade,
    onDataRestored: () -> Unit = {},
    onTopBarStyleChange: (MochiTopBarStyle) -> Unit = {},
    updateState: com.akk.brodue.common.AppUpdateState,
    updateSheetState: ui.feice.mochi.basic.MochiSheetState,
    modifier: Modifier = Modifier,
) {
    var query by rememberSaveable { mutableStateOf("") }
    var topBarExpanded by remember { mutableStateOf(false) }
    var glassOpticsExpanded by remember { mutableStateOf(false) }
    val autoContext = LocalContext.current
    var autoBackupEnabled by remember { mutableStateOf(com.akk.brodue.data.AutoBackupStore.loadEnabled(autoContext)) }
    var autoIntervalHours by remember { mutableIntStateOf(com.akk.brodue.data.AutoBackupStore.loadIntervalHours(autoContext)) }
    var autoKeepCount by remember { mutableIntStateOf(com.akk.brodue.data.AutoBackupStore.loadKeepCount(autoContext)) }
    var intervalExpanded by remember { mutableStateOf(false) }
    var keepExpanded by remember { mutableStateOf(false) }
    val backupScope = rememberCoroutineScope()
    val backupToast = rememberMochiToastState()
    val restoreSheet = rememberMochiSheetState(detents = listOf(ui.feice.mochi.basic.MochiSheetDetent.Large))
    var backups by remember { mutableStateOf<List<BackupStore.BackupInfo>>(emptyList()) }
    var autoBackups by remember { mutableStateOf<List<BackupStore.BackupInfo>>(emptyList()) }
    var restoreTab by remember { mutableIntStateOf(0) }
    // Pending restore awaiting Merge/Replace choice (json + display name).
    var pendingRestore by remember { mutableStateOf<Pair<String, String>?>(null) }
    var showRestoreChoice by remember { mutableStateOf(false) }

    var showProgressiveBlurBeta by remember { mutableStateOf(false) }
    var showSignOutDialog by remember { mutableStateOf(false) }
    var topBarBeforeBeta by remember { mutableStateOf<MochiTopBarStyle?>(null) }
    var currencyExpanded by remember { mutableStateOf(false) }
    val context = LocalContext.current
    var selectedCurrencyIndex by remember { mutableStateOf(CurrencyStore.load(context)) }
    val developerLightboxState = rememberMochiLightboxState()
    // Developer avatar from GitHub (cached like changelog images); the bundled
    // photo remains only as an offline/failure fallback.
    val developerAvatarUrl = "https://github.com/Arun-Kaswan-x.png?size=512"
    var developerAvatar by remember { mutableStateOf(ChangelogImageCache.get(developerAvatarUrl)) }
    LaunchedEffect(Unit) {
        if (developerAvatar == null) {
            developerAvatar = loadCachedBitmap(context, developerAvatarUrl)
        }
    }
    // The scaffold's own top-bar backdrop, captured in its actions below so
    // the bottom search toolbar reuses the same recording (no second capture).
    var scaffoldBackdrop by remember { mutableStateOf<ui.feice.mochi.effect.glass.MochiBackdrop?>(null) }
    val currentVersion = BuildConfig.VERSION_NAME

    fun applyRestore(json: String, fileName: String, mode: BackupStore.RestoreMode) {
        backupScope.launch {
            val restored = withContext(Dispatchers.IO) { BackupStore.restore(context, json, mode) }
            restoreSheet.hide()
            if (restored != null) {
                selectedCurrencyIndex = CurrencyStore.load(context).coerceIn(0, 9)
                onDataRestored()
                backupToast.show(
                    title = "Backup restored",
                    subtitle = fileName,
                    durationMillis = 3500,
                )
            } else {
                backupToast.show(
                    title = "Couldn't restore the backup",
                    durationMillis = 3500,
                )
            }
        }
    }

    fun offerRestore(json: String?, fileName: String) {
        if (json == null || !BackupStore.hasRestorableContent(json)) {
            backupToast.show(
                title = "Couldn't restore the backup",
                durationMillis = 3500,
            )
            return
        }
        val hasExisting = PersonStore.load(context).isNotEmpty()
        if (hasExisting) {
            pendingRestore = json to fileName
            showRestoreChoice = true
        } else {
            applyRestore(json, fileName, BackupStore.RestoreMode.REPLACE)
        }
    }
    val trimmed = query.trim()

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
    val currencySymbols = remember {
        listOf("₹", "$", "€", "£", "¥", "₽", "₩", "₺", "₱", "₫")
    }
    val settings = listOf(
        "Google account" to "Account",
        "Continue with Google" to "Account",
        "Sign out" to "Account",
        "Theme" to "Appearance",
        "Pure black background" to "Appearance",
        "Predictive Back" to "Appearance",
        "Liquid Glass" to "Appearance",
        "Glass optics" to "Appearance",
        "Top bar style" to "Appearance",
        "Currency" to "Currency",
        "Backup" to "Backup",
        "Restore" to "Backup",
        "Auto Backup" to "Backup",
        "Backup every" to "Backup",
        "Store last backups" to "Backup",
        "Arun Kaswan" to "About",
        "GitHub" to "About",
        "Version" to "About",
    )
    val shown = remember(trimmed) {
        settings.filter {
            trimmed.isEmpty() || it.first.contains(trimmed, ignoreCase = true) || it.second.contains(trimmed, ignoreCase = true)
        }
    }
    fun isShown(name: String): Boolean =
        trimmed.isEmpty() || shown.any { it.first == name }

    // Same tile for direct Ionicons vectors (Backup/Restore rows).
    @Composable
    fun settingsIonIconTile(icon: androidx.compose.ui.graphics.vector.ImageVector) {
        Box(
            modifier = Modifier
                .size(MochiListDefaults.LeadingSize)
                .background(
                    MochiTheme.colorScheme.surfaceContainerHighest,
                    MochiRoundedRectangle(MochiListDefaults.LeadingCorner),
                ),
            contentAlignment = Alignment.Center,
        ) {
            Image(
                imageVector = icon,
                contentDescription = null,
                colorFilter = ColorFilter.tint(MochiTheme.colorScheme.onSurfaceVariant),
                modifier = Modifier.size(MochiListDefaults.LeadingSize * 0.6f),
            )
        }
    }

    // Lead tile exactly like the Theme row's (surfaceContainerHighest rounded tile,
    // variant-tinted icon at 60% of the leading size).
    @Composable
    fun settingsIconTile(icon: ImageVector) {
        Box(
            modifier = Modifier
                .size(MochiListDefaults.LeadingSize)
                .background(
                    MochiTheme.colorScheme.surfaceContainerHighest,
                    MochiRoundedRectangle(MochiListDefaults.LeadingCorner),
                ),
            contentAlignment = Alignment.Center,
        ) {
            Image(
                imageVector = icon,
                contentDescription = null,
                colorFilter = ColorFilter.tint(MochiTheme.colorScheme.onSurfaceVariant),
                modifier = Modifier.size(MochiListDefaults.LeadingSize * 0.6f),
            )
        }
    }

    // Beta warning for Progressive Blur: OK applies it, Revert restores the previous style.
    BetaDialog(
        visible = showProgressiveBlurBeta,
        heading = "Progressive Blur",
        description = "This is an experimental option. It may cause performance issues, higher battery use, and visual glitches.",
        onDismiss = { showProgressiveBlurBeta = false },
        onOk = {
            showProgressiveBlurBeta = false
            onTopBarStyleChange(MochiTopBarStyle.GradientBlur)
        },
        onRevert = {
            showProgressiveBlurBeta = false
            topBarBeforeBeta?.let { onTopBarStyleChange(it) }
        },
    )

    // Sign out confirmation, hold-to-confirm like the delete dialogs.
    MochiDialog(
        visible = showSignOutDialog,
        onDismissRequest = { showSignOutDialog = false },
        title = "Sign out?",
        message = "You will sign out of your Google account in BroDue. Your local data stays on this device, and synced groups stay as read-only copies until you sign in again. You can sign in again any time.",
        colors = MochiDialogDefaults.colors(container = MochiTheme.colorScheme.surfaceContainerLowest, message = MochiTheme.colorScheme.onSurfaceVariant),
        actions = persistentListOf(
            MochiDialogAction(
                label = "Cancel",
                role = MochiDialogActionRole.Cancel,
                onClick = { showSignOutDialog = false },
            ),
            MochiDialogAction(
                label = "Sign out",
                role = MochiDialogActionRole.Destructive,
                holdToConfirm = true,
                onClick = {
                    showSignOutDialog = false
                    backupScope.launch {
                        AuthManager.signOut(context)
                        backupToast.show(title = "Signed out", durationMillis = 3500)
                    }
                },
            ),
        ),
    )

    Box(modifier = modifier.fillMaxSize()) {
    // Gated keyboard: scrolling must not dismiss the keyboard while searching.
    com.akk.brodue.common.SearchKeyboardState.blockScrollHides = query.isNotEmpty()
    val realKeyboard = LocalSoftwareKeyboardController.current
    val gatedKeyboard = remember(realKeyboard) {
        com.akk.brodue.common.GatedKeyboardController(realKeyboard)
    }
    CompositionLocalProvider(LocalSoftwareKeyboardController provides gatedKeyboard) {
    MochiLazyCompactTitleScaffold(
        title = "Settings",
        modifier = Modifier.fillMaxSize(),
        navigationIcon = { MochiBackButton() },
        actions = {
            val currentBackdrop = LocalMochiBackdrop.current
            SideEffect { scaffoldBackdrop = currentBackdrop }
            // GitHub button in the header: opens the latest release page
            // (the changelog) on GitHub.
            MochiBarIconButton(
                onClick = {
                    // Changelog button: show the current version's release
                    // notes in the update drawer (up-to-date mode). Fetches
                    // first if no notes are loaded yet this session.
                    if (updateState.latestBody.isBlank() && !updateState.checking) {
                        updateState.checking = true
                        backupScope.launch {
                            val release = withContext(Dispatchers.IO) {
                                runCatching { fetchLatestRelease() }.getOrNull()
                            }
                            updateState.checking = false
                            if (release != null) {
                                updateState.latestTag = release.first
                                updateState.latestBody = release.second
                                updateState.apkUrl = release.third
                                if (isNewerVersion(release.first, currentVersion)) {
                                    updateState.available = true
                                    updateState.downloaded = false
                                }
                            }
                            updateSheetState.show()
                        }
                    } else {
                        updateSheetState.show()
                    }
                },
                modifier = Modifier.semantics { contentDescription = "Changelog" },
                navId = "logs.trailing.settings",
                contentKey = "logo-github",
            ) {
                Image(
                    imageVector = IonIcons.LogoGithub,
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(LocalContentColor.current),
                    modifier = Modifier.size(20.dp),
                )
            }
        },
    ) {
        if (shown.isEmpty()) {
            item(key = "empty") {
                MochiEmptyState(
                    "No results",
                    Modifier.fillMaxWidth().padding(top = 48.dp, bottom = 24.dp),
                    message = "No matching settings.",
                    icon = { MochiIonicon("search", size = 44.dp) },
                )
            }
        } else {
          // Only emit sections that have matches (like the demo's groupedRows):
          // empty sections would otherwise occupy lazy slots and push results down.
          if (shown.any { it.second == "Account" }) {
            item(key = "section-account") {
                MochiListSection(header = if (trimmed.isEmpty()) "Account" else null) {
                  val account = rememberAccount()
                  var accountPhoto by remember(account?.photoUrl) {
                      mutableStateOf<androidx.compose.ui.graphics.ImageBitmap?>(null)
                  }
                  LaunchedEffect(account?.photoUrl) {
                      val url = account?.photoUrl
                      accountPhoto = if (url.isNullOrBlank()) null else loadCachedBitmap(context, url)
                  }
                  // Signed-out and signed-in rows blur into each other.
                  MochiBlurCrossfade(account != null, modifier = Modifier.fillMaxWidth()) { signedIn ->
                  if (!signedIn) {
                    if (isShown("Google account") || isShown("Continue with Google")) {
                      AutoWrapRow(
                          title = "Google account",
                          subtitle = "Sign in with Google to use the sync features",
                          leadingIcon = { settingsIonIconTile(IonIcons.PersonCircleOutline) },
                          control = { GoogleSignInButton() },
                      )
                    }
                  } else {
                    account?.let { acc ->
                    if (isShown("Google account") || isShown("Sign out")) {
                      // Custom row (like the Theme row) so the name and email
                      // stay on one line and ellipsize instead of wrapping.
                      Row(
                          modifier = Modifier
                              .fillMaxWidth()
                              .mochiListDivider(MochiListDefaults.RowPadding + MochiListDefaults.LeadingSize + MochiListDefaults.LeadingGap)
                              .padding(horizontal = MochiListDefaults.RowPadding, vertical = MochiListDefaults.RowVerticalPadding),
                          verticalAlignment = Alignment.CenterVertically,
                      ) {
                          if (accountPhoto != null) {
                              Image(
                                  painter = BitmapPainter(accountPhoto!!),
                                  contentDescription = null,
                                  contentScale = ContentScale.Crop,
                                  modifier = Modifier
                                      .size(MochiListDefaults.LeadingSize)
                                      .clip(MochiRoundedRectangle(MochiListDefaults.LeadingCorner)),
                              )
                          } else {
                              settingsIonIconTile(IonIcons.Person)
                          }
                          Spacer(Modifier.width(MochiListDefaults.LeadingGap))
                          Column(Modifier.weight(1f)) {
                              Text(
                                  text = acc.name?.takeIf { it.isNotBlank() } ?: "Google account",
                                  style = MochiTheme.textStyles.body,
                                  color = MochiTheme.colorScheme.onSurface,
                                  maxLines = 1,
                                  overflow = TextOverflow.Ellipsis,
                              )
                              Text(
                                  text = acc.email ?: "Signed in with Google",
                                  style = MochiTheme.textStyles.footnote,
                                  color = MochiTheme.colorScheme.onSurfaceVariant,
                                  maxLines = 1,
                                  overflow = TextOverflow.Ellipsis,
                              )
                          }
                          Spacer(Modifier.width(12.dp))
                          MochiButton(
                              onClick = { showSignOutDialog = true },
                              modifier = Modifier.size(40.dp).semantics { contentDescription = "Sign out" },
                              style = MochiButtonStyle.Tonal,
                              minHeight = 0.dp,
                              contentPadding = PaddingValues(0.dp),
                          ) {
                              MochiIonicon("log-out-outline", size = 20.dp)
                          }
                      }
                    }
                    }
                  }
                  }
                }
              }
            }
          if (shown.any { it.second == "Appearance" }) {
            item(key = "section-appearance") {
                MochiListSection(header = if (trimmed.isEmpty()) "Appearance" else null) {
                  if (isShown("Theme") || isShown("Pure black background")) {
                    // Theme picker like onboarding: the same Auto/Light/Dark
                    // shade thumbs, written under the Theme text. Tapping
                    // applies immediately (default mochi reveal, skipped when
                    // the shade does not actually change).
                    val shade = themeSetting.shade()
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .mochiListDivider(MochiListDefaults.RowPadding + MochiListDefaults.LeadingSize + MochiListDefaults.LeadingGap)
                            .padding(horizontal = MochiListDefaults.RowPadding, vertical = MochiListDefaults.RowVerticalPadding),
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            settingsIconTile(Palette)
                            Spacer(Modifier.width(MochiListDefaults.LeadingGap))
                            Text(
                                "Theme",
                                style = MochiTheme.textStyles.body,
                                color = MochiTheme.colorScheme.onSurface,
                                maxLines = 1,
                            )
                        }
                        Spacer(Modifier.height(14.dp))
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                            Shade.entries.forEach { s ->
                                val selectShade = {
                                    if (s != shade) {
                                        onThemeSettingChange(s.themeSetting())
                                    }
                                }
                                Column(
                                    Modifier.clickable(
                                        interactionSource = remember { MutableInteractionSource() },
                                        indication = null,
                                    ) { selectShade() },
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                ) {
                                    MochiSelectFrame(s == shade, cornerRadius = 20.dp, modifier = Modifier.width(84.dp).aspectRatio(0.56f), onClick = selectShade) {
                                        ShadeThumb(s, MochiTheme.colorScheme.primary)
                                    }
                                    Spacer(Modifier.height(10.dp))
                                    Text(s.label, style = MochiTheme.textStyles.bodyMedium)
                                    Spacer(Modifier.height(6.dp))
                                    MochiSelectionCheck(s == shade)
                                }
                            }
                        }
                        // Pure black background under the three themes (no
                        // icon), like the mochi demo toggle. Checked shows
                        // the derived value (the iOS look defaults to pure
                        // black) until the user toggles it explicitly.
                        if (isShown("Pure black background")) {
                            // Same space above as the column's bottom padding
                            // below, so the row is evenly spaced.
                            Spacer(Modifier.height(MochiListDefaults.RowVerticalPadding))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    "Pure black background",
                                    style = MochiTheme.textStyles.subhead,
                                    color = MochiTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                )
                                Spacer(Modifier.width(6.dp))
                                InfoPopoverButton(
                                    heading = "Pure black background",
                                    description = "Use pure black page backgrounds in dark mode",
                                )
                                Spacer(Modifier.weight(1f))
                                MochiSwitch(
                                    checked = pureBlackDark ?: true,
                                    onCheckedChange = onPureBlackDarkChange,
                                    modifier = Modifier.scale(0.8f),
                                )
                            }
                        } else {
                            Spacer(Modifier.height(6.dp))
                        }
                    }
                  }
                  if (isShown("Liquid Glass")) {
                    AutoWrapRow(
                        title = "Liquid Glass",
                        leadingIcon = { settingsIconTile(WaterDrop) },
                        control = { MochiSwitch(checked = liquidGlass, onCheckedChange = onLiquidGlassChange) },
                    )
                  }
                  // Glass optics: Refraction (regular) / Frosted dropdown like the
                  // other options, shown only when glass is on, like mochi app.
                    if (liquidGlass && isShown("Glass optics")) {
                        val glassOpticsItems = remember {
                            persistentListOf(
                                MochiItem(label = "Refraction"),
                                MochiItem(label = "Frosted"),
                            )
                        }
                        val glassOpticsOptions = listOf("Refraction", "Frosted")
                        val glassOpticsSelectedIndex = if (frostedGlass) 1 else 0
                        AutoWrapRow(
                            title = "Glass optics",
                            leadingIcon = { settingsIconTile(LensBlur) },
                            control = {
                                MochiDropdown(
                                    expanded = glassOpticsExpanded,
                                    onExpandedChange = { glassOpticsExpanded = it },
                                    items = glassOpticsItems,
                                    onItemClick = { index -> onGlassOpticsChange(index == 1) },
                                    selectedIndex = glassOpticsSelectedIndex,
                                    colors = MochiDropdownDefaults.dropdownColors(
                                        buttonColor = MochiDefaults.fill(),
                                        buttonContentColor = MochiTheme.colorScheme.onSurface,
                                    ),
                                    behavior = MochiDropdownDefaults.behavior(
                                        openMode = MochiOpenMode.Cover,
                                        align = MochiAlign.End,
                                        liquidCover = true,
                                        trigger = MochiTrigger.LongPress,
                                    ),
                                    buttonMinHeight = 34.dp,
                                    buttonPadding = PaddingValues(start = 12.dp, end = 10.dp),
                                ) {
                                    MochiBlurText(
                                        glassOpticsOptions[glassOpticsSelectedIndex],
                                        style = MochiTheme.textStyles.subhead,
                                        maxLines = 1,
                                        minFontScale = 0.99f,
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    MochiIonicon("chevron-expand", size = 13.dp)
                                }
                            },
                        )
                    }
                    // Top bar style: own dropdown like Theme (three options; default
                    // Translucent Fade). "(Beta)" appears only in the menu, not on selection.
                  if (liquidGlass && isShown("Top bar style")) {
                    val topBarItems = remember {
                        persistentListOf(
                            MochiItem(label = "Translucent Fade"),
                            MochiItem(label = "Frosted Blur"),
                            MochiItem(label = "Progressive Blur (Beta)"),
                        )
                    }
                    val topBarOptions = listOf("Translucent Fade", "Frosted Blur", "Progressive Blur")
                    val topBarSelectedIndex = when (topBarStyle) {
                        MochiTopBarStyle.TranslucentFade -> 0
                        MochiTopBarStyle.Frosted -> 1
                        MochiTopBarStyle.GradientBlur -> 2
                        else -> 0
                    }
                    AutoWrapRow(
                        title = "Top bar style",
                        infoDescription = "How the top bar blends into the page while scrolling: Translucent Fade softens its edge, Frosted Blur frosts content behind it, and Progressive Blur (Beta) blurs gradually near the edge.",
                        leadingIcon = { settingsIconTile(TopPanelClose) },
                        control = {
                            MochiDropdown(
                                expanded = topBarExpanded,
                                onExpandedChange = { topBarExpanded = it },
                                items = topBarItems,
                                onItemClick = { index ->
                                    // Progressive Blur is beta: warn first, apply only on OK.
                                    if (index == 2) {
                                        topBarBeforeBeta = topBarStyle
                                        showProgressiveBlurBeta = true
                                    } else {
                                        onTopBarStyleChange(
                                            when (index) {
                                                1 -> MochiTopBarStyle.Frosted
                                                else -> MochiTopBarStyle.TranslucentFade
                                            },
                                        )
                                    }
                                },
                                selectedIndex = topBarSelectedIndex,
                                colors = MochiDropdownDefaults.dropdownColors(
                                    buttonColor = MochiDefaults.fill(),
                                    buttonContentColor = MochiTheme.colorScheme.onSurface,
                                ),
                                behavior = MochiDropdownDefaults.behavior(
                                    openMode = MochiOpenMode.Cover,
                                    align = MochiAlign.End,
                                    liquidCover = true,
                                    trigger = MochiTrigger.LongPress,
                                ),
                                buttonMinHeight = 34.dp,
                                buttonPadding = PaddingValues(start = 12.dp, end = 10.dp),
                            ) {
                                MochiBlurText(
                                    topBarOptions[topBarSelectedIndex],
                                    style = MochiTheme.textStyles.subhead,
                                    maxLines = 1,
                                    minFontScale = 0.99f,
                                )
                                Spacer(Modifier.width(6.dp))
                                MochiIonicon("chevron-expand", size = 13.dp)
                            }
                        },
                    )
                  }
                  if (isShown("Predictive Back")) {
                    AutoWrapRow(
                        title = "Predictive Back",
                        infoDescription = "Preview the previous page as you swipe back",
                        leadingIcon = { settingsIconTile(SwipeLeft) },
                        control = { MochiSwitch(checked = predictiveBack, onCheckedChange = onPredictiveBackChange) },
                    )
                  }
                }
              }
            }
          }
          if (shown.any { it.second == "Currency" }) {
            item(key = "section-currency") {
                MochiListSection(header = if (trimmed.isEmpty()) "Currency" else null) {
                  if (isShown("Currency")) {
                    AutoWrapRow(
                        title = "Currency",
                        infoDescription = "Your default currency. It is only pre-selected when you add a new person; it won't change the currency of anyone already added.",
                        leadingIcon = {
                            Box(
                                modifier = Modifier
                                    .size(MochiListDefaults.LeadingSize)
                                    .background(
                                        MochiTheme.colorScheme.surfaceContainerHighest,
                                        MochiRoundedRectangle(MochiListDefaults.LeadingCorner),
                                    ),
                                contentAlignment = Alignment.Center,
                            ) {
                                MochiBlurText(currencySymbols[selectedCurrencyIndex], color = MochiTheme.colorScheme.onSurfaceVariant, style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.SemiBold))
                            }
                        },
                        control = {
                            MochiDropdown(
                                expanded = currencyExpanded,
                                onExpandedChange = { currencyExpanded = it },
                                items = currencyItems,
                                onItemClick = { index ->
                                    selectedCurrencyIndex = index
                                    CurrencyStore.save(context, index)
                                },
                                selectedIndex = selectedCurrencyIndex,
                                colors = MochiDropdownDefaults.dropdownColors(
                                    buttonColor = MochiDefaults.fill(),
                                    buttonContentColor = MochiTheme.colorScheme.onSurface,
                                ),
                                behavior = MochiDropdownDefaults.behavior(
                                    openMode = MochiOpenMode.Cover,
                                    align = MochiAlign.End,
                                    liquidCover = true,
                                    trigger = MochiTrigger.LongPress,
                                ),
                                buttonMinHeight = 34.dp,
                                buttonPadding = PaddingValues(start = 12.dp, end = 10.dp),
                            ) {
                                MochiBlurText(
                                    currencySymbols[selectedCurrencyIndex],
                                    color = MochiTheme.colorScheme.onSurface,
                                    style = MochiTheme.textStyles.subhead.copy(fontWeight = FontWeight.SemiBold),
                                    minFontScale = 0.99f,
                                )
                                Spacer(Modifier.width(8.dp))
                                MochiBlurText(
                                    currencyItems[selectedCurrencyIndex].label,
                                    style = MochiTheme.textStyles.subhead,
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
              }
            }
          if (shown.any { it.second == "Backup" }) {
            item(key = "section-backup") {
                MochiListSection(header = if (trimmed.isEmpty()) "Backup" else null) {
                  if (isShown("Backup")) {
                    MochiListRow(
                        title = "Backup",
                        leadingStyle = MochiListLeadingStyle.Tile,
                        leading = { settingsIonIconTile(IonIcons.CloudUploadOutline) },
                        chevron = true,
                        onClick = {
                            backupScope.launch {
                                val savedName = withContext(Dispatchers.IO) {
                                    val json = BackupStore.buildBackupJson(context, PersonStore.load(context))
                                    BackupStore.writeBackup(context, json)
                                }
                                if (savedName != null) {
                                    backupToast.show(
                                        title = "Backup saved",
                                        subtitle = savedName,
                                        durationMillis = 3500,
                                    )
                                } else {
                                    backupToast.show(
                                        title = "Couldn't save the backup",
                                        durationMillis = 3500,
                                    )
                                }
                            }
                        },
                    )
                  }
                  if (isShown("Restore")) {
                    MochiListRow(
                        title = "Restore",
                        leadingStyle = MochiListLeadingStyle.Tile,
                        leading = { settingsIonIconTile(IonIcons.CloudDownloadOutline) },
                        chevron = true,
                        onClick = {
                            backups = BackupStore.listBackups(context)
                            autoBackups = BackupStore.listBackups(context, "_backups/_autobackup")
                            restoreSheet.show()
                        },
                    )
                  }
                  if (isShown("Auto Backup")) {
                    AutoWrapRow(
                        title = "Auto Backup",
                        infoDescription = "Automatically backs up your data to Download/BroDue/_backups/_autobackup at the interval below. If you accidentally delete something, or for any reason your data is lost, you can restore it from there any time.",
                        leadingIcon = { settingsIconTile(RotateAuto) },
                        control = {
                            MochiSwitch(
                                checked = autoBackupEnabled,
                                onCheckedChange = { enabled ->
                                    autoBackupEnabled = enabled
                                    com.akk.brodue.data.AutoBackupStore.saveEnabled(context, enabled)
                                    if (enabled) {
                                        // First due check happens at next launch; also run now.
                                        BackupStore.pruneBackups(context)
                                    }
                                },
                            )
                        },
                    )
                  }
                  if (autoBackupEnabled && isShown("Backup every")) {
                    val intervalOptions = listOf(
                        3 to "3 hours",
                        6 to "6 hours",
                        12 to "12 hours",
                        24 to "1 day",
                        48 to "2 days",
                        72 to "3 days",
                        168 to "7 days",
                    )
                    val intervalItems = remember {
                        persistentListOf(*intervalOptions.map { (_, label) -> MochiItem(label = label) }.toTypedArray())
                    }
                    val intervalIndex = intervalOptions.indexOfFirst { it.first == autoIntervalHours }.coerceAtLeast(0)
                    AutoWrapRow(
                        title = "Backup every",
                        control = {
                            MochiDropdown(
                                expanded = intervalExpanded,
                                onExpandedChange = { intervalExpanded = it },
                                items = intervalItems,
                                onItemClick = { index ->
                                    autoIntervalHours = intervalOptions[index].first
                                    com.akk.brodue.data.AutoBackupStore.saveIntervalHours(context, autoIntervalHours)
                                },
                                selectedIndex = intervalIndex,
                                colors = MochiDropdownDefaults.dropdownColors(
                                    buttonColor = MochiDefaults.fill(),
                                    buttonContentColor = MochiTheme.colorScheme.onSurface,
                                ),
                                behavior = MochiDropdownDefaults.behavior(
                                    openMode = MochiOpenMode.Cover,
                                    align = MochiAlign.End,
                                    liquidCover = true,
                                    trigger = MochiTrigger.LongPress,
                                ),
                                buttonMinHeight = 34.dp,
                                buttonPadding = PaddingValues(start = 12.dp, end = 10.dp),
                            ) {
                                MochiBlurText(
                                    intervalOptions[intervalIndex].second,
                                    style = MochiTheme.textStyles.subhead,
                                    maxLines = 1,
                                    minFontScale = 0.99f,
                                )
                                Spacer(Modifier.width(6.dp))
                                MochiIonicon("chevron-expand", size = 13.dp)
                            }
                        },
                    )
                  }
                  if (autoBackupEnabled && isShown("Store last backups")) {
                    val keepOptions = listOf(
                        0 to "All",
                        1 to "1",
                        2 to "2",
                        3 to "3",
                        4 to "4",
                        5 to "5",
                        6 to "6",
                        7 to "7",
                        8 to "8",
                        9 to "9",
                        10 to "10",
                    )
                    val keepItems = remember {
                        persistentListOf(*keepOptions.map { (_, label) -> MochiItem(label = label) }.toTypedArray())
                    }
                    val keepIndex = keepOptions.indexOfFirst { it.first == autoKeepCount }.coerceAtLeast(0)
                    AutoWrapRow(
                        title = "Store last backups",
                        control = {
                            MochiDropdown(
                                expanded = keepExpanded,
                                onExpandedChange = { keepExpanded = it },
                                items = keepItems,
                                onItemClick = { index ->
                                    autoKeepCount = keepOptions[index].first
                                    com.akk.brodue.data.AutoBackupStore.saveKeepCount(context, autoKeepCount)
                                    BackupStore.pruneBackups(context)
                                },
                                selectedIndex = keepIndex,
                                colors = MochiDropdownDefaults.dropdownColors(
                                    buttonColor = MochiDefaults.fill(),
                                    buttonContentColor = MochiTheme.colorScheme.onSurface,
                                ),
                                behavior = MochiDropdownDefaults.behavior(
                                    openMode = MochiOpenMode.Cover,
                                    align = MochiAlign.End,
                                    liquidCover = true,
                                    trigger = MochiTrigger.LongPress,
                                ),
                                buttonMinHeight = 34.dp,
                                buttonPadding = PaddingValues(start = 12.dp, end = 10.dp),
                            ) {
                                MochiBlurText(
                                    keepOptions[keepIndex].second,
                                    style = MochiTheme.textStyles.subhead,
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
              }
            }
          if (shown.any { it.second == "About" }) {
            item(key = "section-about") {
                MochiListSection(header = if (trimmed.isEmpty()) "About" else null) {
                  if (isShown("Arun Kaswan")) {
                    MochiListRow(
                        title = "Arun Kaswan",
                        leadingStyle = MochiListLeadingStyle.Tile,
                        leading = {
                            Image(
                                painter = developerAvatar?.let { BitmapPainter(it) } ?: painterResource(R.drawable.developer),
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(MochiListDefaults.LeadingSize)
                                    .clip(CircleShape)
                                    .mochiLightboxSource(
                                        developerLightboxState,
                                        "developer",
                                        cornerRadius = MochiListDefaults.LeadingSize / 2,
                                    )
                                    .clickable { developerLightboxState.open("developer") },
                            )
                        },
                        chevron = true,
                        onClick = {
                            backupToast.show(
                                title = "Developer",
                                durationMillis = 3500,
                            )
                        },
                    )
                  }
                  if (isShown("GitHub")) {
                    MochiListRow(
                        title = "GitHub",
                        leadingStyle = MochiListLeadingStyle.Tile,
                        leading = { settingsIonIconTile(IonIcons.LogoGithub) },
                        chevron = true,
                        onClick = {
                            context.startActivity(
                                Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/Arun-Kaswan-x/BroDue")),
                            )
                        },
                    )
                  }
                  if (isShown("Version")) {
                    MochiListRow(
                        title = "Version",
                        subtitle = when {
                            updateState.checking -> "Checking for updates..."
                            updateState.available -> "Update available"
                            else -> currentVersion
                        },
                        leadingStyle = MochiListLeadingStyle.Tile,
                        leading = { settingsIonIconTile(IonIcons.InformationCircleOutline) },
                        chevron = !updateState.checking,
                        trailing = if (updateState.checking) {
                            { MochiActivityIndicator(size = 20.dp) }
                        } else {
                            null
                        },
                        onClick = {
                            if (updateState.checking) return@MochiListRow
                            // First tap in a run always performs a real network check;
                            // later taps repeat that result (see the latch note at the top of this file).
                            if (settingsVersionCheckedThisRun) {
                                if (settingsVersionFoundThisRun) {
                                    updateSheetState.show()
                                } else {
                                    backupToast.show(
                                        title = "App is up to date",
                                        durationMillis = 3500,
                                    )
                                }
                                return@MochiListRow
                            }
                            updateState.checking = true
                            backupScope.launch {
                                val release = withContext(Dispatchers.IO) {
                                    runCatching { fetchLatestRelease() }.getOrNull()
                                }
                                updateState.checking = false
                                if (release == null) {
                                    // Failed checks do not latch: the next tap retries.
                                    backupToast.show(
                                        title = "Couldn't check for updates",
                                        durationMillis = 3500,
                                    )
                                } else if (isNewerVersion(release.first, currentVersion)) {
                                    settingsVersionCheckedThisRun = true
                                    settingsVersionFoundThisRun = true
                                    updateState.latestTag = release.first
                                    updateState.latestBody = release.second
                                    updateState.apkUrl = release.third
                                    // APK already cached for this exact version: Install directly.
                                    updateState.downloaded = withContext(Dispatchers.IO) {
                                        com.akk.brodue.data.UpdateCacheStore.loadDownloadedTag(context) == release.first &&
                                            File(context.cacheDir, "updates/brodue-update.apk")
                                                .let { it.exists() && it.length() > 0 }
                                    }
                                    updateState.available = true
                                    // Cache it: future launches show it without rechecking.
                                    withContext(Dispatchers.IO) {
                                        com.akk.brodue.data.UpdateCacheStore.save(
                                            context,
                                            release.first,
                                            release.second,
                                            release.third,
                                        )
                                    }
                                    updateSheetState.show()
                                } else {
                                    settingsVersionCheckedThisRun = true
                                    settingsVersionFoundThisRun = false
                                    // Keep the latest release's notes for the
                                    // header changelog button's drawer.
                                    updateState.latestTag = release.first
                                    updateState.latestBody = release.second
                                    updateState.apkUrl = release.third
                                    backupToast.show(
                                        title = "App is up to date",
                                        durationMillis = 3500,
                                    )
                                }
                            }
                        },
                    )
                  }
                }
              }
            }
            // Space so the last option isn't hidden under the bottom search toolbar.
            item(key = "bottom-spacer") { Spacer(Modifier.height(18.dp)) }
        }
    }

    // Bottom search toolbar (same as the mochi demo's Toolbar page): glass
    // search bar pinned to the bottom, lifting with the keyboard (default
    // insets = navigation bars union IME). Scrolling never dismisses the
    // keyboard here (the gated controller swallows scaffold drag-dismiss
    // hides while searching). Declared before the toast/lightbox overlays so
    // those open above it. The backdrop local makes it liquid glass (when app
    // glass is on) exactly like the demo's Toolbar page stage.
    CompositionLocalProvider(LocalMochiBackdrop provides scaffoldBackdrop) {
        // Single MochiSearchToolbar call like the demo: its default insets
        // (navigation bars + IME) lift it with the keyboard automatically.
        // The empty trailing slot only selects the demo's full 44dp pill
        // height (36dp without a bar button); no button is shown.
        MochiSearchToolbar(
            query = query,
            onQueryChange = { query = it },
            modifier = Modifier.align(Alignment.BottomCenter),
            trailing = {},
        )
    }

    MochiToastHost(state = backupToast)

    // Developer photo viewer: expands from the About avatar with drag-to-dismiss.
    MochiLightbox(
        state = developerLightboxState,
        modifier = Modifier.fillMaxSize(),
        targetAspectRatio = 1f,
        caption = { Text("Arun Kaswan", color = MochiTheme.colorScheme.onPrimary) },
    ) {
        Image(
            painter = developerAvatar?.let { BitmapPainter(it) } ?: painterResource(R.drawable.developer),
            contentDescription = "Arun Kaswan",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
    }

    // Merge or replace? Shown when restoring over existing people (beta-style dialog).
    RestoreChoiceDialog(
        visible = showRestoreChoice,
        heading = "Restore backup",
        description = "This backup will be merged with or replace your current data. You can cancel to keep everything as it is.",
        onDismiss = {
            showRestoreChoice = false
            pendingRestore = null
        },
        onMerge = {
            showRestoreChoice = false
            pendingRestore?.let { (json, name) -> applyRestore(json, name, BackupStore.RestoreMode.MERGE) }
            pendingRestore = null
        },
        onReplace = {
            showRestoreChoice = false
            pendingRestore?.let { (json, name) -> applyRestore(json, name, BackupStore.RestoreMode.REPLACE) }
            pendingRestore = null
        },
    )

    // File picker for restoring from an arbitrary backup file (SAF OpenDocument).
    val restoreFileLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        // Only .brodue backups are accepted.
        val pickedName = runCatching {
            context.contentResolver.query(uri, arrayOf(android.provider.OpenableColumns.DISPLAY_NAME), null, null, null)?.use { c ->
                if (c.moveToFirst()) c.getString(0) else null
            }
        }.getOrNull()
        if (pickedName == null || !pickedName.endsWith(".brodue")) {
            backupToast.show(
                title = "Couldn't restore the backup",
                durationMillis = 3500,
            )
            return@rememberLauncherForActivityResult
        }
        backupScope.launch {
            val json = withContext(Dispatchers.IO) {
                runCatching {
                    context.contentResolver.openInputStream(uri)?.use { it.readBytes().toString(Charsets.UTF_8) }
                }.getOrNull()
            }
            offerRestore(json, "")
        }
    }

    // Restore picker: choose a backup to merge with or replace current data.
    BroDueSheet(state = restoreSheet) {
        AutoUnfocusOnPageChange(sheetState = restoreSheet)
        Column(Modifier.fillMaxSize()) {
        MochiSheetHeader(
            title = "Restore backup",
            navigationIcon = {
                // Close button instead of back (same as the graph drawer header).
                MochiBarIconButton(
                    onClick = { restoreSheet.hide() },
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
                    onClick = { restoreSheet.hide() },
                    modifier = Modifier.semantics { contentDescription = "OK" },
                    colors = MochiButtonDefaults.colors(MochiButtonStyle.Filled),
                    navId = "done",
                    contentKey = "checkmark",
                ) {
                    MochiIonicon("checkmark")
                }
            },
        )
        Box(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
            MochiTabRow(
                tabs = persistentListOf("Manual", "Auto"),
                selectedIndex = restoreTab,
                onSelect = { restoreTab = it },
                modifier = Modifier.fillMaxWidth(),
            )
        }
        // The list fills this box; "Select from file" floats over its bottom.
        Box(Modifier.weight(1f).fillMaxWidth()) {
        // Tabbed backup lists: blur-crossfade between Manual and Auto.
        MochiBlurCrossfade(restoreTab, modifier = Modifier.fillMaxSize()) { tab ->
            val shownBackups = if (tab == 0) backups else autoBackups
            MochiLazySheetScaffold(
                header = { Spacer(Modifier.height(1.dp)) },
                modifier = Modifier.fillMaxSize(),
            ) {
                    if (shownBackups.isEmpty()) {
                        item(key = "empty") {
                            MochiEmptyState("No backups found")
                        }
                    } else {
                        fun ageGroupOf(createdAt: Long): String {
                            val now = java.util.Calendar.getInstance()
                            val then = java.util.Calendar.getInstance().apply { timeInMillis = createdAt }
                            fun startOfDay(c: java.util.Calendar): Long =
                                (c.clone() as java.util.Calendar).apply {
                                    set(java.util.Calendar.HOUR_OF_DAY, 0)
                                    set(java.util.Calendar.MINUTE, 0)
                                    set(java.util.Calendar.SECOND, 0)
                                    set(java.util.Calendar.MILLISECOND, 0)
                                }.timeInMillis
                            val days = ((startOfDay(now) - startOfDay(then)) / 86400000L).toInt()
                            return when {
                                days <= 0 -> "Today"
                                days == 1 -> "Yesterday"
                                days < 30 -> "$days days ago"
                                days < 365 -> {
                                    val months = days / 30
                                    if (months <= 1) "1 month ago" else "$months months ago"
                                }
                                else -> "Older backups"
                            }
                        }
                        val grouped = shownBackups.groupBy { ageGroupOf(it.createdAt) }
                        val groupOrder = listOf("Today", "Yesterday") +
                            (2..29).map { "$it days ago" } +
                            listOf("1 month ago") + (2..12).map { "$it months ago" } +
                            listOf("Older backups")
                        groupOrder.filter { it in grouped }.forEach { groupName ->
                            val groupBackups = grouped.getValue(groupName)
                            mochiListSection(
                                key = (if (restoreTab == 0) "manual" else "auto") + "-$groupName",
                                header = groupName,
                            ) {
                                rows(groupBackups, key = { it.fileName }) { backup ->
                                    val dateText = DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT, Locale.getDefault())
                                        .format(Date(backup.createdAt))
                                    MochiListRow(
                                        title = backup.fileName,
                                        subtitle = dateText,
                                        onClick = {
                                            backupScope.launch {
                                                val json = withContext(Dispatchers.IO) { BackupStore.readBackup(context, backup.fileName) }
                                                offerRestore(json, backup.fileName)
                                            }
                                        },
                                    )
                                }
                            }
                        }
                    }
                    // Room so the last row can scroll clear of the floating button.
                    item(key = "restore-bottom-spacer") { Spacer(Modifier.height(96.dp)) }
            }
        }
        // Floating over the list at the sheet bottom (same pattern as the
        // floating search bar: own bottom-aligned box above the list, zIndex
        // keeps it - and its touch target - above the crossfade layers).
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .zIndex(2f)
                .navigationBarsPadding()
                .padding(bottom = 16.dp),
        ) {
            MochiButton(
                onClick = { restoreFileLauncher.launch(arrayOf("application/octet-stream", "application/json")) },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            ) {
                Image(
                    imageVector = IonIcons.DocumentOutline,
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(LocalContentColor.current),
                    modifier = Modifier.size(22.dp),
                )
                Text(text = "Select from file", minFontScale = 0.99f)
            }
        }
        }
        }
    }
    // The update drawer is hosted at the app root (MainActivity) so the
    // launch update-check can open it immediately.

    }
}
