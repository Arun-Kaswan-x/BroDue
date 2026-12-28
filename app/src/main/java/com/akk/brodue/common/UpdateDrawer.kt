// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.common

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.util.LruCache
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.layout.aspectRatio
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ui.feice.mochi.shape.MochiRoundedRectangle
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.core.content.FileProvider
import java.io.File
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import kotlin.math.abs
import ui.feice.mochi.basic.MochiActivityIndicator
import ui.feice.mochi.basic.MochiBarIconButton
import ui.feice.mochi.basic.MochiButton
import ui.feice.mochi.basic.MochiButtonDefaults
import ui.feice.mochi.basic.MochiButtonStyle
import ui.feice.mochi.basic.MochiLazySheetScaffold
import ui.feice.mochi.basic.MochiSheetHeader
import ui.feice.mochi.basic.MochiSheetState
import ui.feice.mochi.basic.Text
import ui.feice.mochi.effect.content.MochiBlurCrossfade
import ui.feice.mochi.effect.content.MochiCounterText
import ui.feice.mochi.effect.content.mochiBlurReveal
import ui.feice.mochi.effect.content.MochiRoomAxis
import ui.feice.mochi.effect.content.MochiRoomVisibility
import ui.feice.mochi.icons.MochiIonicon
import ui.feice.mochi.ios.LocalIosPalette
import ui.feice.mochi.list.MochiListDefaults
import ui.feice.mochi.list.MochiListRow
import ui.feice.mochi.list.mochiListSection
import ui.feice.mochi.list.rows
import ui.feice.mochi.navigation.MochiBackButton
import ui.feice.mochi.theme.LocalContentColor
import ui.feice.mochi.theme.MochiTheme
import ui.feice.mochi.effect.overscroll.ProvideMochiOverscroll
import ui.feice.mochi.theme.emphasized
import ui.feice.mochi.theme.prominent

/** Update-check state shared between the app root (launch check + drawer host)
 * and Settings (About > Version row). */
class AppUpdateState {
    var checking by mutableStateOf(false)
    var available by mutableStateOf(false)
    var latestTag by mutableStateOf<String?>(null)
    var latestBody by mutableStateOf("")
    var apkUrl by mutableStateOf<String?>(null)
    var downloading by mutableStateOf(false)
    var downloaded by mutableStateOf(false)
}

@Composable
fun rememberAppUpdateState(): AppUpdateState = remember { AppUpdateState() }

/** The update drawer's button action: Install when already downloaded.
 * Otherwise recheck the latest release before downloading: if it is newer
 * than the cached one, the cache is refreshed (which re-rolls the version
 * and blur-swaps the changelog in the open drawer), then that APK downloads
 * (auto-launching the installer right after). Falls back to the cached APK
 * when the recheck fails, and to the release page when there is no APK. */
