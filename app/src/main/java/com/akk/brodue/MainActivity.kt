// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalContext
import com.akk.brodue.data.AppearanceStore
import com.akk.brodue.navigation.BroDueRoutes
import com.akk.brodue.data.CurrencyStore
import com.akk.brodue.common.AutoUnfocusOnRootNavigation
import com.akk.brodue.common.UpdateDrawerSheet
import com.akk.brodue.common.fetchLatestRelease
import com.akk.brodue.common.isNewerVersion
import com.akk.brodue.common.rememberAppUpdateState
import com.akk.brodue.common.startUpdateButtonAction
import com.akk.brodue.data.LiquidGlassStore
import com.akk.brodue.data.OnboardingStore
import com.akk.brodue.data.ThemeStore
import com.akk.brodue.model.Person
import com.akk.brodue.pages.OnboardingLayer
import com.akk.brodue.pages.PersonPage
import com.akk.brodue.pages.SettingsPage
import com.akk.brodue.theme.AppTheme
import com.akk.brodue.theme.BroDueTheme
import com.akk.brodue.theme.ThemeSetting
import ui.feice.mochi.effect.content.MochiThemeRevealHost
import ui.feice.mochi.effect.content.revealIfShadeChanges
import ui.feice.mochi.effect.content.revealOrChange
import ui.feice.mochi.effect.content.rememberMochiThemeRevealState
import ui.feice.mochi.effect.overscroll.ProvideMochiOverscroll
import androidx.compose.runtime.rememberCoroutineScope
import ui.feice.mochi.basic.MochiSheetState
import ui.feice.mochi.basic.rememberMochiSheetState
import ui.feice.mochi.basic.MochiToastHost
import ui.feice.mochi.theme.MochiTopBarStyle
import ui.feice.mochi.basic.rememberMochiToastState
import ui.feice.mochi.navigation.MochiNavHost
import ui.feice.mochi.navigation.rememberMochiNavigator
import ui.feice.mochi.utils.mochiEnableEdgeToEdge

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        mochiEnableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent { BroDueApp() }
    }
}

