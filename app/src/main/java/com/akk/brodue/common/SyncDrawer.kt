// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.akk.brodue.data.sync.SyncManager
import com.akk.brodue.model.Person
import com.akk.brodue.model.isSyncOwner
import kotlinx.coroutines.launch
import ui.feice.mochi.basic.MochiActivityIndicator
import ui.feice.mochi.basic.MochiAvatar
import ui.feice.mochi.basic.MochiBarIconButton
import ui.feice.mochi.basic.MochiButton
import ui.feice.mochi.basic.MochiButtonDefaults
import ui.feice.mochi.basic.MochiButtonStyle
import ui.feice.mochi.basic.MochiSheetHeader
import ui.feice.mochi.basic.MochiSheetState
import ui.feice.mochi.basic.MochiSkeleton
import ui.feice.mochi.basic.MochiTextFieldDefaults
import ui.feice.mochi.basic.Text
import ui.feice.mochi.effect.content.MochiBlurCrossfade
import ui.feice.mochi.icons.MochiIonicon
import ui.feice.mochi.list.MochiListCard
import ui.feice.mochi.list.MochiListLeadingStyle
import ui.feice.mochi.list.MochiListRow
import ui.feice.mochi.shape.MochiRoundedRectangle
import ui.feice.mochi.theme.MochiTheme

private fun memberBadge(member: SyncManager.MemberProfile): String = when {
    member.role == "owner" -> "Owner"
    (member.canCreate || member.editScope > 0) && member.canManageMembers -> "Writer · Manager"
    member.canCreate || member.editScope > 0 -> "Writer"
    member.canManageMembers -> "Manager"
    else -> "Viewer"
}

private fun memberInitials(member: SyncManager.MemberProfile): String =
    (member.name ?: member.email ?: "M")
        .trim().split(Regex("\\s+")).filter { it.isNotEmpty() }.take(2)
        .joinToString("") { it.first().uppercase() }
        .ifBlank { "M" }

/**
 * Six display-only code cells mirroring MochiCodeField's cell design.
 * Always renders six boxes: the joining code's characters, or "-" in a
 * cell when no code (or that position) is available. While [loading],
 * each of the six cells individually runs the Mochi skeleton shimmer.
 */
@Composable
private fun InviteCodeBoxes(code: String?, loading: Boolean = false) {
    val colors = MochiTextFieldDefaults.colors()
    val digitStyle = MochiTheme.textStyles.body.copy(
        fontSize = 26.sp,
        lineHeight = 32.sp,
        fontWeight = FontWeight.SemiBold,
        textAlign = TextAlign.Center,
    )
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        for (i in 0 until 6) {
            val ch = code?.getOrNull(i)
            MochiSkeleton(
                loading = loading,
                modifier = Modifier
                    .weight(1f)
                    .widthIn(max = 56.dp)
                    .height(56.dp),
                shape = MochiRoundedRectangle(14.dp),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(colors.container, MochiRoundedRectangle(14.dp)),
                    contentAlignment = Alignment.Center,
                ) {
                    // Blur-morph "-" into the code character when it arrives
                    // (and back when the code is disabled).
                    MochiBlurCrossfade(ch?.toString() ?: "-") { display ->
                        Text(
                            text = display,
                            style = digitStyle,
                            color = if (display == "-") {
                                MochiTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f)
                            } else {
                                MochiTheme.colorScheme.onSurface
                            },
                        )
                    }
                }
            }
        }
    }
}

/**
 * Sync drawer for a synced person ( People dropdown item ): the joining code
 * in six display boxes, Generate New Code / Disable buttons, and the list of
 * everyone joined to the group.
 */
