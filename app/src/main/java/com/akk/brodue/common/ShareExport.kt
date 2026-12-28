// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.common

import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import androidx.core.content.FileProvider
import com.akk.brodue.data.Transaction
import com.akk.brodue.pages.formatAmountInput
import com.akk.brodue.pages.minorUnitsToAmount
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Statement export (PDF/JPG) following the BroDue export design: one tall,
 * continuous light-themed page at a fixed 1080-unit width. The same renderer
 * draws both formats; only the encoding/container changes. `buildPdf` and
 * `buildJpgs` must be called from a background thread.
 */
object ShareExport {

    private const val AppName = "BroDue"
    private const val CanvasWidth = 1080f
    private const val PagePadding = 80f
    private const val ContentWidth = 920f
    private const val ContentRight = PagePadding + ContentWidth

    private val Primary = Color.rgb(0x5B, 0x6B, 0xA3)
    private val Navy = Color.rgb(0x2A, 0x33, 0x42)
    private val SoftGrey = Color.rgb(0x8A, 0x93, 0xA3)
    private val Positive = Color.rgb(0x2E, 0x9E, 0x6E)
    private val Negative = Color.rgb(0xD0, 0x44, 0x44)
    private val DividerColor = Color.rgb(0xE9, 0xED, 0xF3)

    // Layout spacings (1080-unit space).
    private const val AfterBrand = 72f
    private const val AfterName = 8f
    private const val NetTopPadding = 48f
    private const val NetLabelGap = 8f
    private const val NetBottomPadding = 48f
    private const val AfterNet = 64f
    private const val AfterTableHeader = 12f
    private const val DividerThickness = 2f
    private const val AfterDivider = 26f
    private const val EntryGap = 36f
    private const val AfterFooterDivider = 24f
    private const val AfterFooterBrand = 16f

    private data class EntryRow(
        val serial: String?,
        val date: String,
        val categoryLine: String?,
        val amountText: String?,
        val amountColor: Int,
    )

    /**
     * Entries in display order (newest first). With [fromLastClear], the latest
     * chronological entry that returned the running balance to exactly zero
     * (and everything before it) is excluded.
     */
    fun selectEntries(transactions: List<Transaction>, fromLastClear: Boolean): List<Transaction> {
        val chronological = transactions.sortedWith(
            compareBy<Transaction> { it.timefilled }.thenBy { it.timereal },
        )
        if (!fromLastClear) return chronological.reversed()
        var running = 0L
        var lastZeroIndex = -1
        chronological.forEachIndexed { index, tx ->
            running += if (tx.type == "Receive") tx.amount else -tx.amount
            if (running == 0L) lastZeroIndex = index
        }
        val filtered = if (lastZeroIndex >= 0) {
            chronological.subList(lastZeroIndex + 1, chronological.size)
        } else {
            chronological
        }
        return filtered.reversed()
    }