@Composable
fun BroDueApp(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val systemDark = isSystemInDarkTheme()
    var themeSetting by remember {
        mutableStateOf(ThemeStore.load(context) ?: ThemeSetting.FollowSystem)
    }
    var amoledBlack by remember { mutableStateOf(ThemeStore.loadAmoledBlack(context)) }
    val revealState = rememberMochiThemeRevealState()
    var liquidGlass by remember { mutableStateOf(LiquidGlassStore.load(context)) }
    var appearance by remember { mutableStateOf(AppearanceStore.load(context)) }
    val appTheme = when (themeSetting) {
        ThemeSetting.FollowSystem -> if (systemDark) AppTheme.Dark else AppTheme.Light
        ThemeSetting.Light -> AppTheme.Light
        ThemeSetting.Dark -> AppTheme.Dark
    }

    fun applyThemeSetting(setting: ThemeSetting) {
        themeSetting = setting
        ThemeStore.save(context, setting)
    }

    fun setTheme(setting: ThemeSetting) {
        // Default-origin reveal, and only when the shade actually flips:
        // picking the shade Auto already resolves to (e.g. Light while the
        // system is light) just applies, with no animation.
        val fromDark = when (themeSetting) {
            ThemeSetting.FollowSystem -> systemDark
            ThemeSetting.Light -> false
            ThemeSetting.Dark -> true
        }
        val toDark = when (setting) {
            ThemeSetting.FollowSystem -> systemDark
            ThemeSetting.Light -> false
            ThemeSetting.Dark -> true
        }
        revealState.revealIfShadeChanges(fromDark, toDark) { applyThemeSetting(setting) }
    }

    fun setLiquidGlass(enabled: Boolean) {
        liquidGlass = enabled
        LiquidGlassStore.save(context, enabled)
        // Glass off: top bar style no longer applies; reset to default.
        if (!enabled) {
            appearance = appearance.copy(topBarStyle = MochiTopBarStyle.TranslucentFade)
            AppearanceStore.saveTopBarStyle(context, MochiTopBarStyle.TranslucentFade)
        }
    }

    fun setGlassOptics(frosted: Boolean) {
        appearance = appearance.copy(frostedGlass = frosted)
        AppearanceStore.saveGlassOptics(context, frosted)
    }

    fun setTopBarStyle(style: MochiTopBarStyle) {
        appearance = appearance.copy(topBarStyle = style)
        AppearanceStore.saveTopBarStyle(context, style)
    }

    var onboardingDone by remember { mutableStateOf(OnboardingStore.load(context)) }
    var currencyIndex by remember { mutableStateOf(CurrencyStore.load(context)) }

    var selectedPerson by remember { mutableStateOf<Person?>(null) }
    var peopleVersion by remember { mutableIntStateOf(0) }
    // Root-level host for the archive undo toast (survives PersonPage popping back).
    val archiveUndoToast = rememberMochiToastState()
    // Auto-backup due check on launch (writes in the background when due).
    LaunchedEffect(Unit) {
        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            com.akk.brodue.data.BackupStore.maybeAutoBackup(context)
        }
    }
    // Update check on every launch: a cached newer release opens the drawer
    // straight from cache (no recheck); otherwise fetch fresh and cache it.
    val updateState = rememberAppUpdateState()
    val updateSheetState: MochiSheetState =
        rememberMochiSheetState(detents = listOf(ui.feice.mochi.basic.MochiSheetDetent.Large))
    val updateScope = rememberCoroutineScope()
    val currentVersionName = BuildConfig.VERSION_NAME
    LaunchedEffect(Unit) {
        fun applyRelease(release: Triple<String, String, String?>, alreadyDownloaded: Boolean) {
            updateState.latestTag = release.first
            updateState.latestBody = release.second
            updateState.apkUrl = release.third
            // APK already in cache for this exact version: show Install directly.
            updateState.downloaded = alreadyDownloaded
            updateState.available = true
            if (onboardingDone) updateSheetState.show()
        }
        suspend fun downloadedFor(tag: String): Boolean =
            kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                com.akk.brodue.data.UpdateCacheStore.loadDownloadedTag(context) == tag &&
                    java.io.File(context.cacheDir, "updates/brodue-update.apk")
                        .let { it.exists() && it.length() > 0 }
            }
        // Cache first: a previously found newer release is shown as-is,
        // without rechecking the network.
        val cached = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            com.akk.brodue.data.UpdateCacheStore.load(context)
        }
        if (cached != null && isNewerVersion(cached.first, currentVersionName)) {
            applyRelease(cached, downloadedFor(cached.first))
            return@LaunchedEffect
        }
        if (cached != null) {
            // Stale cache (app already updated past it): drop and recheck below.
            kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                com.akk.brodue.data.UpdateCacheStore.clear(context)
            }
        }
        val release = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            runCatching { fetchLatestRelease() }.getOrNull()
        }
        if (release != null && isNewerVersion(release.first, currentVersionName)) {
            applyRelease(release, downloadedFor(release.first))
            kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                com.akk.brodue.data.UpdateCacheStore.save(
                    context,
                    release.first,
                    release.second,
                    release.third,
                )
            }
        } else if (release != null) {
            // Up to date: keep the latest release's notes so the header
            // changelog button can show them in the drawer.
            updateState.latestTag = release.first
            updateState.latestBody = release.second
            updateState.apkUrl = release.third
        }
    }
    MochiThemeRevealHost(state = revealState) {
        val nav = rememberMochiNavigator(BroDueRoutes.Home)
        BroDueTheme(
            theme = appTheme,
            liquidGlass = liquidGlass,
            frostedGlass = appearance.frostedGlass,
            topBarStyle = appearance.topBarStyle,
            amoledBlack = amoledBlack,
        ) {
            AutoUnfocusOnRootNavigation(nav)
            ProvideMochiOverscroll {
                MochiNavHost(nav, modifier.fillMaxSize(), predictiveBack = appearance.predictiveBack) { route ->
                    when (route) {
                        BroDueRoutes.Home -> BroDueTabs(
                            peopleRefreshKey = peopleVersion,
                            onPersonUpdated = { updated ->
                                selectedPerson = updated
                                peopleVersion++
                            },
                            onPersonClick = { person ->
                                // Avoid stacking the person's page on rapid repeated taps.
                                if (nav.current != BroDueRoutes.Person) {
                                    selectedPerson = person
                                    nav.push(BroDueRoutes.Person)
                                }
                            },
                        )
                        BroDueRoutes.Person -> PersonPage(
                            person = selectedPerson,
                            undoToastState = archiveUndoToast,
                            onPersonUpdated = { updated ->
                                selectedPerson = updated
                                peopleVersion++
                            },
                        )
                        BroDueRoutes.Settings -> SettingsPage(
                            themeSetting = themeSetting,
                            onThemeSettingChange = { setTheme(it) },
                            amoledBlack = amoledBlack,
                            onAmoledBlackChange = { enabled ->
                                amoledBlack = enabled
                                ThemeStore.saveAmoledBlack(context, enabled)
                            },
                            liquidGlass = liquidGlass,
                            onLiquidGlassChange = { setLiquidGlass(it) },
                            predictiveBack = appearance.predictiveBack,
                            onPredictiveBackChange = { enabled ->
                                appearance = appearance.copy(predictiveBack = enabled)
                                AppearanceStore.savePredictiveBack(context, enabled)
                            },
                            frostedGlass = appearance.frostedGlass,
                            onGlassOpticsChange = { setGlassOptics(it) },
                            topBarStyle = appearance.topBarStyle,
                            onTopBarStyleChange = { setTopBarStyle(it) },
                            updateState = updateState,
                            updateSheetState = updateSheetState,
                            onDataRestored = { peopleVersion++ },
                        )
                    }
                }
            }
            MochiToastHost(state = archiveUndoToast)
            // First-run onboarding covers the app until completed.
            OnboardingLayer(
                visible = !onboardingDone,
                themeSetting = themeSetting,
                onThemeSettingChange = { applyThemeSetting(it) },
                liquidGlass = liquidGlass,
                onLiquidGlassChange = { setLiquidGlass(it) },
                topBarStyle = appearance.topBarStyle,
                onTopBarStyleChange = { setTopBarStyle(it) },
                currencyIndex = currencyIndex,
                onCurrencyChange = { index ->
                    currencyIndex = index
                    CurrencyStore.save(context, index)
                },
                onThemeShadeReveal = { fromDark, toDark, change ->
                    revealState.revealIfShadeChanges(fromDark, toDark, change = change)
                },
                onFinish = {
                    onboardingDone = true
                    OnboardingStore.saveDone(context)
                },
            )
            // Update drawer hosted at the root so the launch check can open it.
            UpdateDrawerSheet(
                sheetState = updateSheetState,
                currentVersion = currentVersionName,
                latestTag = updateState.latestTag,
                changelogBody = updateState.latestBody,
                downloading = updateState.downloading,
                downloaded = updateState.downloaded,
                // Update mode rolls to the new version in green with the current
                // version subtext; up-to-date mode keeps the neutral color.
                title = if (updateState.available) "Update available" else "Changelog",
                showCurrentVersionSubtext = updateState.available,
                rollToGreen = updateState.available,
                emptyMessage = if (updateState.available) "No changelog available." else "You're up to date.",
                onButtonClick = {
                    startUpdateButtonAction(context, updateState, updateScope, currentVersionName) { title ->
                        archiveUndoToast.show(title = title, durationMillis = 3500)
                    }
                },
            )
        }
    }
}