internal fun startUpdateButtonAction(
    context: Context,
    state: AppUpdateState,
    scope: CoroutineScope,
    currentVersion: String,
    showToast: (String) -> Unit,
) {
    if (state.downloading) return
    val apkFile = File(context.cacheDir, "updates/brodue-update.apk")
    if (state.downloaded && apkFile.exists() && apkFile.length() > 0) {
        // Install click: recheck first. If an even newer release exists,
        // download and install that instead of the saved APK.
        state.downloading = true
        scope.launch {
            val release = withContext(Dispatchers.IO) {
                runCatching { fetchLatestRelease() }.getOrNull()
            }
            var installFile = apkFile
            if (release != null && isNewerVersion(release.first, currentVersion) &&
                release.first != state.latestTag
            ) {
                val newUrl = release.third
                if (newUrl == null) {
                    state.downloading = false
                    showToast("Couldn't download the update")
                    return@launch
                }
                state.latestTag = release.first
                state.latestBody = release.second
                state.apkUrl = release.third
                withContext(Dispatchers.IO) {
                    com.akk.brodue.data.UpdateCacheStore.save(
                        context,
                        release.first,
                        release.second,
                        release.third,
                    )
                }
                val ok = withContext(Dispatchers.IO) {
                    runCatching { downloadUpdateApk(context, newUrl) }.isSuccess
                }
                if (!ok) {
                    state.downloading = false
                    showToast("Couldn't download the update")
                    return@launch
                }
                state.downloaded = true
                withContext(Dispatchers.IO) {
                    com.akk.brodue.data.UpdateCacheStore.saveDownloadedTag(context, release.first)
                }
            }
            state.downloading = false
            if (!openUpdateInstaller(context, installFile)) {
                showToast("Allow installs to install the update")
            }
        }
        return
    }
    state.downloading = true
    scope.launch {
        // Recheck first so a newer release published since caching wins.
        val release = withContext(Dispatchers.IO) {
            runCatching { fetchLatestRelease() }.getOrNull()
        }
        var target: Triple<String, String, String?>? = null
        if (release != null && isNewerVersion(release.first, currentVersion)) {
            target = release
            if (release.first != state.latestTag) {
                state.latestTag = release.first
                state.latestBody = release.second
                state.apkUrl = release.third
                withContext(Dispatchers.IO) {
                    com.akk.brodue.data.UpdateCacheStore.save(
                        context,
                        release.first,
                        release.second,
                        release.third,
                    )
                }
            }
        } else if (state.apkUrl != null) {
            // Recheck failed or nothing newer: keep the cached release.
            target = Triple(state.latestTag ?: "", state.latestBody, state.apkUrl)
        }
        val url = target?.third
        if (url == null) {
            state.downloading = false
            if (target == null) {
                showToast("Couldn't download the update")
            } else {
                // No APK asset on the release: fall back to the release page.
                context.startActivity(
                    Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://github.com/Arun-Kaswan-x/BroDue/releases/latest"),
                    ),
                )
            }
            return@launch
        }
        val ok = withContext(Dispatchers.IO) {
            runCatching { downloadUpdateApk(context, url) }.isSuccess
        }
        state.downloading = false
        if (ok) {
            state.downloaded = true
            state.latestTag?.let { tag ->
                withContext(Dispatchers.IO) {
                    com.akk.brodue.data.UpdateCacheStore.saveDownloadedTag(context, tag)
                }
            }
            // Auto-launch the installer as soon as downloading finishes.
            val file = File(context.cacheDir, "updates/brodue-update.apk")
            if (!openUpdateInstaller(context, file)) showToast("Allow installs to install the update")
        } else {
            showToast("Couldn't download the update")
        }
    }
}

/**
 * App-update drawer (About > Version): the current version rolls to the new
 * one in accent green once the drawer settles, the changelog shows below as
 * expandable lists, and a floating loading button downloads the APK and
 * then installs it. State (check result, download flags) lives in the caller;
 * [onButtonClick] runs the download/install flow.
 *
 * Up-to-date variant ([rollToGreen] = false): [title] replaces the heading,
 * the current-version subtext is hidden, and the version stays neutral
 * instead of rolling to the new one in green.
 */