@Composable
fun SyncDrawer(
    sheetState: MochiSheetState,
    person: Person,
) {
    val scope = rememberCoroutineScope()
    var members by remember(person.id) { mutableStateOf<List<SyncManager.MemberProfile>?>(null) }
    var loadFailed by remember(person.id) { mutableStateOf(false) }
    var inviteCode by remember(person.id) { mutableStateOf<String?>(null) }
    var inviteInfo by remember(person.id) { mutableStateOf<SyncManager.InviteInfo?>(null) }
    var generating by remember { mutableStateOf(false) }
    var disabling by remember { mutableStateOf(false) }

    fun reload() {
        members = null
        loadFailed = false
        scope.launch {
            val result = SyncManager.fetchMembers(person.id)
            if (result == null) loadFailed = true else members = result
            inviteInfo = SyncManager.fetchInviteInfo(person.id)
        }
    }
    LaunchedEffect(sheetState.isVisible, person.id) {
        if (sheetState.isVisible && members == null && !loadFailed) reload()
    }

    val shownCode = inviteCode ?: inviteInfo?.code
    // Local membership decides visibility instantly (no flash for viewers);
    // the server 403 additionally hides it if local flags are stale.
    val inviteAuthorized = (person.isSyncOwner || person.myCanManageMembers) && inviteInfo?.authorized != false
    val canDisable = (shownCode != null || inviteInfo?.active == true) && !generating && !disabling

    BroDueSheet(state = sheetState) {
        AutoUnfocusOnPageChange(sheetState = sheetState)
        Column(Modifier.fillMaxSize()) {
            MochiSheetHeader(
                title = "People",
                navigationIcon = {
                    MochiBarIconButton(
                        onClick = { sheetState.hide() },
                        modifier = Modifier.semantics { contentDescription = "Close" },
                    ) {
                        MochiIonicon("close")
                    }
                },
                actions = {
                    MochiBarIconButton(
                        onClick = { sheetState.hide() },
                        modifier = Modifier.semantics { contentDescription = "OK" },
                        colors = MochiButtonDefaults.colors(MochiButtonStyle.Filled),
                        navId = "done",
                        contentKey = "checkmark",
                    ) {
                        MochiIonicon("checkmark")
                    }
                },
            )
            LazyColumn(
                modifier = Modifier.weight(1f).navigationBarsPadding(),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 20.dp, vertical = 8.dp),
            ) {
                item {
                    // Join-code section is owner/manager only: viewers don't
                    // see the boxes or buttons at all (members list below stays).
                    if (inviteAuthorized) {
                    InviteCodeBoxes(code = shownCode, loading = inviteInfo == null && inviteCode == null)
                    Spacer(Modifier.height(14.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            MochiButton(
                                onClick = {
                                    generating = true
                                    scope.launch {
                                        val code = SyncManager.regenerateInvite(person.id)
                                        generating = false
                                        if (code != null) inviteCode = code
                                    }
                                },
                                enabled = !generating && !disabling,
                                modifier = Modifier.weight(1f),
                            ) {
                                MochiBlurCrossfade(generating) { busy ->
                                    if (busy) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            MochiActivityIndicator(size = 16.dp, color = MochiTheme.colorScheme.onPrimary)
                                            Spacer(Modifier.width(8.dp))
                                            Text("Generating", style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.Bold), minFontScale = 0.99f)
                                        }
                                    } else {
                                        Text("Generate New Code", style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.Bold), minFontScale = 0.99f)
                                    }
                                }
                            }
                            MochiButton(
                                onClick = {
                                    disabling = true
                                    scope.launch {
                                        val ok = SyncManager.disableInvite(person.id)
                                        disabling = false
                                        if (ok) {
                                            inviteCode = null
                                            inviteInfo = inviteInfo?.copy(active = false, code = null)
                                        }
                                    }
                                },
                                enabled = canDisable,
                                modifier = Modifier.weight(1f),
                                colors = MochiButtonDefaults.barColors(),
                            ) {
                                MochiBlurCrossfade(disabling) { busy ->
                                    if (busy) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            MochiActivityIndicator(size = 16.dp, color = MochiTheme.colorScheme.onSurfaceVariant)
                                            Spacer(Modifier.width(8.dp))
                                            Text("Disabling", style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.Bold), minFontScale = 0.99f)
                                        }
                                    } else {
                                        Text("Disable", style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.Bold), minFontScale = 0.99f)
                                    }
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(28.dp))
                    Text(
                        text = "Members in this group",
                        style = MochiTheme.textStyles.subhead.copy(fontWeight = FontWeight.SemiBold),
                        color = MochiTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(10.dp))
                }
                val currentMembers = members
                when {
                    loadFailed -> item {
                        Text(
                            text = "Couldn't load the people in this group.",
                            style = MochiTheme.textStyles.body,
                            color = MochiTheme.colorScheme.onSurfaceVariant,
                        )
                        Spacer(Modifier.height(12.dp))
                        MochiButton(onClick = { reload() }) {
                            Text("Try again", style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.Bold), minFontScale = 0.99f)
                        }
                        Spacer(Modifier.height(16.dp))
                    }
                    currentMembers?.isEmpty() == true -> item {
                        Text(
                            text = "No members yet.",
                            style = MochiTheme.textStyles.body,
                            color = MochiTheme.colorScheme.onSurfaceVariant,
                        )
                        Spacer(Modifier.height(16.dp))
                    }
                    else -> item {
                        MochiBlurCrossfade(currentMembers != null) { loaded ->
                            if (loaded && currentMembers != null) {
                        MochiListCard(modifier = Modifier.fillMaxWidth()) {
                            currentMembers.forEach { member ->
                                MochiListRow(
                                    title = "",
                                    titleTrailing = {
                                        Column(horizontalAlignment = Alignment.Start) {
                                            Text(
                                                text = member.name ?: member.email ?: "Member",
                                                style = MochiTheme.textStyles.subhead.copy(fontWeight = FontWeight.Bold),
                                                color = MochiTheme.colorScheme.onSurface,
                                                maxLines = 1,
                                            )
                                            if (!member.email.isNullOrBlank() && member.name != null) {
                                                Text(
                                                    text = member.email,
                                                    style = MochiTheme.textStyles.footnote,
                                                    color = MochiTheme.colorScheme.onSurfaceVariant,
                                                    maxLines = 1,
                                                )
                                            }
                                        }
                                    },
                                    trailing = {
                                        Text(
                                            text = memberBadge(member),
                                            style = MochiTheme.textStyles.footnote.copy(fontWeight = FontWeight.SemiBold),
                                            color = MochiTheme.colorScheme.primary,
                                            maxLines = 1,
                                        )
                                    },
                                    leadingStyle = MochiListLeadingStyle.Tile,
                                    leadingSize = 40.dp,
                                    leading = {
                                        Box {
                                            MochiAvatar(initials = memberInitials(member), size = 40.dp)
                                            if (!member.photoUrl.isNullOrBlank()) {
                                                AsyncImage(
                                                    model = member.photoUrl,
                                                    contentDescription = member.name,
                                                    contentScale = ContentScale.Crop,
                                                    modifier = Modifier.size(40.dp).clip(CircleShape),
                                                )
                                            }
                                        }
                                    },
                                )
                            }
                        }
                            } else {
                                Box(
                                    Modifier.fillMaxWidth().padding(vertical = 28.dp),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    MochiActivityIndicator(size = 22.dp, color = MochiTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                        Spacer(Modifier.height(16.dp))
                    }
                }
            }
        }
    }
}