    private fun dateText(timeMillis: Long): String =
        SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(timeMillis))

    private fun amountText(currencySymbol: String, amountMinor: Long): String =
        currencySymbol + formatAmountInput(minorUnitsToAmount(amountMinor))

    private fun entryRows(
        entries: List<Transaction>,
        currencySymbol: String,
        showNote: Boolean,
    ): List<EntryRow> =
        entries.mapIndexed { index, tx ->
            val received = tx.type == "Receive"
            val parts = listOfNotNull(
                tx.category.ifBlank { null },
                if (showNote) tx.note.trim().ifBlank { null } else null,
            )
            EntryRow(
                serial = "${index + 1}.",
                date = dateText(tx.timefilled),
                categoryLine = parts.joinToString(" · ").ifBlank { null },
                amountText = (if (received) "+" else "-") + amountText(currencySymbol, tx.amount),
                amountColor = if (received) Positive else Negative,
            )
        }

    private fun textPaint(size: Float, color: Int, bold: Boolean = false, letterSpacing: Float = 0f): TextPaint =
        TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            textSize = size
            this.color = color
            typeface = if (bold) Typeface.create(Typeface.DEFAULT, Typeface.BOLD) else Typeface.DEFAULT
            this.letterSpacing = letterSpacing
        }

    private fun lineHeight(paint: TextPaint): Float {
        val fm = paint.fontMetrics
        return fm.descent - fm.ascent
    }

    private fun wrappedLayout(text: String, paint: TextPaint, width: Int, alignment: Layout.Alignment): StaticLayout =
        StaticLayout.Builder.obtain(text, 0, text.length, paint, width)
            .setAlignment(alignment)
            .setIncludePad(false)
            .build()

    private data class EntryLayout(
        val row: EntryRow,
        val categoryLayout: StaticLayout?,
        val height: Float,
    )

    private class Prepared(
        val totalHeight: Float,
        val brandPaint: TextPaint,
        val exportDatePaint: TextPaint,
        val nameLayout: StaticLayout,
        val nameHeight: Float,
        val netLabelPaint: TextPaint,
        val netAmountPaint: TextPaint,
        val netColor: Int,
        val netText: String,
        val headerPaint: TextPaint,
        val datePaint: TextPaint,
        val categoryPaint: TextPaint,
        val serialPaint: TextPaint,
        val amountPaint: TextPaint,
        val footerPaint: TextPaint,
        val entries: List<EntryLayout>,
        val brandLineHeight: Float,
        val headerLineHeight: Float,
        val footerLineHeight: Float,
    )

    private fun prepare(
        personName: String,
        currencySymbol: String,
        netMinor: Long,
        rows: List<EntryRow>,
    ): Prepared {
        val brandPaint = textPaint(34f, Primary, bold = true, letterSpacing = 0.20f)
        val exportDatePaint = textPaint(28f, SoftGrey)
        val namePaint = textPaint(80f, Navy, bold = true)
        val nameLayout = wrappedLayout(
            personName.ifBlank { "Person" }, namePaint, ContentWidth.toInt(), Layout.Alignment.ALIGN_CENTER,
        )
        val netLabelPaint = textPaint(30f, Primary, bold = true, letterSpacing = 0.20f)
        val netAmountPaint = textPaint(108f, Navy, bold = true)
        val absNet = kotlin.math.abs(netMinor)
        val netText = when {
            netMinor > 0 -> "+" + amountText(currencySymbol, absNet)
            netMinor < 0 -> "-" + amountText(currencySymbol, absNet)
            else -> amountText(currencySymbol, 0L)
        }
        val netColor = when {
            netMinor > 0 -> Positive
            netMinor < 0 -> Negative
            else -> Navy
        }
        netAmountPaint.color = netColor

        val headerPaint = textPaint(28f, SoftGrey, bold = true)
        val datePaint = textPaint(40f, Navy, bold = true)
        val categoryPaint = textPaint(30f, SoftGrey)
        val serialPaint = textPaint(30f, SoftGrey)
        val amountPaint = textPaint(44f, Navy, bold = true)
        val footerPaint = textPaint(28f, Primary, bold = true)

        val brandLineHeight = maxOf(lineHeight(brandPaint), lineHeight(exportDatePaint))
        val headerLineHeight = lineHeight(headerPaint)

        val entryLayouts = rows.map { row ->
            val layout = row.categoryLine?.let {
                wrappedLayout(it, categoryPaint, 540, Layout.Alignment.ALIGN_NORMAL)
            }
            val height = lineHeight(datePaint) + (layout?.height?.toFloat() ?: 0f)
            EntryLayout(row, layout, height)
        }
        // Sparse empty row when there is nothing to show.
        val effectiveEntries = if (entryLayouts.isEmpty()) {
            listOf(EntryLayout(EntryRow(null, "-", null, null, Navy), null, lineHeight(datePaint)))
        } else {
            entryLayouts
        }

        var entriesHeight = 0f
        effectiveEntries.forEachIndexed { index, entry ->
            entriesHeight += entry.height
            if (index < effectiveEntries.lastIndex) {
                entriesHeight += EntryGap + DividerThickness + AfterDivider
            }
        }
        val footerLineHeight = lineHeight(footerPaint)
        val totalHeight = PagePadding +
            brandLineHeight + AfterBrand +
            nameLayout.height + AfterName +
            (NetTopPadding + lineHeight(netLabelPaint) + NetLabelGap + lineHeight(netAmountPaint) + NetBottomPadding) +
            AfterNet +
            headerLineHeight + AfterTableHeader +
            DividerThickness + AfterDivider +
            entriesHeight +
            EntryGap + DividerThickness + AfterFooterDivider +
            footerLineHeight + AfterFooterBrand +
            PagePadding

        return Prepared(
            totalHeight = totalHeight,
            brandPaint = brandPaint,
            exportDatePaint = exportDatePaint,
            nameLayout = nameLayout,
            nameHeight = nameLayout.height.toFloat(),
            netLabelPaint = netLabelPaint,
            netAmountPaint = netAmountPaint,
            netColor = netColor,
            netText = netText,
            headerPaint = headerPaint,
            datePaint = datePaint,
            categoryPaint = categoryPaint,
            serialPaint = serialPaint,
            amountPaint = amountPaint,
            footerPaint = footerPaint,
            entries = effectiveEntries,
            brandLineHeight = brandLineHeight,
            headerLineHeight = headerLineHeight,
            footerLineHeight = footerLineHeight,
        )
    }

    private fun centeredBaseline(paint: TextPaint, centerY: Float): Float {
        val fm = paint.fontMetrics
        return centerY - (fm.ascent + fm.descent) / 2f
    }

    private fun drawDivider(canvas: Canvas, y: Float, paint: Paint) {
        canvas.drawRect(PagePadding, y, ContentRight, y + DividerThickness, paint)
    }

    private fun draw(canvas: Canvas, prepared: Prepared, exportDate: String) {
        canvas.drawColor(Color.WHITE)
        val dividerPaint = Paint().apply { color = DividerColor }
        var y = PagePadding

        // Brand row: app name at left, export date at right, same baseline.
        val brandAscent = minOf(prepared.brandPaint.fontMetrics.ascent, prepared.exportDatePaint.fontMetrics.ascent)
        val brandBaseline = y - brandAscent
        canvas.drawText(AppName.uppercase(Locale.getDefault()), PagePadding, brandBaseline, prepared.brandPaint)
        val dateWidth = prepared.exportDatePaint.measureText(exportDate)
        canvas.drawText(exportDate, ContentRight - dateWidth, brandBaseline, prepared.exportDatePaint)
        y += prepared.brandLineHeight + AfterBrand

        // Person name, centered (wrapped inside the content width).
        canvas.save()
        canvas.translate(PagePadding, y)
        prepared.nameLayout.draw(canvas)
        canvas.restore()
        y += prepared.nameHeight + AfterName

        // Net balance: frameless area, centered label and amount.
        y += NetTopPadding
        val label = "NET BALANCE"
        val labelWidth = prepared.netLabelPaint.measureText(label)
        canvas.drawText(label, (CanvasWidth - labelWidth) / 2f, y - prepared.netLabelPaint.fontMetrics.ascent, prepared.netLabelPaint)
        y += lineHeight(prepared.netLabelPaint) + NetLabelGap
        val netWidth = prepared.netAmountPaint.measureText(prepared.netText)
        canvas.drawText(
            prepared.netText,
            (CanvasWidth - netWidth) / 2f,
            y - prepared.netAmountPaint.fontMetrics.ascent,
            prepared.netAmountPaint,
        )
        y += lineHeight(prepared.netAmountPaint) + NetBottomPadding + AfterNet

        // Table header.
        val headerBaseline = y - prepared.headerPaint.fontMetrics.ascent
        val snWidth = prepared.headerPaint.measureText("S.N.")
        canvas.drawText("S.N.", 120f - snWidth / 2f, headerBaseline, prepared.headerPaint)
        canvas.drawText("Date · Category", 160f, headerBaseline, prepared.headerPaint)
        val amountHeaderWidth = prepared.headerPaint.measureText("AMOUNT")
        canvas.drawText("AMOUNT", ContentRight - amountHeaderWidth, headerBaseline, prepared.headerPaint)
        y += prepared.headerLineHeight + AfterTableHeader
        drawDivider(canvas, y, dividerPaint)
        y += DividerThickness + AfterDivider

        // Entries.
        prepared.entries.forEachIndexed { index, entry ->
            val blockTop = y
            val blockCenter = blockTop + entry.height / 2f
            entry.row.serial?.let { serial ->
                val serialWidth = prepared.serialPaint.measureText(serial)
                canvas.drawText(serial, 120f - serialWidth / 2f, centeredBaseline(prepared.serialPaint, blockCenter), prepared.serialPaint)
            }
            val dateBaseline = blockTop - prepared.datePaint.fontMetrics.ascent
            canvas.drawText(entry.row.date, 160f, dateBaseline, prepared.datePaint)
            entry.categoryLayout?.let { layout ->
                canvas.save()
                canvas.translate(160f, blockTop + lineHeight(prepared.datePaint))
                layout.draw(canvas)
                canvas.restore()
            }
            entry.row.amountText?.let { amount ->
                val amountPaint = prepared.amountPaint.apply { color = entry.row.amountColor }
                val amountWidth = amountPaint.measureText(amount)
                canvas.drawText(amount, ContentRight - amountWidth, centeredBaseline(amountPaint, blockCenter), amountPaint)
            }
            y = blockTop + entry.height
            if (index < prepared.entries.lastIndex) {
                y += EntryGap
                drawDivider(canvas, y, dividerPaint)
                y += DividerThickness + AfterDivider
            }
        }

        // Footer.
        y += EntryGap
        drawDivider(canvas, y, dividerPaint)
        y += DividerThickness + AfterFooterDivider
        val footerWidth = prepared.footerPaint.measureText(AppName)
        canvas.drawText(
            AppName,
            (CanvasWidth - footerWidth) / 2f,
            y - prepared.footerPaint.fontMetrics.ascent,
            prepared.footerPaint,
        )
    }

    private fun exportDateText(): String =
        SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())

    private fun statementFilename(personName: String, extension: String): String {
        val safeName = personName.replace(Regex("[\\\\/:*?\"<>|]"), "_").trim().ifBlank { "statement" }
        return "$safeName - ${exportDateText()}.$extension"
    }

    private fun outputFile(context: Context, personName: String, extension: String): File {
        val dir = File(context.cacheDir, "shared").apply { mkdirs() }
        return File(dir, statementFilename(personName, extension))
    }

    /** Writes the single tall-page statement PDF to [out]. Call from a background thread. */
    fun writePdf(
        out: OutputStream,
        personName: String,
        currencySymbol: String,
        netMinor: Long,
        entries: List<Transaction>,
        showNote: Boolean,
    ) {
        val prepared = prepare(personName, currencySymbol, netMinor, entryRows(entries, currencySymbol, showNote))
        // Fit the 1080-unit page onto a PDF page; shrink further only if a very
        // long statement would exceed the maximum PDF page height.
        var scale = 612f / CanvasWidth
        val pageWidthPt = (CanvasWidth * scale).toInt()
        var pageHeightPt = (prepared.totalHeight * scale).toInt()
        if (pageHeightPt > 14000) {
            scale = 14000f / prepared.totalHeight
            pageHeightPt = 14000
        }
        val document = PdfDocument()
        val page = document.startPage(
            PdfDocument.PageInfo.Builder(pageWidthPt, pageHeightPt, 1).create(),
        )
        page.canvas.save()
        page.canvas.scale(scale, scale)
        draw(page.canvas, prepared, exportDateText())
        page.canvas.restore()
        document.finishPage(page)
        document.writeTo(out)
        out.flush()
        document.close()
    }

    /** Builds the statement PDF in cache storage and returns its file. */
    fun buildPdf(
        context: Context,
        personName: String,
        currencySymbol: String,
        netMinor: Long,
        entries: List<Transaction>,
        showNote: Boolean,
    ): File {
        val file = outputFile(context, personName, "pdf")
        FileOutputStream(file).use { writePdf(it, personName, currencySymbol, netMinor, entries, showNote) }
        return file
    }

    /** Writes the statement as one tall JPG image (1080px wide, JPEG quality 100) to [out]. */
    fun writeJpg(
        out: OutputStream,
        personName: String,
        currencySymbol: String,
        netMinor: Long,
        entries: List<Transaction>,
        showNote: Boolean,
    ) {
        val prepared = prepare(personName, currencySymbol, netMinor, entryRows(entries, currencySymbol, showNote))
        val bitmap = Bitmap.createBitmap(CanvasWidth.toInt(), prepared.totalHeight.toInt(), Bitmap.Config.ARGB_8888)
        try {
            draw(Canvas(bitmap), prepared, exportDateText())
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, out)
            out.flush()
        } finally {
            bitmap.recycle()
        }
    }

    /** Builds the statement as one tall JPG image in cache storage and returns it. */
    fun buildJpgs(
        context: Context,
        personName: String,
        currencySymbol: String,
        netMinor: Long,
        entries: List<Transaction>,
        showNote: Boolean,
    ): List<File> {
        val file = outputFile(context, personName, "jpg")
        FileOutputStream(file).use { writeJpg(it, personName, currencySymbol, netMinor, entries, showNote) }
        return listOf(file)
    }

    /**
     * Saves a statement file into the public Downloads folder
     * (`Download/BroDue/PDF` or `Download/BroDue/JPG`) and returns the saved
     * file name, or null when saving failed. Call from a background thread.
     */
    fun saveToDownloads(
        context: Context,
        personName: String,
        folder: String,
        extension: String,
        mimeType: String,
        write: (OutputStream) -> Unit,
    ): String? {
        val fileName = statementFilename(personName, extension)
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val resolver = context.contentResolver
                val values = ContentValues().apply {
                    put(MediaStore.Downloads.DISPLAY_NAME, fileName)
                    put(MediaStore.Downloads.MIME_TYPE, mimeType)
                    put(MediaStore.Downloads.RELATIVE_PATH, "Download/BroDue/$folder")
                    put(MediaStore.Downloads.IS_PENDING, 1)
                }
                val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values) ?: return null
                try {
                    resolver.openOutputStream(uri)?.use { write(it) } ?: run {
                        resolver.delete(uri, null, null)
                        return null
                    }
                    values.clear()
                    values.put(MediaStore.Downloads.IS_PENDING, 0)
                    resolver.update(uri, values, null, null)
                    fileName
                } catch (e: Exception) {
                    resolver.delete(uri, null, null)
                    null
                }
            } else {
                @Suppress("DEPRECATION")
                val dir = File(
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
                    "BroDue/$folder",
                ).apply { mkdirs() }
                val target = File(dir, fileName)
                FileOutputStream(target).use { write(it) }
                fileName
            }
        } catch (e: Exception) {
            null
        }
    }

    /** Shares [files] through the system share sheet. Call on the main thread. */
    fun shareFiles(context: Context, files: List<File>, mimeType: String, chooserTitle: String) {
        if (files.isEmpty()) return
        val authority = "${context.packageName}.fileprovider"
        val uris = files.map { FileProvider.getUriForFile(context, authority, it) }
        val intent = if (uris.size == 1) {
            Intent(Intent.ACTION_SEND).apply {
                type = mimeType
                putExtra(Intent.EXTRA_STREAM, uris[0])
            }
        } else {
            Intent(Intent.ACTION_SEND_MULTIPLE).apply {
                type = mimeType
                putParcelableArrayListExtra(Intent.EXTRA_STREAM, ArrayList(uris))
            }
        }
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        context.startActivity(Intent.createChooser(intent, chooserTitle))
    }
}
