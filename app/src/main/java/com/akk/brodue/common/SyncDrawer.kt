// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.common

import androidx.compose.foundation.Image
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.akk.brodue.auth.AuthManager
import com.akk.brodue.data.PersonStore
import com.akk.brodue.data.sync.SyncManager
import com.akk.brodue.data.sync.SyncStatus
import com.akk.brodue.icons.ionicons.IonIcons
import com.akk.brodue.model.Person
import com.akk.brodue.model.isSyncOwner
import kotlinx.collections.immutable.persistentListOf
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import ui.feice.mochi.basic.MochiActivityIndicator
import ui.feice.mochi.basic.MochiAvatar
import ui.feice.mochi.navigation.MochiBackButton
import ui.feice.mochi.basic.MochiBarButton
import ui.feice.mochi.basic.MochiBarIconButton
import ui.feice.mochi.basic.MochiButton
import ui.feice.mochi.basic.MochiButtonDefaults
import ui.feice.mochi.basic.MochiButtonStyle
import ui.feice.mochi.basic.MochiDialog
import ui.feice.mochi.basic.MochiDialogAction
import ui.feice.mochi.basic.MochiDialogActionRole
import ui.feice.mochi.basic.MochiDialogDefaults
import ui.feice.mochi.basic.MochiSegmentedControl
import ui.feice.mochi.basic.MochiSheetHeader
import ui.feice.mochi.basic.MochiSheetState
import ui.feice.mochi.basic.MochiSkeleton
import ui.feice.mochi.basic.MochiSwitch
import ui.feice.mochi.basic.MochiTextFieldDefaults
import ui.feice.mochi.basic.MochiToastHost
import ui.feice.mochi.basic.Text
import ui.feice.mochi.basic.rememberMochiToastState
import ui.feice.mochi.effect.content.MochiBlurCrossfade
import ui.feice.mochi.effect.content.MochiBlurTransitions
import ui.feice.mochi.effect.content.MochiBlurVisibility
import ui.feice.mochi.icons.MochiIonicon
import ui.feice.mochi.ios.LocalIosPalette
import ui.feice.mochi.list.MochiListCard
import ui.feice.mochi.list.MochiListLeadingStyle
import ui.feice.mochi.list.MochiListRow
import ui.feice.mochi.navigation.MochiNavHost
import ui.feice.mochi.navigation.rememberMochiNavigator
import ui.feice.mochi.shape.MochiRoundedRectangle
import ui.feice.mochi.theme.MochiTheme

private const val SyncRootRoute = "sync-root"
private const val MemberRoute = "member-detail"

