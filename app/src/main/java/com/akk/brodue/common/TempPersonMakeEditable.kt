// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.common

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.akk.brodue.data.PersonStore
import com.akk.brodue.data.Transaction
import com.akk.brodue.data.TransactionStore
import com.akk.brodue.icons.ionicons.IonIcons
import com.akk.brodue.model.Person
import com.akk.brodue.model.key
import kotlinx.collections.immutable.persistentListOf
import ui.feice.mochi.basic.MochiDialog
import ui.feice.mochi.basic.MochiDialogAction
import ui.feice.mochi.basic.MochiDialogActionRole
import ui.feice.mochi.basic.MochiDialogDefaults
import ui.feice.mochi.basic.Text
import ui.feice.mochi.effect.elastic.mochiPressDeform
import ui.feice.mochi.effect.glass.MochiBackdrop
import ui.feice.mochi.effect.glass.MochiGlassSurface
import ui.feice.mochi.theme.MochiGlassDefaults
import ui.feice.mochi.theme.MochiTheme
import java.util.UUID

/**
 * THE TEMP-PERSON "MAKE EDITABLE" RULE — everything for this feature lives
 * in this file so it can be found and changed in one place.
 *
 * A temp person is a frozen detached copy ([Person.frozen] = true): fully
 * viewable locally, but nothing may be added, edited, or deleted, and it can
 * never be re-synced. To let the user keep using the data as a normal local
 * person again, the Person page footer shows the floating
 * [MakeEditableButton] instead of the Send/Receive buttons. Tapping it asks
 * for confirmation, then:
 *
 * 1. The current temp person is ARCHIVED (archived = true). It stays frozen
 *    and read-only in Archived (Logs drawer) with all of its sync/writer
 *    data intact, and can never be unarchived into an editable state.
 *    The button is hidden (and the conversion refused) for an already
 *    archived temp person, so it can never spawn duplicate copies.
 * 2. A COPY is created as a regular offline, un-synced person:
 *    - same name, mobile, currency, and favorite flag;
 *    - brand-new person id (it is a different local person from now on);
 *    - every entry copied with the same amounts/dates/notes/categories;
 *    - ALL sync and writer details stripped (see [strippedEntry] and the
 *      default Person fields used for the copy): no createdBy/updatedBy
 *      uids, no writer names/photos, no owner name/photo, no role or
 *      permissions, no sync cursor, not frozen, not archived.
 *    - entry ids are kept: they are local-only identifiers, unique within
 *      the copy's own store, with no server meaning once unsynced.
 * 3. The caller is handed the copy (via onMadeEditable) so it can swap the
 *    open page to the new editable person.
 *
 * To change what the copy keeps or strips, edit [makeEditableCopy] /
 * [strippedEntry] below — nothing else needs to change.
 */
object TempPersonCopy {

    /**
     * Archives [source] (which must currently be stored as frozen) and
     * creates the clean editable copy described above. Returns the copy,
     * or null when [source] is not a stored frozen person.
     */
    fun makeEditableCopy(context: Context, source: Person): Person? {
        val people = PersonStore.load(context)
        val stored = people.firstOrNull { it.id == source.id } ?: return null
        if (!stored.frozen || stored.archived) return null

        val entries = TransactionStore.load(context, stored.key)

        // The copy: a brand-new regular offline person (all sync/writer
        // fields left at their local-only defaults).
        val copy = Person(
            name = stored.name,
            mobile = stored.mobile,
            currency = stored.currency,
            archived = false,
            favorite = stored.favorite,
            id = UUID.randomUUID().toString(),
        )

        // The original temp person: archived, everything else untouched.
        val archivedOriginal = stored.copy(archived = true)

        PersonStore.save(
            context,
            people.map { if (it.id == stored.id) archivedOriginal else it } + copy,
        )
        TransactionStore.save(context, copy.key, entries.map { strippedEntry(it) })
        return copy
    }

    /** One copied entry with every writer detail removed. */
    private fun strippedEntry(tx: Transaction): Transaction = tx.copy(
        createdBy = "",
        createdByName = "",
        createdByPhotoUrl = "",
        updatedBy = "",
        updatedByName = "",
        updatedByPhotoUrl = "",
    )
}

/**
 * Floating "Make Editable" button for temp (frozen) persons, shown in the
 * Person page footer where Send/Receive would normally be. Opens the
 * confirmation dialog; confirming runs [TempPersonCopy.makeEditableCopy]
 * and reports the new editable copy through [onMadeEditable].
 *
 * Styling mirrors the Send/Receive footer buttons: same glass [backdrop]
 * (pass the scaffold backdrop captured on the Person page), the background
 * tinted in the accent color (theme primary) at the same strength as
 * Send/Receive, and the icon-to-text gap of MochiButton's content row
 * (8.dp, as on the Favorite button in the info drawer).
 */
@Composable
fun MakeEditableButton(
    person: Person,
    backdrop: MochiBackdrop? = null,
    onMadeEditable: (Person) -> Unit,
) {
    if (!person.frozen || person.archived) return
    val context = LocalContext.current
    var showConfirm by remember(person.id) { mutableStateOf(false) }
    val interaction = remember { MutableInteractionSource() }
    val accent = MochiTheme.colorScheme.primary
    val glass = (MochiTheme.materials.controlGlass ?: MochiGlassDefaults.Regular).copy(
        tint = accent.copy(alpha = 0.12f),
        adaptive = false,
        fallback = accent.copy(alpha = 0.12f),
    )

    MochiGlassSurface(
        backdrop = backdrop,
        material = glass,
        cornerRadius = null,
        interactionSource = interaction,
        modifier = Modifier
            .padding(bottom = 33.dp)
            .height(56.dp)
            .semantics { contentDescription = "Make Editable" }
            .mochiPressDeform(scale = 1.08f)
            .clickable(interaction, indication = null) { showConfirm = true },
        contentAlignment = Alignment.Center,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(horizontal = 20.dp),
        ) {
            Image(
                imageVector = IonIcons.CreateOutline,
                contentDescription = null,
                colorFilter = ColorFilter.tint(accent),
                modifier = Modifier.size(22.dp),
            )
            Text(
                text = "Make Editable",
                style = MochiTheme.textStyles.subhead.copy(fontWeight = FontWeight.Bold),
                color = accent,
            )
        }
    }

    if (showConfirm) {
        MochiDialog(
            visible = true,
            onDismissRequest = { showConfirm = false },
            title = "Make editable?",
            message = "\"${person.name}\" is a read-only detached copy. It will be archived, and a clean editable copy will be created on this device with the same entries (writer and sync details removed).",
            colors = MochiDialogDefaults.colors(
                container = MochiTheme.colorScheme.surfaceContainerLowest,
                message = MochiTheme.colorScheme.onSurfaceVariant,
            ),
            actions = persistentListOf(
                MochiDialogAction(
                    label = "Cancel",
                    role = MochiDialogActionRole.Cancel,
                    onClick = { showConfirm = false },
                ),
                MochiDialogAction(
                    label = "Make Editable",
                    role = MochiDialogActionRole.Primary,
                    onClick = {
                        showConfirm = false
                        TempPersonCopy.makeEditableCopy(context, person)?.let(onMadeEditable)
                    },
                ),
            ),
        )
    }
}
