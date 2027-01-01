// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.common

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.withFrameNanos
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.foundation.text.BasicText
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.akk.brodue.model.Category
import java.text.DateFormat
import java.util.Date
import java.util.Locale
import com.akk.brodue.pages.AmountField
import kotlinx.collections.immutable.persistentListOf
import ui.feice.mochi.anim.MochiMotionTokens
import ui.feice.mochi.basic.MochiAlign
import ui.feice.mochi.basic.MochiAvatar
import ui.feice.mochi.basic.MochiActivityIndicator
import ui.feice.mochi.basic.MochiBarButton
import ui.feice.mochi.basic.MochiButton
import ui.feice.mochi.basic.MochiDialog
import ui.feice.mochi.basic.MochiDialogDefaults
import ui.feice.mochi.basic.MochiDialogAction
import ui.feice.mochi.basic.MochiDialogActionRole
import ui.feice.mochi.basic.MochiBarGroup
import ui.feice.mochi.basic.MochiBarGroupItem
import ui.feice.mochi.basic.MochiBarIconButton
import ui.feice.mochi.basic.MochiButtonDefaults
import ui.feice.mochi.basic.MochiButtonStyle
import ui.feice.mochi.basic.MochiChip
import ui.feice.mochi.basic.MochiChipDefaults
import ui.feice.mochi.basic.MochiChipGroup
import ui.feice.mochi.basic.MochiDropdownDefaults
import ui.feice.mochi.basic.MochiIconButton
import ui.feice.mochi.basic.MochiOpenMode
import ui.feice.mochi.basic.MochiPopoverButton
import ui.feice.mochi.basic.MochiSheetHeader
import ui.feice.mochi.basic.MochiSegmentedControl
import ui.feice.mochi.basic.MochiSegmentedDefaults
import ui.feice.mochi.basic.MochiSheetScaffold
import androidx.compose.ui.text.font.FontWeight
import ui.feice.mochi.basic.Text
import ui.feice.mochi.basic.MochiTextField
import ui.feice.mochi.effect.content.MochiBlurCrossfade
import ui.feice.mochi.effect.content.MochiBlurText
import ui.feice.mochi.effect.content.MochiBlurTransitions
import ui.feice.mochi.effect.content.MochiBlurVisibility
import ui.feice.mochi.effect.content.MochiMorphIcon
import ui.feice.mochi.icons.MochiIonicon
import ui.feice.mochi.icons.rememberMochiIonicon
import ui.feice.mochi.list.MochiListRow
import ui.feice.mochi.list.MochiListSection
import ui.feice.mochi.picker.MochiCalendar
import ui.feice.mochi.picker.MochiDate
import ui.feice.mochi.picker.MochiDateFieldDefaults
import ui.feice.mochi.picker.MochiDateFieldColors
import ui.feice.mochi.picker.MochiDateSelection
import ui.feice.mochi.picker.MochiTime
import ui.feice.mochi.picker.MochiTimePicker
import ui.feice.mochi.theme.LocalContentColor
import ui.feice.mochi.theme.MochiDefaults
import ui.feice.mochi.theme.MochiIcon
import ui.feice.mochi.theme.MochiTheme