private fun memberRoleName(member: SyncManager.MemberProfile): String = when {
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
 * Member detail page (owner taps a member in the People list): large profile
 * picture, name, email; Role segmented control (Viewer / Editor) revealing
 * all editor powers; changes apply only on Save; Remove from Group pinned
 * at the bottom.
 */
@Composable
private fun MemberDetailContent(
    personId: String,
    member: SyncManager.MemberProfile,
    onFinished: () -> Unit,
    toastState: ui.feice.mochi.basic.MochiToastState,
) {
    val scope = rememberCoroutineScope()
    val palette = LocalIosPalette.current
    var segment by remember(member.uid) {
        mutableIntStateOf(if (member.canCreate || member.editScope > 0 || member.canManageMembers) 1 else 0)
    }
    var canCreate by remember(member.uid) { mutableStateOf(member.canCreate) }
    var editScope by remember(member.uid) { mutableIntStateOf(member.editScope) }
    var canManage by remember(member.uid) { mutableStateOf(member.canManageMembers) }
    var saving by remember { mutableStateOf(false) }
    var removing by remember { mutableStateOf(false) }
    var saveButtonWidthPx by remember { mutableIntStateOf(0) }
    val density = LocalDensity.current
    var showRemoveConfirm by remember { mutableStateOf(false) }

    val isEditor = segment == 1
    val targetCreate = isEditor && canCreate
    val targetScope = if (isEditor) editScope else 0
    val targetManage = isEditor && canManage
    val hasChanges = targetCreate != member.canCreate ||
        targetScope != member.editScope ||
        targetManage != member.canManageMembers

    Column(Modifier.fillMaxSize()) {
        MochiSheetHeader(
            title = "Member",
            navigationIcon = {
                MochiBackButton()
            },
            actions = {
                // Loading state while saving: same pill (measured width and
                // colors as Save), spinner centered inside it.
                val saveButtonColors = if (hasChanges) {
                    MochiButtonDefaults.colors(MochiButtonStyle.Filled)
                } else {
                    MochiButtonDefaults.barColors()
                }
                // Shell text stays real (so it morphs with the button across
                // pages); only its color fades out while the spinner blurs in.
                val saveTextAlpha by animateFloatAsState(if (saving) 0f else 1f, tween(150))
                // Static shell (morphs with the People page's OK via navId):
                // only its content crossfades — "Save" text blurs out, then
                // the spinner blurs in, reading as text turning to loading.
                Box(contentAlignment = Alignment.Center) {
                    // Invisible measuring copy: captures the exact Save width.
                    MochiBarButton(
                        text = "Save",
                        onClick = {},
                        enabled = false,
                        colors = saveButtonColors,
                        modifier = Modifier
                            .alpha(0f)
                            .onGloballyPositioned { if (it.size.width > 0) saveButtonWidthPx = it.size.width },
                    )
                    MochiBarButton(
                        text = "Save",
                        onClick = {
                            if (!saving && !removing && hasChanges) {
                                saving = true
                                scope.launch {
                                    val ok = SyncManager.updateMemberPermissions(
                                        personId = personId,
                                        memberUid = member.uid,
                                        canCreate = targetCreate,
                                        editScope = targetScope,
                                        canManageMembers = targetManage,
                                    )
                                    if (ok) {
                                        toastState.show(title = "Saved", durationMillis = 2500)
                                        // Keep saving=true while popping so the exit
                                        // element is the loading pill, which morphs
                                        // into the People page's OK button. Reset
                                        // after the morph so reopening never sticks.
                                        onFinished()
                                        delay(600)
                                        saving = false
                                    } else {
                                        saving = false
                                        toastState.show(title = "Couldn't save - try again", durationMillis = 3500)
                                    }
                                }
                            }
                        },
                        enabled = saving || (hasChanges && !removing),
                        colors = saveButtonColors.copy(content = saveButtonColors.content.copy(alpha = saveTextAlpha)),
                        modifier = Modifier
                            .then(
                                if (saveButtonWidthPx > 0) {
                                    Modifier.width(with(density) { saveButtonWidthPx.toDp() })
                                } else {
                                    Modifier
                                },
                            )
                            .semantics { contentDescription = if (saving) "Saving" else "Save" },
                        navId = "save",
                    )
                    MochiBlurCrossfade(saving, transition = MochiBlurTransitions.Subtle, contentAlignment = Alignment.Center) { isSaving ->
                        if (isSaving) {
                            MochiActivityIndicator(
                                size = 18.dp,
                                color = if (hasChanges) Color.White else MochiTheme.colorScheme.onSurfaceVariant,
                            )
                        } else {
                            Box(Modifier.size(18.dp))
                        }
                    }
                }
            },
        )
        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
        ) {
            Spacer(Modifier.height(16.dp))
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Box {
                    MochiAvatar(initials = memberInitials(member), size = 120.dp)
                    if (!member.photoUrl.isNullOrBlank()) {
                        AsyncImage(
                            model = member.photoUrl,
                            contentDescription = member.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.size(120.dp).clip(CircleShape),
                        )
                    }
                }
            }
            Spacer(Modifier.height(14.dp))
            Text(
                text = member.name ?: member.email ?: "Member",
                style = MochiTheme.textStyles.titleLarge.copy(fontWeight = FontWeight.Bold, textAlign = TextAlign.Center),
                color = MochiTheme.colorScheme.onSurface.copy(alpha = 0.75f),
                modifier = Modifier.fillMaxWidth(),
                maxLines = 1,
            )
            if (!member.email.isNullOrBlank() && member.name != null) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = member.email,
                    style = MochiTheme.textStyles.footnote.copy(textAlign = TextAlign.Center),
                    color = MochiTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 1,
                )
            }
            if (member.role != "owner") {
            Spacer(Modifier.height(28.dp))
            Text(
                text = "Role",
                style = MochiTheme.textStyles.subhead.copy(fontWeight = FontWeight.SemiBold),
                color = MochiTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(8.dp))
            MochiSegmentedControl(
                selectedIndex = segment,
                onSelect = { index ->
                    segment = index
                    // First switch to Editor (no powers yet): default to the
                    // standard writer preset; toggles below remain editable.
                    if (index == 1 && !canCreate && editScope == 0 && !canManage) {
                        canCreate = true
                        editScope = 2
                    }
                },
                items = persistentListOf("Viewer", "Editor"),
                modifier = Modifier.fillMaxWidth(),
            )
            MochiBlurVisibility(
                isEditor,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column {
                    Spacer(Modifier.height(18.dp))
                    MochiListCard(modifier = Modifier.fillMaxWidth()) {
                        MochiListRow(
                            title = "Manage members",
                            trailing = {
                                MochiSwitch(checked = canManage, onCheckedChange = { canManage = it })
                            },
                        )
                        MochiListRow(
                            title = "Add entries",
                            trailing = {
                                MochiSwitch(checked = canCreate, onCheckedChange = { canCreate = it })
                            },
                        )
                        Column(
                            Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                        ) {
                            Text(
                                text = "Edit entries",
                                style = MochiTheme.textStyles.body,
                                color = MochiTheme.colorScheme.onSurface,
                            )
                            Spacer(Modifier.height(10.dp))
                            MochiSegmentedControl(
                                selectedIndex = editScope,
                                onSelect = { editScope = it },
                                items = persistentListOf("None", "Own only", "All"),
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }
                }
            }
            }
            Spacer(Modifier.height(24.dp))
        }
        if (member.role != "owner") {
        MochiButton(
            onClick = { showRemoveConfirm = true },
            enabled = !saving && !removing,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(bottom = 16.dp)
                .navigationBarsPadding(),
            colors = MochiButtonDefaults.colors(MochiButtonStyle.Tonal).copy(
                container = palette.red.copy(alpha = 0.15f),
                content = palette.red,
                pressedContainer = palette.red.copy(alpha = 0.22f),
            ),
        ) {
            Text(
                text = if (removing) "Removing…" else "Remove from Group",
                style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.Bold),
                minFontScale = 0.99f,
            )
        }
        }
    }
    if (showRemoveConfirm) {
        MochiDialog(
            visible = true,
            onDismissRequest = { showRemoveConfirm = false },
            title = "Remove from group?",
            message = "\"${member.name ?: member.email ?: "This member"}\" will be removed from this group and lose access to its entries.",
            colors = MochiDialogDefaults.colors(container = MochiTheme.colorScheme.surfaceContainerLowest, message = MochiTheme.colorScheme.onSurfaceVariant),
            actions = persistentListOf(
                MochiDialogAction(
                    label = "Cancel",
                    role = MochiDialogActionRole.Cancel,
                    onClick = { showRemoveConfirm = false },
                ),
                MochiDialogAction(
                    label = "Remove",
                    role = MochiDialogActionRole.Destructive,
                    holdToConfirm = true,
                    onClick = {
                        showRemoveConfirm = false
                        removing = true
                        scope.launch {
                            val ok = SyncManager.removeMember(personId, member.uid)
                            removing = false
                            if (ok) {
                                onFinished()
                            } else {
                                toastState.show(title = "Couldn't remove - try again", durationMillis = 3500)
                            }
                        }
                    },
                ),
            ),
        )
    }
}