@Composable
fun UpdateDrawerSheet(
    sheetState: MochiSheetState,
    currentVersion: String,
    latestTag: String?,
    changelogBody: String,
    downloading: Boolean,
    downloaded: Boolean,
    title: String = "Update available",
    showCurrentVersionSubtext: Boolean = true,
    rollToGreen: Boolean = true,
    emptyMessage: String = "No changelog available.",
    onButtonClick: () -> Unit,
) {
    // This drawer is hosted at the app root, outside the NavHost's
    // ProvideMochiOverscroll; without its own provider the sheet body falls
    // back to Android's default overscroll. (Same pattern as onboarding.)
    ProvideMochiOverscroll {
    BroDueSheet(state = sheetState) {
        AutoUnfocusOnPageChange(sheetState = sheetState)
        var sheetSettled by remember { mutableStateOf(false) }
        var settleStartTop by remember { mutableFloatStateOf(Float.NaN) }
        var settleLastTop by remember { mutableFloatStateOf(Float.NaN) }
        val density = LocalDensity.current
        val settleDeltaPx = with(density) { 1.dp.toPx() }
        val minTravelPx = with(density) { 100.dp.toPx() }
        LaunchedEffect(sheetState.isVisible) {
            if (sheetState.isVisible) {
                sheetSettled = false
                settleStartTop = Float.NaN
                settleLastTop = Float.NaN
            }
        }
        val settleModifier = Modifier.onGloballyPositioned { coords ->
            if (!sheetState.isVisible || sheetSettled) return@onGloballyPositioned
            val top = coords.positionInWindow().y
            if (settleStartTop.isNaN()) settleStartTop = top
            val previous = settleLastTop
            settleLastTop = top
            if (!previous.isNaN() && abs(top - settleStartTop) > minTravelPx && abs(top - previous) <= settleDeltaPx) {
                sheetSettled = true
            }
        }
        val targetParts = if (sheetSettled && rollToGreen) {
            versionParts(latestTag ?: currentVersion)
        } else {
            versionParts(currentVersion)
        }
        val versionColor by animateColorAsState(
            if (sheetSettled && rollToGreen) LocalIosPalette.current.green else MochiTheme.colorScheme.onSurface,
            animationSpec = tween(600),
            label = "updateVersionColor",
        )
        // Parsed here, outside the lazy scope (remember is not allowed inside
        // LazyListScope content).
        val changelogSections = remember(changelogBody) { parseChangelog(changelogBody) }
        val changelogRows = remember(changelogSections) { buildChangelogRows(changelogSections) }
        // When a recheck swaps in a newer changelog, blur-reveal the new content.
        val changelogBlur = remember { Animatable(1f) }
        LaunchedEffect(changelogBody) {
            changelogBlur.snapTo(0f)
            changelogBlur.animateTo(1f, tween(500))
        }
        Column(Modifier.fillMaxSize()) {
            Box(Modifier.weight(1f).fillMaxWidth()) {
                MochiLazySheetScaffold(
                    // Header in the scaffold slot: transparent at rest, scroll-edge
                    // fade only (no solid top bar).
                    header = {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        MochiSheetHeader(
                            title = title,
                            navigationIcon = { MochiBackButton(onClick = { sheetState.hide() }) },
                            actions = {
                                // GitHub button instead of OK: opens this version's
                                // release page on GitHub.
                                val context = LocalContext.current
                                MochiBarIconButton(
                                    onClick = {
                                        val releaseUrl = latestTag?.let { tag ->
                                            "https://github.com/Arun-Kaswan-x/BroDue/releases/tag/$tag"
                                        } ?: "https://github.com/Arun-Kaswan-x/BroDue/releases/latest"
                                        context.startActivity(
                                            Intent(Intent.ACTION_VIEW, Uri.parse(releaseUrl)),
                                        )
                                    },
                                    modifier = Modifier.semantics { contentDescription = "GitHub" },
                                    navId = "github",
                                    contentKey = "logo-github",
                                ) {
                                    Image(
                                        imageVector = com.akk.brodue.icons.ionicons.IonIcons.LogoGithub,
                                        contentDescription = null,
                                        colorFilter = ColorFilter.tint(LocalContentColor.current),
                                        modifier = Modifier.size(20.dp),
                                    )
                                }
                            },
                        )
                        // Current version as the header subtext, under the title
                        // (hidden in up-to-date mode).
                        if (showCurrentVersionSubtext) {
                            Text(
                                text = "v$currentVersion",
                                style = MochiTheme.textStyles.subhead,
                                color = MochiTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        }
                    },
                    modifier = Modifier.fillMaxSize(),
                    // Same gap between lists as the Settings page sections.
                    verticalArrangement = Arrangement.spacedBy(MochiListDefaults.SectionSpacing),
                ) {
                    item(key = "update-version") {
                        Column(
                            modifier = Modifier.fillMaxWidth().then(settleModifier),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            // Rolling new version: "v" prefix in the same large
                            // font, sized up from largeTitle (34sp) to 45sp bold.
                            val newVersionStyle = MochiTheme.textStyles.displayMedium.prominent()
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    "v",
                                    style = newVersionStyle,
                                    color = versionColor,
                                )
                                targetParts.forEachIndexed { index, part ->
                                    if (index > 0) {
                                        Text(
                                            ".",
                                            style = newVersionStyle,
                                            color = versionColor,
                                        )
                                    }
                                    MochiCounterText(
                                        value = part.toLong(),
                                        style = newVersionStyle,
                                        color = versionColor,
                                        format = { it.toString() },
                                    )
                                }
                            }
                        }
                    }
                    // Changelog as expandable lists: "###" headings are the column
                    // subtexts, "**bold**" changes expand to their description.
                    if (changelogRows.isEmpty()) {
                        item(key = "update-changelog") {
                            Text(
                                text = changelogBody.ifBlank { emptyMessage },
                                style = MochiTheme.textStyles.subhead,
                                color = MochiTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 16.dp)
                                    .mochiBlurReveal({ changelogBlur.value }, blur = 12.dp, rise = 10.dp),
                            )
                        }
                    } else {
                        changelogRows.forEachIndexed { index, row ->
                            when (row) {
                                is ChangelogSectionRow -> mochiListSection(
                                    key = "changelog-section-$index",
                                    header = row.heading,
                                ) {
                                    rows(row.items, key = { it.title }) { change ->
                                        ChangelogItemRow(change, blurProgress = { changelogBlur.value })
                                    }
                                }

                                is ChangelogImageRow -> item(key = "changelog-image-$index") {
                                    ChangelogPhoto(row.url, blurProgress = { changelogBlur.value })
                                }

                                is ChangelogTextRow -> item(key = "changelog-text-$index") {
                                    // Intro/closing lines directly in the drawer:
                                    // plain text, no card background, full lines.
                                    Text(
                                        text = row.text,
                                        style = MochiTheme.textStyles.subhead,
                                        color = MochiTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
                                            .mochiBlurReveal({ changelogBlur.value }, blur = 12.dp, rise = 10.dp),
                                    )
                                }
                            }
                        }
                    }
                    // Room so the changelog can scroll clear of the floating button
                    // (no button in up-to-date mode, so only a small inset is needed).
                    item(key = "update-bottom-spacer") {
                        Spacer(Modifier.height(if (rollToGreen) 96.dp else 16.dp))
                    }
                }
                // Floating over the changelog at the sheet bottom (hidden in
                // up-to-date mode: there is nothing to download).
                if (rollToGreen) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .zIndex(2f)
                        .navigationBarsPadding()
                        .padding(bottom = 16.dp),
                ) {
                    // Mochi loading-in-button pattern: Update -> spinner +
                    // Downloading -> Install (blur-crossfaded inside the button).
                    MochiButton(
                        onClick = onButtonClick,
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    ) {
                        val buttonKey = when {
                            downloading -> "downloading"
                            downloaded -> "install"
                            else -> "update"
                        }
                        MochiBlurCrossfade(buttonKey) { key ->
                            val on = MochiTheme.colorScheme.onPrimary
                            when (key) {
                                "downloading" -> Row(verticalAlignment = Alignment.CenterVertically) {
                                    MochiActivityIndicator(size = 18.dp, color = on)
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        "Downloading",
                                        color = on,
                                        style = MochiTheme.textStyles.bodyLarge.emphasized(),
                                        minFontScale = 0.99f,
                                    )
                                }

                                "install" -> Text(
                                    "Install",
                                    color = on,
                                    style = MochiTheme.textStyles.bodyLarge.emphasized(),
                                    minFontScale = 0.99f,
                                )

                                else -> Text(
                                    "Update",
                                    color = on,
                                    style = MochiTheme.textStyles.bodyLarge.emphasized(),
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
    }
}

// Emojis (pictographs, skin-tone modifiers, ZWJ/variation selectors) are
// stripped from the changelog before parsing.
private val changelogEmoji = Regex("[\\p{So}\\p{Sk}\\u200D\\uFE0F\\u20E3]")

private sealed interface ChangelogEntry
private data class ChangelogItem(val title: String, val description: String) : ChangelogEntry
private data class ChangelogImage(val url: String) : ChangelogEntry
private data class ChangelogText(val text: String) : ChangelogEntry
private data class ChangelogSection(val heading: String, val entries: List<ChangelogEntry>)

// One renderable lazy row in the drawer: a titled list card, a photo, or plain text.
private sealed interface ChangelogUiRow
private data class ChangelogSectionRow(
    val heading: String?,
    val items: List<ChangelogItem>,
) : ChangelogUiRow

private data class ChangelogImageRow(val url: String) : ChangelogUiRow

private data class ChangelogTextRow(val text: String) : ChangelogUiRow

// Groups section entries into cards, keeping photos in document order.
private fun buildChangelogRows(sections: List<ChangelogSection>): List<ChangelogUiRow> {
    val rows = mutableListOf<ChangelogUiRow>()
    for (section in sections) {
        var pending = mutableListOf<ChangelogItem>()
        var firstRun = true
        fun flush() {
            if (pending.isNotEmpty()) {
                rows += ChangelogSectionRow(
                    heading = if (firstRun) section.heading.ifBlank { null } else null,
                    items = pending,
                )
                pending = mutableListOf()
                firstRun = false
            }
        }
        for (entry in section.entries) {
            when (entry) {
                is ChangelogItem -> pending += entry
                is ChangelogImage -> {
                    flush()
                    rows += ChangelogImageRow(entry.url)
                }

                is ChangelogText -> {
                    flush()
                    rows += ChangelogTextRow(entry.text)
                }
            }
        }
        flush()
    }
    return rows
}

// Parses release-note markdown: "### X" headings become column subtexts
// (section headers), "**Title:** description" lines become expandable main
// changes with the text after the colon as the expandable description,
// IMAGE:<url> lines become photos in place, and plain lines outside any list
// (intro before the first heading, closing note after a blank line) stay
// plain text shown directly, without a card.
private fun parseChangelog(body: String): List<ChangelogSection> {
    val sections = mutableListOf<Pair<String, MutableList<ChangelogEntry>>>()
    fun sectionEntries(): MutableList<ChangelogEntry> =
        sections.lastOrNull()?.second ?: mutableListOf<ChangelogEntry>().also {
            sections += ("" to it)
        }
    val numberPrefix = Regex("^\\d+\\.\\s*")
    val boldTitle = Regex("^\\*\\*([^*]+)\\*\\*\\s*(.*)$")
    fun addText(entries: MutableList<ChangelogEntry>, clean: String, newParagraph: Boolean) {
        val last = entries.lastOrNull()
        if (last is ChangelogText) {
            val separator = if (newParagraph) "\n\n" else " "
            entries[entries.lastIndex] = last.copy(text = (last.text + separator + clean).trim())
        } else {
            entries += ChangelogText(clean)
        }
    }
    var afterBlankLine = false
    for (rawLine in body.lines()) {
        val line = rawLine.trim().replace(changelogEmoji, "").replace(Regex(" {2,}"), " ").trim()
        if (line.isEmpty()) {
            afterBlankLine = true
            continue
        }
        if (line.startsWith("<")) continue
        if (line.startsWith("###")) {
            sections += (line.trimStart('#').trim() to mutableListOf())
            afterBlankLine = false
            continue
        }
        if (line.startsWith("IMAGE:")) {
            val url = line.removePrefix("IMAGE:").trim()
            if (url.isNotEmpty()) sectionEntries() += ChangelogImage(url)
            afterBlankLine = false
            continue
        }
        val isItemStart = numberPrefix.containsMatchIn(line) || line.startsWith("- ") || line.startsWith("* ")
        val clean = line.replace(numberPrefix, "").removePrefix("- ").removePrefix("* ").trim()
        if (clean.isEmpty()) continue
        val bold = boldTitle.find(clean)
        if (bold != null) {
            val title = bold.groupValues[1].trim().trimEnd(':').trim()
            val description = bold.groupValues[2].trim().removePrefix(":").trim()
            sectionEntries() += ChangelogItem(title, description)
        } else if (isItemStart) {
            sectionEntries() += ChangelogItem(clean, "")
        } else if (sections.isEmpty() || sectionEntries().none { it is ChangelogItem }) {
            // Intro lines before the first list item: plain text shown directly.
            addText(sectionEntries(), clean, newParagraph = afterBlankLine)
        } else if (afterBlankLine) {
            // Paragraph after a blank line following items (closing note):
            // plain text shown directly, not part of the previous item.
            addText(sectionEntries(), clean, newParagraph = true)
        } else {
            // Continuation line of the previous change's description.
            val entries = sectionEntries()
            val lastIndex = entries.indexOfLast { it is ChangelogItem }
            if (lastIndex >= 0) {
                val last = entries[lastIndex] as ChangelogItem
                entries[lastIndex] = last.copy(
                    description = (last.description + " " + clean).trim(),
                )
            } else {
                entries += ChangelogItem(clean, "")
            }
        }
        afterBlankLine = false
    }
    return sections.filter { it.second.isNotEmpty() }.map { ChangelogSection(it.first, it.second) }
}

// One changelog change: tapping expands its description (room animation).
@Composable
private fun ChangelogItemRow(item: ChangelogItem, blurProgress: () -> Float = { 1f }) {
    var expanded by remember(item.title) { mutableStateOf(false) }
    val hasDescription = item.description.isNotBlank()
    val rotation by animateFloatAsState(
        if (expanded) 180f else 0f,
        spring(dampingRatio = 0.8f, stiffness = 400f),
        label = "changelogChevron",
    )
    Column(
        Modifier.fillMaxWidth().mochiBlurReveal(blurProgress, blur = 12.dp, rise = 10.dp),
        horizontalAlignment = Alignment.Start,
    ) {
        MochiListRow(
            title = item.title,
            trailing = if (hasDescription) {
                {
                    Box(
                        Modifier.graphicsLayer { rotationZ = rotation },
                        contentAlignment = Alignment.Center,
                    ) {
                        // Same tint as the Settings rows' chevron (list secondary color).
                        MochiIonicon(
                            "chevron-down",
                            size = 16.dp,
                            tint = MochiListDefaults.colors().secondary,
                        )
                    }
                }
            } else {
                null
            },
            onClick = if (hasDescription) {
                { expanded = !expanded }
            } else {
                null
            },
        )
        if (hasDescription) {
            MochiRoomVisibility(
                visible = expanded,
                modifier = Modifier.fillMaxWidth(),
                axis = MochiRoomAxis.Vertical,
            ) {
                // Spacing lives inside the content so no gap remains when collapsed.
                Text(
                    text = item.description,
                    style = MochiTheme.textStyles.subhead.copy(textAlign = TextAlign.Start),
                    color = MochiTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, bottom = 12.dp),
                )
            }
        }
    }
}

// Changelog image cache: decoded bitmaps in memory (instant on re-show) and
// the raw bytes on disk under cacheDir/changelog-images (survives restarts).
internal object ChangelogImageCache {
    private val memory = object : LruCache<String, androidx.compose.ui.graphics.ImageBitmap>(
        (Runtime.getRuntime().maxMemory() / 1024 / 8).toInt().coerceAtLeast(1024),
    ) {
        override fun sizeOf(key: String, value: androidx.compose.ui.graphics.ImageBitmap): Int =
            (value.width * value.height * 4 / 1024).coerceAtLeast(1)
    }

    fun get(url: String): androidx.compose.ui.graphics.ImageBitmap? = memory.get(url)

    fun put(url: String, bitmap: androidx.compose.ui.graphics.ImageBitmap) {
        memory.put(url, bitmap)
    }
}

private fun changelogDiskFile(context: Context, url: String): File {
    val hash = java.security.MessageDigest.getInstance("SHA-256")
        .digest(url.toByteArray(Charsets.UTF_8))
        .joinToString("") { "%02x".format(it) }
    return File(File(context.cacheDir, "changelog-images").apply { mkdirs() }, "$hash.img")
}

/**
 * Loads (and caches) a remote bitmap: memory cache first, then the disk cache,
 * then the network. Returns null on any failure. Safe to call from any
 * dispatcher; the disk/network work runs on IO.
 */
internal suspend fun loadCachedBitmap(context: Context, url: String): androidx.compose.ui.graphics.ImageBitmap? {
    ChangelogImageCache.get(url)?.let { return it }
    return withContext(kotlinx.coroutines.Dispatchers.IO) {
        runCatching {
            val file = changelogDiskFile(context, url)
            val decoded = if (file.exists() && file.length() > 0) {
                android.graphics.BitmapFactory.decodeFile(file.absolutePath)?.asImageBitmap()
            } else {
                val conn = (URL(url).openConnection() as HttpURLConnection).apply {
                    connectTimeout = 10_000
                    readTimeout = 30_000
                    setRequestProperty("User-Agent", "BroDue")
                }
                if (conn.responseCode !in 200..299) return@runCatching null
                val bytes = conn.inputStream.use { it.readBytes() }
                file.writeBytes(bytes)
                android.graphics.BitmapFactory.decodeByteArray(bytes, 0, bytes.size)?.asImageBitmap()
            }
            decoded?.also { ChangelogImageCache.put(url, it) }
        }.getOrNull()
    }
}

// A changelog photo: served straight from cache when available; otherwise the
// bitmap loads on a background thread (disk cache first, then network) and is
// cached. Shown at its natural aspect ratio; spinner placeholder meanwhile.
@Composable
private fun ChangelogPhoto(url: String, blurProgress: () -> Float = { 1f }) {
    val context = LocalContext.current
    var bitmap by remember(url) { mutableStateOf(ChangelogImageCache.get(url)) }
    LaunchedEffect(url) {
        if (bitmap != null) return@LaunchedEffect
        bitmap = loadCachedBitmap(context, url)
    }
    val bmp = bitmap
    if (bmp != null) {
        Image(
            bitmap = bmp,
            contentDescription = null,
            contentScale = androidx.compose.ui.layout.ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(bmp.width.toFloat() / bmp.height.toFloat())
                .clip(MochiRoundedRectangle(16.dp))
                .mochiBlurReveal(blurProgress, blur = 12.dp, rise = 10.dp),
        )
    } else {
        Box(
            modifier = Modifier.fillMaxWidth().height(160.dp)
                .mochiBlurReveal(blurProgress, blur = 12.dp, rise = 10.dp),
            contentAlignment = Alignment.Center,
        ) {
            MochiActivityIndicator(size = 24.dp)
        }
    }
}

// Latest release (tag, changelog body, APK asset URL) from the
// BroDue repository. Null on any failure.
internal fun fetchLatestRelease(): Triple<String, String, String?>? {
    val conn = (
        URL("https://api.github.com/repos/Arun-Kaswan-x/BroDue/releases/latest")
            .openConnection() as HttpURLConnection
        ).apply {
        connectTimeout = 10_000
        readTimeout = 10_000
        setRequestProperty("Accept", "application/vnd.github+json")
        setRequestProperty("User-Agent", "BroDue")
    }
    if (conn.responseCode !in 200..299) return null
    val json = conn.inputStream.bufferedReader().use { it.readText() }
    val tag = Regex("\"tag_name\"\\s*:\\s*\"([^\"]+)\"").find(json)?.groupValues?.get(1) ?: return null
    val rawBody = Regex("\"body\"\\s*:\\s*\"((?:[^\"\\\\]|\\\\.)*)\"").find(json)?.groupValues?.get(1) ?: ""
    val decoded = rawBody
        .replace("\\r\\n", "\n")
        .replace("\\n", "\n")
        .replace("\\t", "\t")
        .replace("\\\"", "\"")
        .replace("\\\\", "\\")
    // Keep images: turn markdown/HTML images into IMAGE:<url> lines the parser
    // renders as photos, then strip any remaining HTML tags.
    val withImages = decoded
        .replace(Regex("!\\[[^\\]]*\\]\\(([^)]+)\\)"), "IMAGE:$1")
        .replace(Regex("<img[^>]*src=\"([^\"]+)\"[^>]*>", RegexOption.IGNORE_CASE), "\nIMAGE:$1\n")
    val body = withImages
        .replace(Regex("<[^>]*>"), "\n")
        .replace(Regex("\n{3,}"), "\n\n")
        .trim()
    val apkUrl = Regex("\"browser_download_url\"\\s*:\\s*\"([^\"]+\\.apk)\"").find(json)?.groupValues?.get(1)
    return Triple(tag, body, apkUrl)
}

internal fun versionParts(v: String): List<Int> {
    val parts = v.trim().trimStart('v', 'V')
        .substringBefore('-').substringBefore('+')
        .split('.').map { it.filter(Char::isDigit).toIntOrNull() ?: 0 }
    return List(3) { parts.getOrElse(it) { 0 } }
}

internal fun isNewerVersion(latest: String, current: String): Boolean {
    val a = versionParts(latest)
    val b = versionParts(current)
    for (i in 0 until maxOf(a.size, b.size)) {
        val x = a.getOrElse(i) { 0 }
        val y = b.getOrElse(i) { 0 }
        if (x != y) return x > y
    }
    return false
}

// Downloads the release APK into the cache "updates" folder (FileProvider-shared).
internal fun downloadUpdateApk(context: Context, url: String): File {
    val dir = File(context.cacheDir, "updates").apply { mkdirs() }
    val file = File(dir, "brodue-update.apk")
    val conn = (URL(url).openConnection() as HttpURLConnection).apply {
        connectTimeout = 15_000
        readTimeout = 120_000
        setRequestProperty("User-Agent", "BroDue")
    }
    if (conn.responseCode !in 200..299) throw IOException("HTTP ${conn.responseCode}")
    conn.inputStream.use { input -> file.outputStream().use { input.copyTo(it) } }
    if (!file.exists() || file.length() == 0L) throw IOException("Empty download")
    return file
}

// Opens the system installer for a downloaded APK. Returns false when the
// user first has to allow installs (settings screen opened instead).
internal fun openUpdateInstaller(context: Context, file: File): Boolean {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && !context.packageManager.canRequestPackageInstalls()) {
        context.startActivity(
            Intent(
                Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                Uri.parse("package:${context.packageName}"),
            ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
        )
        return false
    }
    val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    context.startActivity(
        Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/vnd.android.package-archive")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
        },
    )
    return true
}