@Composable
fun TransactionSheetPage(
    sheetType: String,
    amount: String,
    note: String,
    date: MochiDate,
    time: MochiTime,
    canReset: Boolean,
    sendColor: Color,
    receiveColor: Color,
    currencySymbol: String,
    visibleCategories: List<Category>,
    selectedCategory: Category?,
    onClose: () -> Unit,
    onReset: () -> Unit,
    onSave: () -> Unit,
    onAmountChange: (String) -> Unit,
    onNoteChange: (String) -> Unit,
    onDateChange: (MochiDate) -> Unit,
    onTimeChange: (MochiTime) -> Unit,
    onCategorySelect: (Category?) -> Unit,
    onAddCategory: () -> Unit,
    amountModifier: Modifier = Modifier,
    noteModifier: Modifier = Modifier,
    readOnly: Boolean = false,
    showReset: Boolean = true,
    alwaysShowSelectedCategory: Boolean = false,
    onDelete: () -> Unit = {},
    onEdit: (() -> Unit)? = null,
    onExitEdit: (TransactionSheetOriginal) -> Unit = {},
    savedAtMillis: Long? = null,
    authorName: String = "",
    authorPhotoUrl: String = "",
    headerTitle: String? = null,
    entryPersonName: String? = null,
    debugNotificationTitle: String? = null,
    debugNotificationPhotoUrl: String = "",
    showTypeSegment: Boolean = false,
    onTypeChange: (String) -> Unit = {},
    // True while a synced entry is being saved to the database: the header
    // Save button swaps to its loading (spinner) state until the save lands.
    saving: Boolean = false,
) {
    // Capture the original values on entering edit mode; Save is only clickable once something actually changed.
    var original by remember { mutableStateOf<TransactionSheetOriginal?>(null) }
    var discardDialog by remember { mutableStateOf(false) }
    var deleteDialog by remember { mutableStateOf(false) }
    LaunchedEffect(readOnly) {
        original = if (readOnly) null else TransactionSheetOriginal(amount, note, date, time, selectedCategory, sheetType)
    }
    val dirty = original?.let {
        it.amount != amount ||
            it.note != note ||
            it.date != date ||
            it.time != time ||
            it.selectedCategory != selectedCategory ||
            it.type != sheetType
    } == true
    val parsedAmount = amount.trim().replace(",", "").toDoubleOrNull() ?: 0.0
    val hasAmount = parsedAmount > 0.0
    // Send/Receive: active when the amount is anything except empty/zero. Entry drawer: also needs a change.
    val canSave = if (onEdit != null) dirty && hasAmount else hasAmount
    // In edit mode Back does not close the drawer, it only exits editing; if something changed, confirm with MochiDialog first.
    val inEditMode = onEdit != null && !readOnly
    fun handleBack() {
        if (saving) return
        val snapshot = original ?: return
        // Save inactive = nothing to save: exit editing immediately; otherwise confirm first.
        if (canSave) discardDialog = true else onExitEdit(snapshot)
    }
    val saveColors = if (canSave) {
        MochiButtonDefaults.colors(MochiButtonStyle.Filled).copy(
            container = if (sheetType == "Send") sendColor else receiveColor,
            content = Color.White,
            pressedContainer = Color.Transparent,
            glow = (if (sheetType == "Send") sendColor else receiveColor).copy(alpha = 0.24f),
        )
    } else {
        MochiButtonDefaults.barColors()
    }
    MochiSheetScaffold(
        header = {
            Box(Modifier.fillMaxWidth()) {
            MochiSheetHeader(
                title = if (showTypeSegment) "" else headerTitle ?: sheetType.ifBlank { "Transaction" },
                navigationIcon = {
                    MochiBarGroup(navId = "transaction.nav.group") {
                        MochiBarGroupItem(
                            onClick = { if (inEditMode) handleBack() else onClose() },
                            modifier = Modifier.semantics {
                                contentDescription = if (inEditMode) "Back" else "Close"
                            },
                            navId = "mochi.back",
                            contentKey = null,
                            width = 40.dp,
                        ) {
                            // On entering edit mode, close converts into the mochi default back icon,
                            // using mochi's blur animation (MochiBlurCrossfade blur-replace).
                            MochiBlurCrossfade(inEditMode, contentAlignment = Alignment.Center) { editing ->
                                if (editing) {
                                    MochiDefaultBackIconRendered()
                                } else {
                                    MochiIonicon("close")
                                }
                            }
                        }
                        // Delete button placed exactly like the reset button in Send/Receive:
                        // MochiBarGroupItem + MochiIonicon inside MochiBlurVisibility, with mochi blur morph in/out.
                        // Opens a hold-to-confirm dialog; not deleted instantly.
                        MochiBlurVisibility(inEditMode, contentAlignment = Alignment.Center) {
                            MochiBarGroupItem(
                                onClick = { deleteDialog = true },
                                modifier = Modifier.semantics { contentDescription = "Delete" },
                                navId = "transaction.delete",
                                contentKey = "trash",
                                width = 36.dp,
                            ) {
                                MochiIonicon("trash")
                            }
                        }
                        MochiBlurVisibility(showReset && canReset, contentAlignment = Alignment.Center) {
                            MochiBarGroupItem(
                                onClick = onReset,
                                modifier = Modifier.semantics { contentDescription = "Reset" },
                                navId = "transaction.reset",
                                contentKey = "refresh",
                                width = 36.dp,
                            ) {
                                MochiIonicon("refresh")
                            }
                        }
                    }
                },
                actions = {
                    var saveButtonWidthPx by remember { mutableIntStateOf(0) }
                    val density = LocalDensity.current
                    // Icon button <=> Save: width and background morph together with the content (MochiBlurCrossfade interpolates old/new sizes).
                    MochiBlurCrossfade(readOnly, transition = MochiBlurTransitions.Subtle, contentAlignment = Alignment.Center) { locked ->
                        if (locked) {
                            // No Edit affordance at all when this user cannot
                            // edit the entry (viewer / other writer's entry).
                            if (onEdit != null) {
                                MochiBarIconButton(
                                    onClick = { onEdit.invoke() },
                                    modifier = Modifier.semantics { contentDescription = "Edit" },
                                    navId = "edit",
                                    contentKey = "create",
                                ) {
                                    MochiIonicon("create")
                                }
                            } else {
                                // No Edit affordance by role: OK fills the slot.
                                MochiBarIconButton(
                                    onClick = onClose,
                                    modifier = Modifier.semantics { contentDescription = "OK" },
                                    colors = MochiButtonDefaults.colors(MochiButtonStyle.Filled),
                                    navId = "done",
                                    contentKey = "checkmark",
                                ) {
                                    MochiIonicon("checkmark")
                                }
                            }
                        } else {
                            // One static button shell (measured Save width, Save
                            // colors): only its content blur-crossfades — the
                            // "Save" text blurs away and the spinner blurs in,
                            // so it reads as the text turning into the loading.
                            val buttonModifier = Modifier
                                .then(
                                    if (saveButtonWidthPx > 0) {
                                        Modifier.width(with(density) { saveButtonWidthPx.toDp() })
                                    } else {
                                        Modifier
                                    },
                                )
                                .onGloballyPositioned { saveButtonWidthPx = it.size.width }
                                .semantics { contentDescription = if (saving) "Saving" else "Save" }
                            MochiButton(
                                onClick = { if (!saving) onSave() },
                                enabled = true,
                                style = MochiButtonStyle.Filled,
                                colors = saveColors,
                                minHeight = MochiButtonDefaults.BarItemSize,
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 0.dp),
                                modifier = buttonModifier,
                            ) {
                                MochiBlurCrossfade(saving, transition = MochiBlurTransitions.Subtle, contentAlignment = Alignment.Center) { isSaving ->
                                    if (isSaving) {
                                        MochiActivityIndicator(
                                            size = 18.dp,
                                            color = if (canSave) Color.White else MochiTheme.colorScheme.onSurfaceVariant,
                                        )
                                    } else {
                                        Text(
                                            text = "Save",
                                            style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.Bold),
                                            color = if (canSave) Color.White else MochiTheme.colorScheme.onSurfaceVariant,
                                            minFontScale = 0.99f,
                                        )
                                    }
                                }
                            }
                        }
                    }
                },
            )
            // Segment control in place of the header title (entry drawers): switches
            // Send/Receive, interactive only in edit mode.
            if (showTypeSegment) {
                // Receive first, Send second; the selected segment carries a very light accent tint.
                val accent = if (sheetType == "Receive") receiveColor else sendColor
                val thumbBase = MochiTheme.colorScheme.run { if (isDark) surfaceBright else surfaceContainerLowest }
                MochiSegmentedControl(
                    selectedIndex = if (sheetType == "Receive") 0 else 1,
                    onSelect = { index ->
                        if (!readOnly) onTypeChange(if (index == 0) "Receive" else "Send")
                    },
                    items = persistentListOf("Receive", "Send"),
                    colors = MochiSegmentedDefaults.colors(
                        thumb = accent.copy(alpha = 0.07f).compositeOver(thumbBase),
                        selectedContent = accent,
                    ),
                    modifier = Modifier.align(Alignment.TopCenter).padding(top = 16.dp).width(190.dp),
                )
            }
            }
        },
    ) {
        // Whose entry this is (Logs drawer): centered avatar + name under the header.
        entryPersonName?.let { personName ->
            val initials = avatarInitials(personName)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
            ) {
                MochiAvatar(initials = initials, size = 32.dp)
                Spacer(Modifier.width(10.dp))
                Text(
                    text = personName,
                    style = MochiTheme.textStyles.bodyLarge.copy(
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                    ),
                    color = MochiTheme.colorScheme.onSurface,
                    maxLines = 1,
                )
            }
        }
        // Debug only (see DebugEntryNotification.kt): preview the entry
        // notification for the entry being viewed or edited.
        if (readOnly || onEdit != null) {
            Spacer(Modifier.height(12.dp))
            DebugEntryNotificationButton(
                title = entryPersonName ?: debugNotificationTitle ?: headerTitle ?: sheetType.ifBlank { "Transaction" },
                isReceive = sheetType == "Receive",
                amountText = currencySymbol + amount.trim(),
                note = note,
                photoUrl = debugNotificationPhotoUrl,
            )
        }
        ReadOnlyWrap(readOnly) {
            AmountField(
                value = amount,
                onValueChange = { onAmountChange(com.akk.brodue.pages.sanitizeAmount(it)) },
                currencySymbol = currencySymbol,
                amountModifier = amountModifier,
            )
        }
        androidx.compose.foundation.layout.Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(5.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                MochiBlurText(
                    text = "Category",
                    style = MochiTheme.textStyles.subhead,
                    color = MochiTheme.colorScheme.onSurfaceVariant,
                )
                // The + always stays in place; transparent and non-clickable when read-only, fades in on edit.
                val addAlpha by animateFloatAsState(
                    targetValue = if (readOnly) 0f else 1f,
                    animationSpec = MochiMotionTokens.Control,
                    label = "addCategoryAlpha",
                )
                MochiIconButton(
                    onClick = onAddCategory,
                    enabled = !readOnly,
                    modifier = Modifier
                        .alpha(addAlpha)
                        .semantics { contentDescription = "Add Category" },
                    size = MochiChipDefaults.Height,
                    style = MochiButtonStyle.Tonal,
                    colors = MochiButtonDefaults.colors(MochiButtonStyle.Tonal).copy(
                        container = Color.Transparent,
                        pressedContainer = Color.Transparent,
                        disabledContainer = Color.Transparent,
                        outline = Color.Transparent,
                        content = MochiTheme.colorScheme.onSurfaceVariant,
                        disabledContent = MochiTheme.colorScheme.onSurfaceVariant,
                    ),
                ) {
                    MochiIonicon("add", size = 18.dp, tint = MochiTheme.colorScheme.onSurfaceVariant)
                }
            }
            ReadOnlyWrap(readOnly) {
                // Exact match on saved name + icon; a selected category not in the visible list gets its own chip.
                fun isSelected(category: Category): Boolean =
                    selectedCategory?.let { it.name == category.name && it.icon == category.icon } == true
                // Base the extra chip on the saved value (original snapshot while editing, else current),
                // so changing the selection in edit mode does NOT instantly remove it.
                val extraBase = original?.selectedCategory ?: selectedCategory
                val extraSelected = if (alwaysShowSelectedCategory) {
                    extraBase?.takeIf { sel -> visibleCategories.none { it.name == sel.name && it.icon == sel.icon } }
                } else {
                    null
                }
                MochiChipGroup(wrap = true, contentPadding = PaddingValues(0.dp)) {
                    visibleCategories.forEach { category ->
                        MochiChip(
                            label = category.name,
                            selected = isSelected(category),
                            onClick = {
                                // Read-only: never change the saved selection (the wrap overlay
                                // can miss chip corners that overflow its bounds).
                                if (!readOnly) {
                                    onCategorySelect(if (isSelected(category)) null else category)
                                }
                            },
                            leadingIcon = { CategoryIcon(category.icon, size = 16.dp) },
                        )
                    }
                    extraSelected?.let { category ->
                        MochiChip(
                            label = category.name,
                            selected = isSelected(category),
                            onClick = {
                                // Read-only: never change the saved selection (the wrap overlay
                                // can miss chip corners that overflow its bounds).
                                if (!readOnly) {
                                    onCategorySelect(if (isSelected(category)) null else category)
                                }
                            },
                            leadingIcon = { CategoryIcon(category.icon, size = 16.dp) },
                        )
                    }
                }
            }
        }
        MochiListSection {
            MochiListRow(
                title = "Date",
                trailing = {
                    ReadOnlyWrap(readOnly) {
                        CoverDateField(date = date, onDateChange = onDateChange)
                    }
                },
            )
            MochiListRow(
                title = "Time",
                trailing = {
                    ReadOnlyWrap(readOnly) {
                        CoverTimeField(time = time, onTimeChange = onTimeChange)
                    }
                },
            )
        }
        ReadOnlyWrap(readOnly) {
            MochiTextField(
                value = note,
                onValueChange = { onNoteChange(it.take(100)) },
                placeholder = "Note",
                singleLine = false,
                maxLength = 100,
                modifier = noteModifier,
            )
        }
        // Entry author (profile picture + name) above the saved timestamp.
        if (authorName.isNotBlank()) {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Avatar blur-morphs when the displayed identity changes
                    // (e.g. author -> last editor after a save).
                    MochiBlurCrossfade(authorPhotoUrl.ifBlank { authorName }) {
                        if (authorPhotoUrl.isNotBlank()) {
                            AsyncImage(
                                model = authorPhotoUrl,
                                contentDescription = authorName,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.size(20.dp).clip(CircleShape),
                            )
                        } else {
                            Box(
                                Modifier
                                    .size(20.dp)
                                    .background(MochiDefaults.fill(), CircleShape),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = authorName.trim().firstOrNull()?.uppercase() ?: "?",
                                    style = MochiTheme.textStyles.footnote.copy(fontSize = 9.sp, fontWeight = FontWeight.Bold),
                                    color = MochiTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                    Spacer(Modifier.width(6.dp))
                    // Same Mochi blur text treatment as the timestamp below.
                    MochiBlurText(
                        text = authorName,
                        style = MochiTheme.textStyles.footnote,
                        color = MochiTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
        // Real saved date and time (entry's timereal), plain small text at the very bottom,
        // in the device default date and time format.
        savedAtMillis?.let { savedAt ->
            val savedAtText = remember(savedAt) {
                val locale = Locale.getDefault()
                val dateText = DateFormat.getDateInstance(DateFormat.MEDIUM, locale).format(Date(savedAt))
                val timeText = DateFormat.getTimeInstance(DateFormat.SHORT, locale).format(Date(savedAt))
                "$dateText \u2022 $timeText"
            }
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                // Mochi blur morph text: animates when the saved time changes on Save.
                MochiBlurText(
                    text = savedAtText,
                    style = MochiTheme.textStyles.footnote,
                    color = MochiTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }

    // When returning while editing, confirm unsaved changes first: Back only closes the dialog, Discard exits editing without saving.
    MochiDialog(
        visible = discardDialog,
        onDismissRequest = { discardDialog = false },
        title = "Discard changes?",
        message = "You have unsaved changes.",
            colors = MochiDialogDefaults.colors(container = MochiTheme.colorScheme.surfaceContainerLowest, message = MochiTheme.colorScheme.onSurfaceVariant),
        actions = persistentListOf(
            MochiDialogAction(
                label = "Back",
                role = MochiDialogActionRole.Cancel,
                onClick = { discardDialog = false },
            ),
            MochiDialogAction(
                label = "Discard",
                role = MochiDialogActionRole.Destructive,
                onClick = {
                    discardDialog = false
                    original?.let { onExitEdit(it) }
                },
            ),
        ),
    )

    // Delete entry confirmation: not deleted instantly; hold-to-confirm delete button.
    MochiDialog(
        visible = deleteDialog,
        onDismissRequest = { deleteDialog = false },
        title = "Delete entry?",
        message = "You can't undo this.",
            colors = MochiDialogDefaults.colors(container = MochiTheme.colorScheme.surfaceContainerLowest, message = MochiTheme.colorScheme.onSurfaceVariant),
        actions = persistentListOf(
            MochiDialogAction(
                label = "Cancel",
                role = MochiDialogActionRole.Cancel,
                onClick = { deleteDialog = false },
            ),
            MochiDialogAction(
                label = "Delete",
                role = MochiDialogActionRole.Destructive,
                holdToConfirm = true,
                onClick = {
                    deleteDialog = false
                    onDelete()
                },
            ),
        ),
    )
}

/** Blocks interaction with the content for the read-only entry sheet, without changing its look. */
@Composable
private fun ReadOnlyWrap(readOnly: Boolean, content: @Composable () -> Unit) {
    if (!readOnly) {
        content()
        return
    }
    Box {
        content()
        Box(
            Modifier
                .matchParentSize()
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = {},
                ),
        )
    }
}

/** Snapshot of the values taken when editing starts; used to detect unsaved changes. */
data class TransactionSheetOriginal(
    val amount: String,
    val note: String,
    val date: MochiDate,
    val time: MochiTime,
    val selectedCategory: Category?,
    val type: String = "",
)

/**
 * Mochi's own default back chevron, rendered exactly as `MochiBackButton` does:
 * `MochiIcon("chevron-left")` at 22dp with its fallback canvas path
 * (points at 58%/22%, 30%/50%, 58%/78% of the box, 2dp round stroke).
 */
@Composable
private fun MochiDefaultBackIconRendered() {
    val color = LocalContentColor.current
    MochiIcon("chevron-left", Modifier.size(22.dp), tint = color) { slot ->
        androidx.compose.foundation.layout.Spacer(
            slot.drawWithCache {
                val path = androidx.compose.ui.graphics.Path().apply {
                    moveTo(size.width * 0.58f, size.height * 0.22f)
                    lineTo(size.width * 0.30f, size.height * 0.5f)
                    lineTo(size.width * 0.58f, size.height * 0.78f)
                }
                val stroke = androidx.compose.ui.graphics.drawscope.Stroke(
                    2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round,
                )
                onDrawBehind { drawPath(path, color, style = stroke) }
            },
        )
    }
}

// Date/time fields with Cover popover behavior. MochiDateField/MochiTimeField hardcode a
// Detach popover internally with no behavior parameter, so these replicate them from the
// public picker pieces with identical chip styling, widths and popover paddings.
@Composable
private fun CoverDateField(date: MochiDate, onDateChange: (MochiDate) -> Unit) {
    var open by remember { mutableStateOf(false) }
    val format = MochiDateFieldDefaults.dateFormatter()
    val text = remember(date, format) { format(date) }
    CoverFieldButton(
        text = text,
        open = open,
        onOpenChange = { open = it },
        width = 344.dp,
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
    ) {
        MochiCalendar(
            selection = MochiDateSelection.Single(date),
            onSelectionChange = { selection ->
                (selection as? MochiDateSelection.Single)?.date?.let(onDateChange)
            },
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun CoverTimeField(time: MochiTime, onTimeChange: (MochiTime) -> Unit) {
    var open by remember { mutableStateOf(false) }
    val format = MochiDateFieldDefaults.timeFormatter()
    val text = remember(time, format) { format(time) }
    CoverFieldButton(
        text = text,
        open = open,
        onOpenChange = { open = it },
        width = 260.dp,
        contentPadding = PaddingValues(12.dp),
    ) {
        MochiTimePicker(time, onTimeChange, Modifier.fillMaxWidth())
    }
}

@Composable
private fun CoverFieldButton(
    text: String,
    open: Boolean,
    onOpenChange: (Boolean) -> Unit,
    width: Dp,
    contentPadding: PaddingValues,
    popover: @Composable ColumnScope.() -> Unit,
) {
    val colors = MochiDateFieldDefaults.colors()
    val contentColor by animateColorAsState(
        if (open) colors.activeContent else colors.content,
        label = "dateTimeFieldContent",
    )
    // Same chip fill as mochi's fields: translucent container composited over the grouped background.
    val chip = if (colors.container.alpha > 0f && colors.container.alpha < 1f) {
        colors.container.compositeOver(MochiDefaults.groupedContainer().copy(alpha = 1f))
    } else {
        colors.container
    }
    MochiPopoverButton(
        expanded = open,
        onExpandedChange = onOpenChange,
        popover = popover,
        width = width,
        contentPadding = contentPadding,
        colors = MochiDropdownDefaults.dropdownColors(
            buttonColor = chip,
            buttonContentColor = colors.content,
        ),
        // Cover all: the picker panel grows out of the field itself, liquid cover like other dropdowns.
        behavior = MochiDropdownDefaults.behavior(
            openMode = MochiOpenMode.Cover,
            align = MochiAlign.End,
            liquidCover = true,
        ),
        buttonPadding = MochiDateFieldDefaults.ContentPadding,
        buttonMinHeight = 34.dp,
    ) {
        MochiBlurCrossfade(text, transition = MochiBlurTransitions.Replace, contentAlignment = Alignment.CenterStart) { value ->
            BasicText(
                value,
                style = MochiTheme.textStyles.body,
                color = { contentColor },
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
