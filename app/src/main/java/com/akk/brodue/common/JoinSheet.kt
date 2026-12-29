// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.common

import android.content.Context
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.akk.brodue.data.PersonStore
import com.akk.brodue.data.TransactionStore
import com.akk.brodue.data.sync.SyncManager
import com.akk.brodue.model.Person
import com.akk.brodue.model.key
import com.akk.brodue.pages.formatAmountInput
import com.akk.brodue.pages.minorUnitsToAmount
import kotlinx.coroutines.launch
import ui.feice.mochi.basic.MochiActivityIndicator
import ui.feice.mochi.basic.MochiAvatar
import ui.feice.mochi.basic.MochiBarIconButton
import ui.feice.mochi.basic.MochiButton
import ui.feice.mochi.basic.MochiButtonDefaults
import ui.feice.mochi.basic.MochiButtonStyle
import ui.feice.mochi.basic.MochiSheetHeader
import ui.feice.mochi.basic.MochiSheetState
import ui.feice.mochi.basic.MochiTextFieldDefaults
import ui.feice.mochi.basic.Text
import ui.feice.mochi.icons.MochiIonicon
import ui.feice.mochi.shape.MochiRoundedRectangle
import ui.feice.mochi.ios.LocalIosPalette
import ui.feice.mochi.theme.MochiDefaults
import ui.feice.mochi.theme.MochiTheme

/**
 * Six-cell code entry mirroring MochiCodeField's cell design (14dp cells,
 * focus ring, error shake), but accepting letters + digits: MochiCodeField
 * itself hard-filters input to digits, which can't type our codes.
 */
@Composable
private fun AlphanumericCodeField(
    value: String,
    onValueChange: (String) -> Unit,
    onComplete: (String) -> Unit,
    enabled: Boolean = true,
    error: Boolean = false,
    shakeTrigger: Int = 0,
    modifier: Modifier = Modifier,
) {
    var focused by remember { mutableStateOf(false) }
    val colors = MochiTextFieldDefaults.colors()
    val density = LocalDensity.current
    val shake = remember { Animatable(0f) }
    LaunchedEffect(shakeTrigger) {
        if (shakeTrigger > 0) {
            for (x in listOf(-8f, 8f, -5f, 5f, 0f)) {
                shake.animateTo(x, tween(55))
            }
        }
    }
    val digitStyle = MochiTheme.textStyles.body.copy(
        fontSize = 26.sp,
        lineHeight = 32.sp,
        fontWeight = FontWeight.SemiBold,
        textAlign = TextAlign.Center,
    )
    BasicTextField(
        value = TextFieldValue(value, TextRange(value.length)),
        onValueChange = { v ->
            val filtered = v.text.uppercase().filter { it.isLetterOrDigit() }.take(6)
            if (filtered != value) {
                val completedNow = filtered.length == 6 && value.length < 6
                onValueChange(filtered)
                if (completedNow) onComplete(filtered)
            }
        },
        enabled = enabled,
        singleLine = true,
        textStyle = TextStyle(color = Color.Transparent),
        cursorBrush = SolidColor(Color.Transparent),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Ascii,
            capitalization = KeyboardCapitalization.Characters,
            imeAction = ImeAction.Done,
        ),
        modifier = modifier
            .fillMaxWidth()
            .onFocusChanged { focused = it.isFocused }
            .graphicsLayerShake(shake.value, density.density),
        decorationBox = { inner ->
            Box {
                Box(Modifier.matchParentSize().alpha(0f)) { inner() }
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    for (i in 0 until 6) {
                        val active = focused && enabled && (i == value.length || (value.length == 6 && i == 5))
                        val ch = value.getOrNull(i)
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .widthIn(max = 56.dp)
                                .heightIn(min = 56.dp)
                                .background(
                                    if (error) colors.errorContainer else colors.container,
                                    MochiRoundedRectangle(14.dp),
                                )
                                .border(
                                    width = 1.5.dp,
                                    color = when {
                                        error -> colors.error
                                        active -> colors.cursor
                                        else -> Color.Transparent
                                    },
                                    shape = MochiRoundedRectangle(14.dp),
                                ),
                            contentAlignment = Alignment.Center,
                        ) {
                            if (ch != null) {
                                Text(
                                    text = ch.toString(),
                                    style = digitStyle,
                                    color = MochiTheme.colorScheme.onSurface,
                                )
                            }
                        }
                    }
                }
            }
        },
    )
}

private fun Modifier.graphicsLayerShake(offsetDp: Float, density: Float): Modifier =
    this.then(
        Modifier.graphicsLayer { translationX = offsetDp * density },
    )

/**
 * Join-a-group sheet (from the Add Person drawer's Join button): enter the
 * 6-character code, preview the group (name, creator, net balance), then join.
 */