/**
 * Sync drawer for a synced person ( People dropdown item ): the joining code
 * in six display boxes, Generate New Code / Disable buttons, and the list of
 * everyone joined to the group. Owners can tap a member to open its detail
 * page (role + editor powers, Save, Remove from Group).
 */
@Composable
fun SyncDrawer(
    sheetState: MochiSheetState,
    person: Person,
    onPersonUpdated: (Person) -> Unit = {},
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var shareAsMeSaving by remember { mutableStateOf(false) }
    val currentUid = AuthManager.currentAccount()?.uid
    var members by remember(person.id) { mutableStateOf<List<SyncManager.MemberProfile>?>(null) }
    var loadFailed by remember(person.id) { mutableStateOf(false) }
    var inviteCode by remember(person.id) { mutableStateOf<String?>(null) }
    var inviteInfo by remember(person.id) { mutableStateOf<SyncManager.InviteInfo?>(null) }
    var generating by remember { mutableStateOf(false) }
    var disabling by remember { mutableStateOf(false) }
    var selectedMember by remember { mutableStateOf<SyncManager.MemberProfile?>(null) }
    val syncNav = rememberMochiNavigator(SyncRootRoute)
    val syncToast = rememberMochiToastState()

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

    BroDueSheet(
        state = sheetState,
        navigator = syncNav,
        onDismiss = { if (syncNav.canPop) syncNav.popTo(0) },
    ) {
        AutoUnfocusOnPageChange(navigator = syncNav, sheetState = sheetState)
        MochiToastHost(state = syncToast)
        MochiNavHost(syncNav) { route ->
            when (route) {
                MemberRoute -> {
                    val member = selectedMember
                    if (member != null) {
                        MemberDetailContent(
                            personId = person.id,
                            member = member,
                            onFinished = {
                                reload()
                                syncNav.pop()
                            },
                            toastState = syncToast,
                        )
                    }
                }
                else -> {
                    Column(Modifier.fillMaxSize()) {
                        MochiSheetHeader(
                            title = "Members",
                            navigationIcon = {
                                // Same navId as the detail page's back button:
                                // mochi morphs close <-> chevron across pages.
                                MochiBarIconButton(
                                    onClick = { sheetState.hide() },
                                    modifier = Modifier.semantics { contentDescription = "Close" },
                                    navId = "mochi.back",
                                    contentKey = "close",
                                ) {
                                    MochiIonicon("close")
                                }
                            },
                            actions = {
                                // Shares navId with the detail page's Save/loading
                                // pill: morphs with it across page transitions.
                                MochiBarIconButton(
                                    onClick = { sheetState.hide() },
                                    modifier = Modifier.semantics { contentDescription = "OK" },
                                    colors = MochiButtonDefaults.colors(MochiButtonStyle.Filled),
                                    navId = "save",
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
                                                    Text("New Code", style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.Bold), minFontScale = 0.99f)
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
                                if (person.isSyncOwner) {
                                    Spacer(Modifier.height(16.dp))
                                    MochiListCard(modifier = Modifier.fillMaxWidth()) {
                                        MochiListRow(
                                            title = "Share as Me",
                                            titleTrailing = {
                                                InfoPopoverButton(
                                                    heading = "Share as Me",
                                                    description = "When this is on, everyone who joined this group sees your account name and profile picture instead of the group name in their app. Only you, the owner, can change this.",
                                                )
                                            },
                                            trailing = {
                                                MochiSwitch(
                                                    checked = person.sharedAsMe,
                                                    enabled = !shareAsMeSaving,
                                                    onCheckedChange = { value ->
                                                        shareAsMeSaving = true
                                                        scope.launch {
                                                            val updated = person.copy(sharedAsMe = value)
                                                            val result = SyncManager.updatePersonDetails(context, updated)
                                                            shareAsMeSaving = false
                                                            if (result.status == SyncStatus.SYNCED) {
                                                                val saved = updated.copy(
                                                                    syncVersion = result.version.coerceAtLeast(person.syncVersion),
                                                                )
                                                                PersonStore.save(
                                                                    context,
                                                                    PersonStore.load(context).map { if (it.id == saved.id) saved else it },
                                                                )
                                                                onPersonUpdated(saved)
                                                                syncToast.show(title = "Saved", durationMillis = 2500)
                                                            } else {
                                                                syncToast.show(title = "Couldn't update - try again", durationMillis = 3500)
                                                            }
                                                        }
                                                    },
                                                )
                                            },
                                        )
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
                                        text = "Couldn't load the members in this group.",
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
                                    MochiBlurCrossfade(currentMembers != null, modifier = Modifier.fillMaxWidth()) { loaded ->
                                        if (loaded && currentMembers != null) {
                                            MochiListCard(modifier = Modifier.fillMaxWidth()) {
                                                currentMembers.forEach { member ->
                                                    MochiListRow(
                                                        title = "",
                                                        onClick = if (person.isSyncOwner) {
                                                            {
                                                                selectedMember = member
                                                                syncNav.pushOnce(MemberRoute)
                                                            }
                                                        } else {
                                                            {
                                                                syncToast.show(title = memberRoleName(member), durationMillis = 2000)
                                                            }
                                                        },
                                                        titleTrailing = {
                                                            Column(
                                                                horizontalAlignment = Alignment.Start,
                                                                modifier = Modifier.offset(x = (-6).dp),
                                                            ) {
                                                                Row(verticalAlignment = Alignment.CenterVertically) {
                                                                    Text(
                                                                        text = member.name ?: member.email ?: "Member",
                                                                        style = MochiTheme.textStyles.subhead.copy(fontWeight = FontWeight.Bold),
                                                                        color = MochiTheme.colorScheme.onSurface.copy(alpha = 0.75f),
                                                                        maxLines = 1,
                                                                    )
                                                                    if (member.uid == currentUid) {
                                                                        Spacer(Modifier.width(5.dp))
                                                                        Text(
                                                                            text = "(you)",
                                                                            style = MochiTheme.textStyles.footnote,
                                                                            color = MochiTheme.colorScheme.onSurfaceVariant,
                                                                            maxLines = 1,
                                                                        )
                                                                    }
                                                                }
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
                                                            // Icon-only role: key = owner, pencil = writer,
                                                            // people = manager, person-circle = viewer.
                                                            Row(
                                                                verticalAlignment = Alignment.CenterVertically,
                                                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                                                            ) {
                                                                if (member.role == "owner") {
                                                                    Image(
                                                                        imageVector = IonIcons.PersonCircleOutline,
                                                                        contentDescription = "Owner",
                                                                        colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(MochiTheme.colorScheme.primary),
                                                                        modifier = Modifier.size(19.dp),
                                                                    )
                                                                } else {
                                                                    val isWriter = member.canCreate || member.editScope > 0
                                                                    if (isWriter) {
                                                                        Image(
                                                                            imageVector = IonIcons.CreateOutline,
                                                                            contentDescription = "Writer",
                                                                            colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(
                                                                                if (MochiTheme.colorScheme.isDark) {
                                                                                    Color(0xFFE8B93C).copy(alpha = 0.8f)
                                                                                } else {
                                                                                    Color(0xFF8A6D00).copy(alpha = 0.85f)
                                                                                },
                                                                            ),
                                                                            modifier = Modifier.size(19.dp),
                                                                        )
                                                                    }
                                                                    if (member.canManageMembers) {
                                                                        Image(
                                                                            imageVector = IonIcons.PeopleOutline,
                                                                            contentDescription = "Manager",
                                                                            colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(MochiTheme.colorScheme.primary),
                                                                            modifier = Modifier.size(19.dp),
                                                                        )
                                                                    }
                                                                    // Viewer: no icon.
                                                                }
                                                            }
                                                        },
                                                        leadingStyle = MochiListLeadingStyle.Tile,
                                                        leadingSize = 34.dp,
                                                        leading = {
                                                            Box {
                                                                MochiAvatar(initials = memberInitials(member), size = 34.dp)
                                                                if (!member.photoUrl.isNullOrBlank()) {
                                                                    AsyncImage(
                                                                        model = member.photoUrl,
                                                                        contentDescription = member.name,
                                                                        contentScale = ContentScale.Crop,
                                                                        modifier = Modifier.size(34.dp).clip(CircleShape),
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
        }
    }
}
