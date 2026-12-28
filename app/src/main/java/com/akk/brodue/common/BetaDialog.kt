// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.unit.dp
import com.akk.brodue.icons.ionicons.IonIcons
import kotlinx.collections.immutable.persistentListOf
import ui.feice.mochi.basic.MochiDialog
import ui.feice.mochi.basic.MochiDialogDefaults
import ui.feice.mochi.basic.MochiDialogAction
import ui.feice.mochi.basic.MochiDialogActionRole
import ui.feice.mochi.shape.MochiRoundedRectangle
import ui.feice.mochi.theme.MochiTheme

/**
 * The app's default dialog for beta programs/options (same design as mochi's
 * photo-access dialog): a 64dp primary-container icon tile at the top, heading,
 * description, and OK / Revert actions. Only heading + description change per use.
 *
 * [onOk] runs for OK, [onRevert] runs for Revert; both dismiss the dialog.
 * Outside tap / back dismisses without either action (like Cancel).
 *
 * For three-button variants (e.g. Merge / Replace / Cancel), use
 * [RestoreChoiceDialog] in this file instead.
 */
@Composable
fun BetaDialog(
    visible: Boolean,
    heading: String,
    description: String,
    onDismiss: () -> Unit,
    onOk: () -> Unit,
    onRevert: () -> Unit,
) {
    val cs = MochiTheme.colorScheme
    MochiDialog(
        visible = visible,
        onDismissRequest = onDismiss,
        title = heading,
        message = description,
            colors = MochiDialogDefaults.colors(container = MochiTheme.colorScheme.surfaceContainerLowest, message = MochiTheme.colorScheme.onSurfaceVariant),
        icon = {
            // Same tile as the demo AppIcon: 64dp, 16dp corner, primary container,
            // filled glyph at 60% in onPrimaryContainer.
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(cs.primaryContainer, MochiRoundedRectangle(16.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Image(
                    imageVector = IonIcons.Flask,
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(cs.onPrimaryContainer),
                    modifier = Modifier.size(38.4.dp),
                )
            }
        },
        actions = persistentListOf(
            MochiDialogAction(
                label = "OK",
                role = MochiDialogActionRole.Primary,
                onClick = {
                    onDismiss()
                    onOk()
                },
            ),
            MochiDialogAction(
                label = "Revert",
                role = MochiDialogActionRole.Cancel,
                onClick = {
                    onDismiss()
                    onRevert()
                },
            ),
        ),
    )
}

/**
 * Three-button variant of the beta dialog (Merge / Replace / Cancel), same tile
 * design, used when restoring a backup over existing data.
 */
@Composable
fun RestoreChoiceDialog(
    visible: Boolean,
    heading: String,
    description: String,
    onDismiss: () -> Unit,
    onMerge: () -> Unit,
    onReplace: () -> Unit,
) {
    val cs = MochiTheme.colorScheme
    MochiDialog(
        visible = visible,
        onDismissRequest = onDismiss,
        title = heading,
        message = description,
        colors = MochiDialogDefaults.colors(
            container = MochiTheme.colorScheme.surfaceContainerLowest,
            message = MochiTheme.colorScheme.onSurfaceVariant,
        ),
        icon = {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(cs.primaryContainer, MochiRoundedRectangle(16.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Image(
                    imageVector = IonIcons.CloudDownloadOutline,
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(cs.onPrimaryContainer),
                    modifier = Modifier.size(38.4.dp),
                )
            }
        },
        actions = persistentListOf(
            MochiDialogAction(
                label = "Merge",
                role = MochiDialogActionRole.Primary,
                holdToConfirm = true,
                onClick = {
                    onMerge()
                    onDismiss()
                },
            ),
            MochiDialogAction(
                label = "Replace",
                holdToConfirm = true,
                onClick = {
                    onReplace()
                    onDismiss()
                },
            ),
            MochiDialogAction(
                label = "Cancel",
                role = MochiDialogActionRole.Cancel,
                onClick = { onDismiss() },
            ),
        ),
    )
}