@Composable
fun JoinSheet(
    sheetState: MochiSheetState,
    onJoined: (Person) -> Unit,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var code by remember { mutableStateOf("") }
    var preview by remember { mutableStateOf<SyncManager.JoinPreview?>(null) }
    var errorText by remember { mutableStateOf<String?>(null) }
    var shakeTick by remember { mutableIntStateOf(0) }
    var checking by remember { mutableStateOf(false) }
    var joining by remember { mutableStateOf(false) }

    fun loadPreview() {
        if (checking || joining || code.length != 6) return
        checking = true
        errorText = null
        scope.launch {
            val result = SyncManager.previewJoin(code)
            checking = false
            if (result == null) {
                errorText = "That code doesn't look right. Check it and try again."
                shakeTick++
            } else {
                preview = result
            }
        }
    }

    fun joinGroup() {
        val found = preview ?: return
        if (joining) return
        joining = true
        errorText = null
        scope.launch {
            val personId = SyncManager.joinByCode(code)
            if (personId == null) {
                joining = false
                errorText = "Couldn't join this group. The code may have changed — ask for a new one."
                shakeTick++
                return@launch
            }
            val group = SyncManager.fetchSyncedGroup(personId)
            joining = false
            if (group == null) {
                errorText = "You joined, but the group couldn't be loaded. Please try again."
                return@launch
            }
            PersonStore.save(context, PersonStore.load(context).filter { it.id != group.person.id } + group.person)
            TransactionStore.save(context, group.person.key, group.entries)
            code = ""
            preview = null
            errorText = null
            onJoined(group.person)
        }
    }

    BroDueSheet(state = sheetState) {
        AutoUnfocusOnPageChange(sheetState = sheetState)
        Column(Modifier.fillMaxSize()) {
            MochiSheetHeader(
                title = "Join group",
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
            Column(
                Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .navigationBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 8.dp),
            ) {
                Text(
                    text = "Enter the 6-character joining code shared with you.",
                    style = MochiTheme.textStyles.body,
                    color = MochiTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(20.dp))
                AlphanumericCodeField(
                    value = code,
                    onValueChange = {
                        code = it
                        if (it.length < 6) preview = null
                        errorText = null
                    },
                    onComplete = { loadPreview() },
                    enabled = !checking && !joining,
                    error = errorText != null,
                    shakeTrigger = shakeTick,
                )
                errorText?.let { message ->
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = message,
                        style = MochiTheme.textStyles.body,
                        color = MochiTheme.colorScheme.error,
                    )
                }
                preview?.let { found ->
                    Spacer(Modifier.height(24.dp))
                    Text(
                        text = "Group found",
                        style = MochiTheme.textStyles.bodyLarge.copy(fontWeight = FontWeight.Bold),
                    )
                    Spacer(Modifier.height(10.dp))
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .background(MochiDefaults.groupedContainer(), MochiRoundedRectangle(16.dp))
                            .padding(16.dp),
                    ) {
                        Text(
                            text = found.groupName,
                            style = MochiTheme.textStyles.titleLarge.copy(fontWeight = FontWeight.Bold),
                            maxLines = 1,
                        )
                        Spacer(Modifier.height(12.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            val ownerInitials = (found.ownerName ?: "O")
                                .trim().split(Regex("\\s+")).filter { it.isNotEmpty() }.take(2)
                                .joinToString("") { it.first().uppercase() }.ifBlank { "O" }
                            Box {
                                MochiAvatar(initials = ownerInitials, size = 44.dp)
                                if (!found.ownerPhotoUrl.isNullOrBlank()) {
                                    AsyncImage(
                                        model = found.ownerPhotoUrl,
                                        contentDescription = found.ownerName,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.size(44.dp).clip(CircleShape),
                                    )
                                }
                            }
                            Spacer(Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = found.ownerName ?: "Owner",
                                    style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.Bold),
                                    maxLines = 1,
                                )
                                Text(
                                    text = "Created by",
                                    style = MochiTheme.textStyles.body,
                                    color = MochiTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                        Spacer(Modifier.height(14.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Current balance",
                                style = MochiTheme.textStyles.body,
                                color = MochiTheme.colorScheme.onSurfaceVariant,
                            )
                            Spacer(Modifier.weight(1f))
                            val absText = formatAmountInput(minorUnitsToAmount(kotlin.math.abs(found.balanceMinor)))
                            Text(
                                text = if (found.balanceMinor < 0) "-${found.currency}$absText" else "${found.currency}$absText",
                                style = MochiTheme.textStyles.bodyLarge.copy(fontWeight = FontWeight.Bold),
                                color = when {
                                    found.balanceMinor > 0 -> LocalIosPalette.current.green
                                    found.balanceMinor < 0 -> LocalIosPalette.current.red
                                    else -> MochiTheme.colorScheme.onSurface
                                },
                            )
                        }
                    }
                    if (found.alreadyMember) {
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = "You're already in this group.",
                            style = MochiTheme.textStyles.body,
                            color = MochiTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                Spacer(Modifier.height(28.dp))
                MochiButton(
                    onClick = { loadPreview() },
                    enabled = code.length == 6 && !checking && !joining,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    if (checking) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            MochiActivityIndicator(size = 16.dp, color = MochiTheme.colorScheme.onPrimary)
                            Spacer(Modifier.width(8.dp))
                            Text("Checking", style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.Bold), minFontScale = 0.99f)
                        }
                    } else {
                        Text(
                            text = if (preview == null) "Continue" else "Check again",
                            style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.Bold),
                            minFontScale = 0.99f,
                        )
                    }
                }
                if (preview != null) {
                    Spacer(Modifier.height(10.dp))
                    MochiButton(
                        onClick = { joinGroup() },
                        enabled = !checking && !joining,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        if (joining) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                MochiActivityIndicator(size = 16.dp, color = MochiTheme.colorScheme.onPrimary)
                                Spacer(Modifier.width(8.dp))
                                Text("Joining", style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.Bold), minFontScale = 0.99f)
                            }
                        } else {
                            Text(
                                text = if (preview?.alreadyMember == true) "Open group" else "Join group",
                                style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.Bold),
                                minFontScale = 0.99f,
                            )
                        }
                    }
                }
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}
