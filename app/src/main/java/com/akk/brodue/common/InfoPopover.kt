// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.akk.brodue.icons.ionicons.IonIcons
import ui.feice.mochi.basic.MochiButtonStyle
import ui.feice.mochi.basic.MochiDropdownDefaults
import ui.feice.mochi.basic.MochiIconButton
import ui.feice.mochi.basic.MochiOpenMode
import ui.feice.mochi.basic.MochiTrigger
import ui.feice.mochi.basic.MochiPopoverButton
import ui.feice.mochi.basic.Text
import ui.feice.mochi.theme.LocalContentColor
import ui.feice.mochi.theme.MochiTheme

/**
 * The app's default info button + popover (like [BetaDialog] for dialogs): an
 * info-circle icon button that opens a tip with a heading, body text, and a
 * close button. Only heading + description change per use case.
 */
@Composable
fun InfoPopoverButton(
    heading: String,
    description: String,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    MochiPopoverButton(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = modifier,
        popover = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Text(
                        text = heading,
                        style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.SemiBold),
                        color = MochiTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = description,
                        style = MochiTheme.textStyles.subhead,
                        color = MochiTheme.colorScheme.onSurfaceVariant,
                    )
                }
                MochiIconButton(
                    onClick = { expanded = false },
                    modifier = Modifier.semantics { contentDescription = "Close" },
                    style = MochiButtonStyle.Text,
                    size = 32.dp,
                ) {
                    Image(
                        imageVector = IonIcons.Close,
                        contentDescription = null,
                        colorFilter = ColorFilter.tint(MochiTheme.colorScheme.onSurfaceVariant),
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
        },
        colors = MochiDropdownDefaults.dropdownColors(
            buttonColor = Color.Transparent,
            buttonContentColor = MochiTheme.colorScheme.onSurface,
        ),
        behavior = MochiDropdownDefaults.behavior(
            openMode = MochiOpenMode.Cover,
            liquidCover = true,
            trigger = MochiTrigger.LongPress,
        ),
        buttonPadding = PaddingValues(0.dp),
        buttonMinHeight = 24.dp,
    ) {
        Image(
            imageVector = IonIcons.InformationCircleOutline,
            contentDescription = "About $heading",
            colorFilter = ColorFilter.tint(LocalContentColor.current),
            modifier = Modifier.size(18.dp),
        )
    }
}
