// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.common

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.akk.brodue.data.PersonStore
import com.akk.brodue.data.sync.SyncManager
import com.akk.brodue.data.sync.SyncResult
import com.akk.brodue.data.sync.SyncStatus
import com.akk.brodue.data.Transaction
import com.akk.brodue.data.TransactionStore
import com.akk.brodue.pages.currencyItem
import com.akk.brodue.icons.ionicons.IonIcons
import com.akk.brodue.model.Person
import coil.compose.AsyncImage
import com.akk.brodue.model.effectiveDisplayName
import com.akk.brodue.model.isSyncOwner
import com.akk.brodue.model.showsAsOwner
import com.akk.brodue.model.showsOwnerPhoto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.ln
import kotlin.math.log10
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import ui.feice.mochi.anim.MochiMotionTokens
import ui.feice.mochi.basic.MochiAvatar
import ui.feice.mochi.basic.MochiActivityIndicator
import ui.feice.mochi.basic.MochiBarButton
import ui.feice.mochi.basic.MochiButton
import ui.feice.mochi.basic.MochiBarIconButton
import ui.feice.mochi.basic.MochiButtonGroup
import ui.feice.mochi.basic.MochiButtonDefaults
import ui.feice.mochi.basic.MochiDropdown
import ui.feice.mochi.basic.MochiDropdownDefaults
import ui.feice.mochi.basic.MochiDialog
import ui.feice.mochi.basic.MochiDialogAction
import ui.feice.mochi.basic.MochiDialogActionRole
import ui.feice.mochi.basic.MochiDialogDefaults
import ui.feice.mochi.basic.MochiIconButton
import ui.feice.mochi.basic.MochiOpenMode
import ui.feice.mochi.basic.MochiTextField
import ui.feice.mochi.basic.MochiToastHost
import ui.feice.mochi.basic.rememberMochiToastState
import ui.feice.mochi.basic.MochiToastState
import ui.feice.mochi.basic.MochiButtonStyle
import ui.feice.mochi.basic.MochiSegmentedControl
import ui.feice.mochi.basic.MochiSheetHeader
import ui.feice.mochi.basic.MochiSheetState
import ui.feice.mochi.basic.MochiSwitch
import ui.feice.mochi.basic.Text
import ui.feice.mochi.chart.MochiBarArrangement
import ui.feice.mochi.chart.MochiBarChart
import ui.feice.mochi.chart.MochiChartDefaults
import ui.feice.mochi.chart.MochiChartPoint
import ui.feice.mochi.chart.MochiChartSeries
import ui.feice.mochi.chart.MochiSectorChart
import ui.feice.mochi.effect.content.MochiBlurCrossfade
import ui.feice.mochi.effect.content.MochiBlurText
import ui.feice.mochi.effect.content.MochiBlurTransitions
import ui.feice.mochi.effect.content.MochiCounterText
import ui.feice.mochi.icons.MochiIconStyle
import ui.feice.mochi.icons.MochiIonicon
import ui.feice.mochi.icons.rememberMochiIonicon
import ui.feice.mochi.effect.content.MochiMorphIcon
import ui.feice.mochi.ios.LocalIosPalette
import ui.feice.mochi.list.MochiListCard
import ui.feice.mochi.list.MochiListDefaults
import ui.feice.mochi.list.MochiListLeadingStyle
import ui.feice.mochi.list.MochiListRow
import ui.feice.mochi.navigation.MochiBackButton
import ui.feice.mochi.navigation.MochiNavigator
import ui.feice.mochi.navigation.MochiNavHost
import ui.feice.mochi.navigation.rememberMochiNavigator
import ui.feice.mochi.basic.MochiAlign
import ui.feice.mochi.shape.MochiRoundedRectangle
import ui.feice.mochi.theme.LocalContentColor
import ui.feice.mochi.theme.MochiDefaults
import ui.feice.mochi.theme.MochiTheme
import ui.feice.mochi.theme.emphasized
import com.akk.brodue.pages.formatAmountInput
import com.akk.brodue.pages.minorUnitsToAmount

// Compact axis amount for the graph: ₹750.50 / ₹1.5K / ₹2.3M / ₹1B, sign before the symbol.
private fun formatCompactGraphAmount(value: Float, currencySymbol: String): String {
    val minor = kotlin.math.round(value * 100f).toLong()
    val sign = if (minor < 0) "-" else ""
    val absMajor = kotlin.math.abs(value)
    val scaled = when {
        absMajor >= 999_950_000f -> (absMajor / 1_000_000_000f) to "B"
        absMajor >= 999_950f -> (absMajor / 1_000_000f) to "M"
        absMajor >= 999.95f -> (absMajor / 1_000f) to "K"
        else -> null
    }
    val compact = if (scaled != null) {
        val (amount, suffix) = scaled
        String.format(Locale.US, "%.1f", amount).removeSuffix(".0") + suffix
    } else {
        formatAmountInput(minorUnitsToAmount(kotlin.math.abs(minor)))
    }
    return sign + currencySymbol + compact
}

// One graph series for GraphChart: major-unit values in window order.
private data class GraphSeries(
    val values: List<Float>,
    val color: Color,
    val splitAtZero: Boolean = false,
    val name: String = "",
)

private fun nearestNiceGraphStep(raw: Float): Float {
    if (!(raw > 0f) || !raw.isFinite()) return 1f
    val base = 10.0.pow(floor(log10(raw.toDouble())))
    val f = raw / base
    var best = 1.0
    var bestDist = Double.MAX_VALUE
    for (c in doubleArrayOf(1.0, 2.0, 5.0, 10.0)) {
        val d = abs(ln(f / c))
        if (d < bestDist) { bestDist = d; best = c }
    }
    return (best * base).toFloat()
}

// Nice axis bounds for the values, always including zero (mochi's niceScale, tickCount = 4).
private fun graphAxisRange(values: List<Float>): AxisRange {
    var lo = values.minOrNull() ?: 0f
    var hi = values.maxOrNull() ?: 1f
    lo = minOf(lo, 0f)
    hi = maxOf(hi, 0f)
    if (hi - lo < 1e-6f) {
        val pad = if (hi == 0f) 1f else abs(hi) * 0.1f
        if (lo < 0f) lo -= pad else hi += pad
    }
    val step = nearestNiceGraphStep((hi - lo) / 3f)
    return AxisRange(floor(lo / step) * step, ceil(hi / step) * step)
}

private fun graphTicks(range: AxisRange): FloatArray {
    val step = nearestNiceGraphStep((range.hi - range.lo) / 3f)
    val niceLo = floor(range.lo / step) * step
    val niceHi = ceil(range.hi / step) * step
    val n = ((niceHi - niceLo) / step).roundToInt() + 1
    if (n !in 2..64) return floatArrayOf(range.lo, range.hi)
    return FloatArray(n) { i ->
        val v = niceLo + i * step
        if (abs(v) < step * 1e-4f) 0f else (v / step).roundToInt() * step
    }
}

/**
 * Line graph matching mochi's chart style (200dp height, 2dp smooth line, area
 * fill, nice Y ticks at right, no points or x labels), with dataset-switch
 * animation: values/colors/alphas spring-interpolate between modes. A series
 * with [GraphSeries.splitAtZero] is drawn green above zero and red below,
 * split exactly at the interpolated crossings.
 */
@Composable
private fun GraphChart(series: List<GraphSeries>, currencySymbol: String, modifier: Modifier = Modifier) {
    val palette = LocalIosPalette.current
    val receiveColorLocal = palette.green
    val sendColorLocal = palette.red
    val gridColor = MochiTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
    val labelColor = MochiTheme.colorScheme.onSurfaceVariant
    val textMeasurer = rememberTextMeasurer()
    val labelSmallBase = MochiTheme.textStyles.labelSmall
    val tickStyle = remember(labelSmallBase) {
        labelSmallBase.copy(fontWeight = FontWeight.Normal, letterSpacing = 0.sp)
    }

    // Switch animation: spring progress from the previous target series to the new one.
    // A switch is detected synchronously during composition (progress forced to 0 on the
    // first frame with new data) so the new dataset never flashes at full progress first.
    var fromSeries by remember { mutableStateOf(series) }
    var lastTarget by remember { mutableStateOf(series) }
    var fromRange by remember { mutableStateOf<AxisRange?>(null) }
    var selectedIndex by remember { mutableIntStateOf(-1) }
    val anim = remember { Animatable(1f) }
    val switching = series != lastTarget
    val progress = if (switching) 0f else anim.value
    val activeFrom = if (switching) lastTarget else fromSeries
    val activeFromRange = if (switching) graphAxisRange(lastTarget.flatMap { it.values }) else fromRange
    SideEffect {
        if (switching) {
            fromSeries = lastTarget
            fromRange = graphAxisRange(lastTarget.flatMap { it.values })
            lastTarget = series
            selectedIndex = -1
        }
    }
    LaunchedEffect(series) {
        if (switching) {
            anim.snapTo(0f)
            anim.animateTo(1f, MochiMotionTokens.Present)
        }
    }

    // Axis range animates with the same progress, so the Y axis slides to the new
    // scale instead of jumping while the lines morph.
    val targetRange = remember(series) { graphAxisRange(series.flatMap { it.values }) }
    val displayedRange = remember(progress, activeFromRange, targetRange) {
        val from = activeFromRange
        if (from == null || progress >= 1f) {
            targetRange
        } else {
            AxisRange(
                lo = from.lo + (targetRange.lo - from.lo) * progress,
                hi = from.hi + (targetRange.hi - from.hi) * progress,
            )
        }
    }
    val ticks = remember(displayedRange) { graphTicks(displayedRange) }
    val tickLayouts = remember(ticks, currencySymbol) {
        ticks.map { v ->
            textMeasurer.measure(formatCompactGraphAmount(v, currencySymbol), tickStyle, maxLines = 1, softWrap = false)
        }
    }
    val range = displayedRange
    // Axis width (right label area) also interpolates, so the plot edge never jumps.
    fun axisWidthFor(rangeValue: AxisRange): Float =
        graphTicks(rangeValue).maxOfOrNull { v ->
            textMeasurer.measure(formatCompactGraphAmount(v, currencySymbol), tickStyle, maxLines = 1, softWrap = false).size.width
        }?.toFloat() ?: 0f
    val targetAxisWidthPx = remember(targetRange, currencySymbol) { axisWidthFor(targetRange) }
    val fromAxisWidthPx = remember(activeFromRange, currencySymbol) {
        activeFromRange?.let { axisWidthFor(it) } ?: targetAxisWidthPx
    }
    val axisWidthPx = if (progress >= 1f) {
        targetAxisWidthPx
    } else {
        fromAxisWidthPx + (targetAxisWidthPx - fromAxisWidthPx) * progress
    }
    val tickHeightPx = tickLayouts.maxOfOrNull { it.size.height }?.toFloat() ?: 0f
    val count = series.maxOfOrNull { it.values.size } ?: 0
    val peakAlpha = if (series.size <= 1) 0.20f else 0.14f
    val chartColors = MochiChartDefaults.colors()
    val tipValueBase = MochiTheme.textStyles.subhead
    val tipValueStyle = remember(tipValueBase) { tipValueBase.copy(fontWeight = FontWeight.SemiBold) }
    var canvasWidthPx by remember { mutableFloatStateOf(0f) }

    Canvas(
        modifier.height(200.dp)
            .onSizeChanged { canvasWidthPx = it.width.toFloat() }
            .pointerInput(count, axisWidthPx, canvasWidthPx) {
                fun indexForX(x: Float): Int {
                    if (count <= 1 || canvasWidthPx <= 0f) return 0
                    val halfStroke = 1.dp.toPx()
                    val plotLeft = halfStroke
                    val plotRight = (canvasWidthPx - axisWidthPx - 6.dp.toPx() - halfStroke).coerceAtLeast(plotLeft + 1f)
                    val ratio = ((x - plotLeft) / (plotRight - plotLeft)).coerceIn(0f, 1f)
                    return kotlin.math.round(ratio * (count - 1)).toInt()
                }
                coroutineScope {
                    launch {
                        detectTapGestures(
                            onPress = { offset ->
                                selectedIndex = indexForX(offset.x)
                                try {
                                    awaitRelease()
                                } finally {
                                    selectedIndex = -1
                                }
                            },
                        )
                    }
                    launch {
                        detectHorizontalDragGestures(
                            onDragStart = { offset -> selectedIndex = indexForX(offset.x) },
                            onHorizontalDrag = { change, _ ->
                                selectedIndex = indexForX(change.position.x)
                                change.consume()
                            },
                            onDragEnd = { selectedIndex = -1 },
                            onDragCancel = { selectedIndex = -1 },
                        )
                    }
                }
            },
    ) {
        if (count == 0) return@Canvas
        val axisArea = axisWidthPx + 6.dp.toPx()
        val left = 0f
        val right = (size.width - axisArea).coerceAtLeast(left + 1f)
        // Symmetric reserved space above and below the plot (tick height + gap),
        // so fading ticks/labels at both edges stay inside the chart element.
        val top = tickHeightPx + 4.dp.toPx()
        val xArea = tickHeightPx + 4.dp.toPx()
        val bottom = (size.height - xArea).coerceAtLeast(top + 1f)
        val strokePx = 2.dp.toPx()
        // Inset x mapping by half the stroke so end caps stay inside the plot.
        val plotLeft = left + strokePx / 2f
        val plotRight = right - strokePx / 2f
        fun xAt(index: Float): Float =
            if (count == 1) (plotLeft + plotRight) / 2f else plotLeft + (plotRight - plotLeft) * (index / (count - 1))
        fun yAt(value: Float): Float = top + (1f - (value - range.lo) / (range.hi - range.lo)) * (bottom - top)
        val zeroY = yAt(0f).coerceIn(top, bottom)

        // Gridlines fade at the top/bottom edges while the axis range animates,
        // into the symmetric reserved space at both ends.
        val fadeBand = maxOf(16.dp.toPx(), (bottom - top) * 0.18f)
        fun edgeAlpha(y: Float): Float {
            val outside = when {
                y < top -> top - y
                y > bottom -> y - bottom
                else -> 0f
            }
            return (1f - (outside / fadeBand).coerceIn(0f, 1f)).coerceIn(0f, 1f)
        }
        ticks.indices.forEach { k ->
            val y = yAt(ticks[k])
            val ea = edgeAlpha(y)
            if (ea > 0.003f) {
                // Same width as mochi's own charts (ChartCartesian gridWidth).
                drawLine(gridColor, Offset(left, y), Offset(right, y), strokeWidth = kotlin.math.max(1f, 0.5.dp.toPx()), alpha = ea)
            }
        }

        // Displayed series for this frame (interpolated between from/target).
        data class DisplaySeries(val values: List<Float>, val color: Color, val alpha: Float, val splitAtZero: Boolean)
        val displayCount = maxOf(activeFrom.size, series.size)
        val displayed = (0 until displayCount).mapNotNull { i ->
            val from = activeFrom.getOrNull(i)
            val target = series.getOrNull(i)
            when {
                from != null && target != null -> {
                    val n = maxOf(from.values.size, target.values.size)
                    val values = (0 until n).map { j ->
                        val fv = from.values.getOrElse(j) { from.values.lastOrNull() ?: 0f }
                        val tv = target.values.getOrElse(j) { target.values.lastOrNull() ?: 0f }
                        fv + (tv - fv) * progress
                    }
                    DisplaySeries(values, lerp(from.color, target.color, progress), 1f, target.splitAtZero)
                }
                from != null -> DisplaySeries(from.values, from.color, 1f - progress, from.splitAtZero)
                target != null -> {
                    val startValues = activeFrom.firstOrNull()?.values ?: target.values
                    val values = (0 until target.values.size).map { j ->
                        val fv = startValues.getOrElse(j) { startValues.lastOrNull() ?: 0f }
                        val tv = target.values[j]
                        fv + (tv - fv) * progress
                    }
                    DisplaySeries(values, target.color, progress, target.splitAtZero)
                }
                else -> null
            }
        }

        fun smoothPath(pts: List<Pair<Float, Float>>): Path {
            val path = Path()
            val mapped = pts.map { (index, value) -> Offset(xAt(index), yAt(value)) }
            path.moveTo(mapped.first().x, mapped.first().y)
            if (mapped.size == 2) {
                path.lineTo(mapped[1].x, mapped[1].y)
                return path
            }
            // Fritsch-Carlson monotone tangents (same family mochi uses): the curve
            // never overshoots neighboring points, so it stays inside the plot.
            val hs = FloatArray(mapped.lastIndex) { mapped[it + 1].x - mapped[it].x }
            val ds = FloatArray(mapped.lastIndex) { i ->
                (mapped[i + 1].y - mapped[i].y) / hs[i].coerceAtLeast(1e-6f)
            }
            fun endpointTangent(h0: Float, h1: Float, d0: Float, d1: Float): Float {
                var t = ((2f * h0 + h1) * d0 - h0 * d1) / (h0 + h1)
                if (d0 == 0f || (t > 0f) != (d0 > 0f)) {
                    t = 0f
                } else if ((d0 > 0f) != (d1 > 0f) && abs(t) > abs(3f * d0)) {
                    t = 3f * d0
                }
                return t
            }
            val tangents = FloatArray(mapped.size)
            tangents[0] = endpointTangent(hs[0], hs[1], ds[0], ds[1])
            tangents[mapped.lastIndex] = endpointTangent(hs[mapped.lastIndex - 1], hs[mapped.lastIndex - 2], ds[mapped.lastIndex - 1], ds[mapped.lastIndex - 2])
            for (i in 1 until mapped.lastIndex) {
                tangents[i] = if (ds[i - 1] == 0f || ds[i] == 0f || (ds[i - 1] > 0f) != (ds[i] > 0f)) {
                    0f
                } else {
                    val w1 = 2f * hs[i] + hs[i - 1]
                    val w2 = hs[i] + 2f * hs[i - 1]
                    (w1 + w2) / (w1 / ds[i - 1] + w2 / ds[i])
                }
            }
            for (i in 0 until mapped.lastIndex) {
                val p1 = mapped[i]
                val p2 = mapped[i + 1]
                path.cubicTo(
                    p1.x + hs[i] / 3f, p1.y + tangents[i] * hs[i] / 3f,
                    p2.x - hs[i] / 3f, p2.y - tangents[i + 1] * hs[i] / 3f,
                    p2.x, p2.y,
                )
            }
            return path
        }

        fun drawRun(pts: List<Pair<Float, Float>>, color: Color, alpha: Float, areaPeak: Float) {
            if (pts.isEmpty() || alpha <= 0.003f) return
            if (pts.size == 1) {
                val (index, value) = pts.first()
                drawCircle(color, radius = strokePx / 2f, center = Offset(xAt(index), yAt(value)), alpha = alpha)
                return
            }
            val linePath = smoothPath(pts)
            val areaPath = Path().apply {
                addPath(linePath)
                lineTo(xAt(pts.last().first), zeroY)
                lineTo(xAt(pts.first().first), zeroY)
                close()
            }
            val runTopY = pts.minOf { yAt(it.second) }
            val runBottomY = pts.maxOf { yAt(it.second) }
            val positive = pts.any { it.second > 0f } && pts.all { it.second >= 0f }
            val brush = if (positive || runTopY < zeroY && runBottomY <= zeroY) {
                Brush.verticalGradient(
                    colors = listOf(color.copy(alpha = areaPeak * alpha), color.copy(alpha = 0f)),
                    startY = runTopY, endY = zeroY,
                )
            } else if (runTopY >= zeroY) {
                Brush.verticalGradient(
                    colors = listOf(color.copy(alpha = 0f), color.copy(alpha = areaPeak * alpha)),
                    startY = zeroY, endY = runBottomY,
                )
            } else {
                // Crossing run (transition frames only): peak at the far extreme, fading to zero line.
                val farthestIsTop = (zeroY - runTopY) >= (runBottomY - zeroY)
                if (farthestIsTop) {
                    Brush.verticalGradient(
                        colors = listOf(color.copy(alpha = areaPeak * alpha), color.copy(alpha = 0f)),
                        startY = runTopY, endY = zeroY,
                    )
                } else {
                    Brush.verticalGradient(
                        colors = listOf(color.copy(alpha = 0f), color.copy(alpha = areaPeak * alpha)),
                        startY = zeroY, endY = runBottomY,
                    )
                }
            }
            drawPath(areaPath, brush = brush)
            drawPath(
                linePath,
                color = color,
                style = Stroke(width = strokePx, cap = StrokeCap.Round, join = StrokeJoin.Round),
                alpha = alpha,
            )
        }

        // Lines/areas are clipped to the plot rect: nothing draws outside the chart.
        clipRect(left, top, right, bottom) {
        for (displayedSeries in displayed) {
            if (displayedSeries.alpha <= 0.003f || displayedSeries.values.isEmpty()) continue
            if (!displayedSeries.splitAtZero) {
                val pts = displayedSeries.values.mapIndexed { index, v -> index.toFloat() to v }
                drawRun(pts, displayedSeries.color, displayedSeries.alpha, peakAlpha)
            } else {
                // Split into sign runs at exact zero crossings; each run gets its sign color.
                val values = displayedSeries.values
                val runs = mutableListOf<MutableList<Pair<Float, Float>>>()
                var currentRun = mutableListOf(0f to values.first())
                for (i in 1 until values.size) {
                    val prev = values[i - 1]
                    val cur = values[i]
                    val crosses = (prev > 0f && cur < 0f) || (prev < 0f && cur > 0f)
                    if (crosses) {
                        val t = abs(prev) / (abs(prev) + abs(cur))
                        val crossX = (i - 1) + t
                        currentRun += crossX to 0f
                        runs += currentRun
                        currentRun = mutableListOf(crossX to 0f, i.toFloat() to cur)
                    } else {
                        currentRun += i.toFloat() to cur
                    }
                }
                runs += currentRun
                for (run in runs) {
                    val sign = run.firstOrNull { it.second != 0f }?.second ?: 0f
                    val runColor = when {
                        sign > 0f -> receiveColorLocal
                        sign < 0f -> sendColorLocal
                        else -> labelColor
                    }
                    drawRun(run, runColor, displayedSeries.alpha, peakAlpha)
                }
            }
        }
        }

        // Tick labels last, fading with the same edge band.
        ticks.indices.forEach { k ->
            val y = yAt(ticks[k])
            val ea = edgeAlpha(y)
            if (ea > 0.003f) {
                val layout = tickLayouts[k]
                drawText(layout, labelColor, Offset(right + 6.dp.toPx(), y - layout.size.height / 2f), alpha = ea)
            }
        }

        // Scrub tooltip: guide line, dots, and annotation bubble at the selected point.
        val sel = selectedIndex
        if (sel in 0 until count) {
            val selX = xAt(sel.toFloat())
            drawLine(gridColor, Offset(selX, top), Offset(selX, bottom), strokeWidth = 1.dp.toPx())
            data class TipLine(val name: String, val valueText: String, val color: Color, val amount: Float)
            // Net mode: only the net balance tooltip, even while an outgoing series fades.
            val tipIndices = if (series.size == 1) listOf(0) else displayed.indices.toList()
            val tipLines = tipIndices.mapNotNull { i ->
                val ds = displayed.getOrNull(i) ?: return@mapNotNull null
                val v = ds.values.getOrNull(sel) ?: return@mapNotNull null
                val minor = kotlin.math.round(v * 100f).toLong()
                val sign = if (minor < 0) "-" else ""
                val dotColor = when {
                    ds.splitAtZero && v < 0f -> sendColorLocal
                    ds.splitAtZero -> receiveColorLocal
                    else -> ds.color
                }
                val name = series.getOrNull(i)?.name?.takeIf { it.isNotEmpty() }
                    ?: activeFrom.getOrNull(i)?.name.orEmpty()
                TipLine(
                    name = name,
                    valueText = sign + currencySymbol +
                        formatAmountInput(minorUnitsToAmount(kotlin.math.abs(minor))),
                    color = dotColor,
                    amount = v,
                )
            // Higher value first at the top of the bubble.
            }.sortedByDescending { it.amount }
            tipIndices.forEach { i ->
                val ds = displayed.getOrNull(i) ?: return@forEach
                val v = ds.values.getOrNull(sel) ?: return@forEach
                val dotColor = when {
                    ds.splitAtZero && v < 0f -> sendColorLocal
                    ds.splitAtZero -> receiveColorLocal
                    else -> ds.color
                }
                val center = Offset(selX, yAt(v))
                drawCircle(dotColor, radius = 4.dp.toPx(), center = center, alpha = ds.alpha)
                drawCircle(
                    color = Color.White,
                    radius = 4.dp.toPx(),
                    center = center,
                    style = Stroke(width = 1.5.dp.toPx()),
                    alpha = ds.alpha,
                )
            }
            if (tipLines.isNotEmpty()) {
                val padX = 12.dp.toPx()
                val padY = 8.dp.toPx()
                val lineGap = 2.dp.toPx()
                val blockGap = 8.dp.toPx()
                val nameLayouts = tipLines.map { line ->
                    if (line.name.isEmpty()) null else textMeasurer.measure(line.name, tickStyle, maxLines = 1, softWrap = false)
                }
                val valueLayouts = tipLines.map { line ->
                    textMeasurer.measure(line.valueText, tipValueStyle, maxLines = 1, softWrap = false)
                }
                val bubbleW = tipLines.indices.maxOf { i ->
                    maxOf(nameLayouts[i]?.size?.width ?: 0, valueLayouts[i].size.width)
                } + padX * 2
                var bubbleH = padY * 2
                tipLines.indices.forEach { i ->
                    nameLayouts[i]?.let { bubbleH += it.size.height + lineGap }
                    bubbleH += valueLayouts[i].size.height
                    if (i < tipLines.lastIndex) bubbleH += blockGap
                }
                val bubbleX = (selX - bubbleW / 2f).coerceIn(0f, maxOf(0f, size.width - bubbleW))
                val topPointY = displayed.mapNotNull { it.values.getOrNull(sel)?.let { v -> yAt(v) } }.minOrNull() ?: top
                var bubbleY = topPointY - bubbleH - 8.dp.toPx()
                if (bubbleY < 0f) bubbleY = topPointY + 8.dp.toPx()
                bubbleY = bubbleY.coerceIn(0f, maxOf(0f, size.height - bubbleH))
                drawRoundRect(
                    color = chartColors.annotationContainer,
                    topLeft = Offset(bubbleX, bubbleY),
                    size = Size(bubbleW, bubbleH),
                    cornerRadius = CornerRadius(10.dp.toPx()),
                )
                drawRoundRect(
                    color = gridColor,
                    topLeft = Offset(bubbleX, bubbleY),
                    size = Size(bubbleW, bubbleH),
                    cornerRadius = CornerRadius(10.dp.toPx()),
                    style = Stroke(width = 1.dp.toPx()),
                )
                var ty = bubbleY + padY
                tipLines.indices.forEach { i ->
                    nameLayouts[i]?.let { layout ->
                        drawText(layout, chartColors.annotationLabel, Offset(bubbleX + padX, ty))
                        ty += layout.size.height + lineGap
                    }
                    drawText(valueLayouts[i], tipLines[i].color, Offset(bubbleX + padX, ty))
                    ty += valueLayouts[i].size.height
                    if (i < tipLines.lastIndex) ty += blockGap
                }
            }
        }
    }
}

private data class AxisRange(val lo: Float, val hi: Float)

@Composable
fun PersonGraphDrawer(
    sheetState: MochiSheetState,
    transactions: List<Transaction>,
    currencySymbol: String,
) {
    val receiveColor = LocalIosPalette.current.green
    val sendColor = LocalIosPalette.current.red
    // Full-screen graph drawer (from the info dropdown's Graph item).
    BroDueSheet(state = sheetState) {
        AutoUnfocusOnPageChange(sheetState = sheetState)
        MochiSheetHeader(
            title = "Graph",
            navigationIcon = {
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
                // Done: icon only, at the right of the header.
                MochiBarIconButton(
                    onClick = { sheetState.hide() },
                    modifier = Modifier.semantics { contentDescription = "Done" },
                    colors = MochiButtonDefaults.colors(MochiButtonStyle.Filled),
                    navId = "done",
                    contentKey = "checkmark",
                ) {
                    MochiIonicon("checkmark")
                }
            },
        )
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp).navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(Modifier.height(12.dp))
            var graphMode by rememberSaveable { mutableIntStateOf(0) }
            var graphRangeIndex by rememberSaveable { mutableIntStateOf(0) }
            var pieMode by rememberSaveable { mutableIntStateOf(0) }
            // Cumulative values over the selected range by filled time (oldest first);
            // running totals still cover the full history up to each sampled entry.
            val graphData = remember(transactions, graphRangeIndex) {
                val chronological = transactions.sortedWith(
                    compareBy<Transaction> { it.timefilled }.thenBy { it.timereal },
                )
                // Range filter by filled time; every entry in range is sampled.
                val rangeDays = listOf(0L, 7L, 30L, 90L, 365L)[graphRangeIndex]
                val cutoff = if (rangeDays <= 0L) Long.MIN_VALUE else System.currentTimeMillis() - rangeDays * 24L * 60L * 60L * 1000L
                val sampledKeys = chronological
                    .filter { it.timefilled >= cutoff }
                    .map { it.timereal }
                    .toSet()
                var runningNet = 0L
                var cumReceive = 0L
                var cumGave = 0L
                val netValues = mutableListOf<Float>()
                val receivePoints = mutableListOf<MochiChartPoint>()
                val gavePoints = mutableListOf<MochiChartPoint>()
                var baselineAdded = false
                chronological.forEachIndexed { index, tx ->
                    val sampled = tx.timereal in sampledKeys
                    if (sampled && !baselineAdded) {
                        // Baseline at the window start: the cumulative balance just
                        // before the first sampled entry (0 when the range covers
                        // the full history), so even a single entry draws a line
                        // from the previous balance instead of a lone dot.
                        netValues += runningNet / 100f
                        receivePoints += MochiChartPoint("", cumReceive / 100f)
                        gavePoints += MochiChartPoint("", cumGave / 100f)
                        baselineAdded = true
                    }
                    if (tx.type == "Receive") {
                        runningNet += tx.amount
                        cumReceive += tx.amount
                    } else {
                        runningNet -= tx.amount
                        cumGave += tx.amount
                    }
                    if (sampled) {
                        // Empty x labels: no dates under the graph.
                        netValues += runningNet / 100f
                        receivePoints += MochiChartPoint("", cumReceive / 100f)
                        gavePoints += MochiChartPoint("", cumGave / 100f)
                    }
                }
                Triple(netValues, receivePoints, gavePoints)
            }
            // Cards scroll together; the range segment below stays pinned at the bottom.
            Column(
                modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()),
            ) {
            MochiListCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    // Filter inside the graph element, above the chart.
                    MochiSegmentedControl(
                        selectedIndex = graphMode,
                        onSelect = { graphMode = it },
                        items = persistentListOf("Net Balance", "Send / Receive"),
                        modifier = Modifier.width(270.dp),
                    )
                    Spacer(Modifier.height(16.dp))
                    if (graphData.first.isEmpty()) {
                        Text(
                            text = "No entries",
                            style = MochiTheme.textStyles.subhead,
                            color = MochiTheme.colorScheme.onSurfaceVariant,
                        )
                    } else {
                        val graphSpecs = remember(graphData, graphMode) {
                            if (graphMode == 0) {
                                listOf(GraphSeries(graphData.first, receiveColor, splitAtZero = true, name = "Net Balance"))
                            } else {
                                listOf(
                                    GraphSeries(graphData.second.map { it.value }, receiveColor, name = "Receive"),
                                    GraphSeries(graphData.third.map { it.value }, sendColor, name = "Send"),
                                )
                            }
                        }
                        GraphChart(
                            series = graphSpecs,
                            currencySymbol = currencySymbol,
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }
            }
            // Side-by-side bars (mochi Screen Time style): per-day Receive vs Send totals
            // over the same range/window as the line graph above.
            if (graphData.first.isNotEmpty()) {
                Spacer(Modifier.height(16.dp))
                val barSeries = remember(transactions, graphRangeIndex) {
                    val chronological = transactions.sortedWith(
                        compareBy<Transaction> { it.timefilled }.thenBy { it.timereal },
                    )
                    val rangeDays = listOf(0L, 7L, 30L, 90L, 365L)[graphRangeIndex]
                    val cutoff = if (rangeDays <= 0L) Long.MIN_VALUE else System.currentTimeMillis() - rangeDays * 24L * 60L * 60L * 1000L
                    val sampled = chronological.filter { it.timefilled >= cutoff }
                    val dayFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                    val labelFormat = SimpleDateFormat("dd MMM", Locale.getDefault())
                    val byDay = sampled.groupBy { dayFormat.format(Date(it.timefilled)) }
                    val days = byDay.keys.sorted()
                    persistentListOf(
                        MochiChartSeries(
                            "Receive",
                            days.map { day ->
                                val total = byDay[day].orEmpty()
                                    .filter { it.type == "Receive" }.sumOf { it.amount }
                                MochiChartPoint(labelFormat.format(dayFormat.parse(day)!!), total / 100f)
                            }.toImmutableList(),
                            receiveColor,
                        ),
                        MochiChartSeries(
                            "Send",
                            days.map { day ->
                                val total = byDay[day].orEmpty()
                                    .filter { it.type == "Send" }.sumOf { it.amount }
                                MochiChartPoint(labelFormat.format(dayFormat.parse(day)!!), total / 100f)
                            }.toImmutableList(),
                            sendColor,
                        ),
                    )
                }
                MochiListCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier.size(8.dp).background(receiveColor, androidx.compose.foundation.shape.CircleShape),
                            )
                            Text(
                                text = "Receive",
                                style = MochiTheme.textStyles.subhead,
                                color = MochiTheme.colorScheme.onSurfaceVariant,
                            )
                            Box(
                                modifier = Modifier.size(8.dp).background(sendColor, androidx.compose.foundation.shape.CircleShape),
                            )
                            Text(
                                text = "Send",
                                style = MochiTheme.textStyles.subhead,
                                color = MochiTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Spacer(Modifier.height(12.dp))
                        MochiBarChart(
                            series = barSeries,
                            modifier = Modifier.fillMaxWidth(),
                            arrangement = MochiBarArrangement.Grouped,
                            valueFormatter = { value -> formatCompactGraphAmount(value, currencySymbol) },
                        )
                    }
                }
            }
            // Category pie (mochi sector chart) at the very bottom graph: amount share
            // per category within the selected range, largest first.
            if (graphData.first.isNotEmpty()) {
                Spacer(Modifier.height(16.dp))
                var selectedSlice by remember { mutableStateOf<Int?>(null) }
                val categoryPoints = remember(transactions, graphRangeIndex, pieMode) {
                    val chronological = transactions.sortedWith(
                        compareBy<Transaction> { it.timefilled }.thenBy { it.timereal },
                    )
                    val rangeDays = listOf(0L, 7L, 30L, 90L, 365L)[graphRangeIndex]
                    val cutoff = if (rangeDays <= 0L) Long.MIN_VALUE else System.currentTimeMillis() - rangeDays * 24L * 60L * 60L * 1000L
                    val totals = linkedMapOf<String, Long>()
                    chronological.filter { it.timefilled >= cutoff }
                        .filter { tx ->
                            pieMode == 0 || (pieMode == 1 && tx.type == "Send") || (pieMode == 2 && tx.type == "Receive")
                        }
                        .forEach { tx ->
                        val key = tx.category.ifBlank { "Uncategorized" }
                        totals[key] = (totals[key] ?: 0L) + tx.amount
                    }
                    totals.entries.sortedByDescending { it.value }
                        .map { (label, minor) -> MochiChartPoint(label, minor / 100f) }
                        .toImmutableList()
                }
                val categoryTotalMinor = remember(categoryPoints) {
                    categoryPoints.sumOf { kotlin.math.round(it.value * 100f).toLong() }
                }
                MochiListCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        // Pie filter inside the pie element, above the chart.
                        MochiSegmentedControl(
                            selectedIndex = pieMode,
                            onSelect = { pieMode = it },
                            items = persistentListOf("All", "Send", "Receive"),
                            modifier = Modifier.width(240.dp),
                        )
                        Spacer(Modifier.height(16.dp))
                        if (categoryPoints.isEmpty()) {
                            Text(
                                text = "No entries",
                                style = MochiTheme.textStyles.subhead,
                                color = MochiTheme.colorScheme.onSurfaceVariant,
                            )
                        } else {
                        MochiSectorChart(
                            points = categoryPoints,
                            modifier = Modifier.fillMaxWidth().height(216.dp),
                            valueFormatter = { value -> formatCompactGraphAmount(value, currencySymbol) },
                            onSelectionChange = { selectedSlice = it },
                        ) { selected ->
                            val item = selected?.let { categoryPoints.getOrNull(it) }
                            val label = item?.label ?: "Total"
                            val minor = item?.let { kotlin.math.round(it.value * 100f).toLong() } ?: categoryTotalMinor
                            val detail = if (item != null && categoryTotalMinor > 0) {
                                "${(minor * 100f / categoryTotalMinor).roundToInt()}%"
                            } else if (categoryPoints.size == 1) {
                                "1 category"
                            } else {
                                "${categoryPoints.size} categories"
                            }
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(1.dp),
                            ) {
                                MochiBlurText(
                                    text = label,
                                    style = MochiTheme.textStyles.footnote,
                                    color = MochiTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    minFontScale = 0.85f,
                                    contentAlignment = Alignment.Center,
                                )
                                MochiCounterText(
                                    value = minor,
                                    style = MochiTheme.textStyles.titleLarge.emphasized(),
                                    color = MochiTheme.colorScheme.onSurface,
                                    format = { currencySymbol + formatAmountInput(minorUnitsToAmount(kotlin.math.abs(it))) },
                                )
                                MochiBlurText(
                                    text = detail,
                                    style = MochiTheme.textStyles.labelSmall,
                                    color = MochiTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    minFontScale = 0.85f,
                                    contentAlignment = Alignment.Center,
                                )
                            }
                        }
                        }
                    }
                }
            }
            }
            Spacer(Modifier.height(16.dp))
            // Range filter pinned at the very bottom of the graph page.
            MochiSegmentedControl(
                selectedIndex = graphRangeIndex,
                onSelect = { graphRangeIndex = it },
                items = persistentListOf("All", "7 days", "30 days", "90 days", "365 days"),
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(16.dp))
        }
    }
}

// Content of the share/download options: toggles card + PDF/JPG buttons pinned
// to the bottom. Shared by the standalone drawer and the info drawer's page.
@Composable
fun ShareOptionsContent(
    personName: String,
    transactions: List<Transaction>,
    currencySymbol: String,
    netMinor: Long,
    downloadMode: Boolean,
    toastState: MochiToastState,
    onClose: () -> Unit,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var fromLastClear by rememberSaveable { mutableStateOf(true) }
    var showNote by rememberSaveable { mutableStateOf(false) }
    Column(Modifier.fillMaxSize()) {
        Spacer(Modifier.height(8.dp))
        MochiListCard(modifier = Modifier.padding(horizontal = 16.dp)) {
            MochiListRow(
                title = "From last clear",
                titleTrailing = {
                    InfoPopoverButton(
                        heading = "From last clear",
                        description = "When this option is turned on, the exported file includes only the entries recorded after the last time the net balance returned to zero. Earlier, fully settled entries are left out.\n\nWhen it is turned off, the file includes the complete entry history, from the very first entry to the most recent one.",
                    )
                },
                trailing = {
                    MochiSwitch(
                        checked = fromLastClear,
                        onCheckedChange = { fromLastClear = it },
                    )
                },
            )
            MochiListRow(
                title = "Show Note",
                trailing = {
                    MochiSwitch(
                        checked = showNote,
                        onCheckedChange = { showNote = it },
                    )
                },
            )
        }
        Spacer(Modifier.weight(1f))
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp).navigationBarsPadding(),
        ) {
            MochiButton(
                onClick = {
                    scope.launch {
                        val entries = ShareExport.selectEntries(transactions, fromLastClear)
                        if (downloadMode) {
                            val savedName = withContext(Dispatchers.IO) {
                                ShareExport.saveToDownloads(context, personName, "PDF", "pdf", "application/pdf") { out ->
                                    ShareExport.writePdf(out, personName, currencySymbol, netMinor, entries, showNote)
                                }
                            }
                            onClose()
                            if (savedName != null) {
                                toastState.show(
                                    title = "Saved to BroDue/PDF",
                                    subtitle = savedName,
                                    icon = { tint ->
                                        Image(
                                            imageVector = IonIcons.DownloadOutline,
                                            contentDescription = null,
                                            colorFilter = ColorFilter.tint(tint),
                                            modifier = Modifier.size(24.dp),
                                        )
                                    },
                                    durationMillis = 3500,
                                )
                            } else {
                                toastState.show(title = "Couldn't save the file", durationMillis = 3500)
                            }
                        } else {
                            val files = withContext(Dispatchers.IO) {
                                listOf(ShareExport.buildPdf(context, personName, currencySymbol, netMinor, entries, showNote))
                            }
                            ShareExport.shareFiles(context, files, "application/pdf", "Share PDF")
                        }
                    }
                },
                modifier = Modifier.weight(1f),
            ) {
                Image(
                    imageVector = IonIcons.DocumentTextOutline,
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(LocalContentColor.current),
                    modifier = Modifier.size(22.dp),
                )
                Spacer(Modifier.width(8.dp))
                Text(text = "PDF", minFontScale = 0.99f)
            }
            MochiButton(
                onClick = {
                    scope.launch {
                        val entries = ShareExport.selectEntries(transactions, fromLastClear)
                        if (downloadMode) {
                            val savedName = withContext(Dispatchers.IO) {
                                ShareExport.saveToDownloads(context, personName, "JPG", "jpg", "image/jpeg") { out ->
                                    ShareExport.writeJpg(out, personName, currencySymbol, netMinor, entries, showNote)
                                }
                            }
                            onClose()
                            if (savedName != null) {
                                toastState.show(
                                    title = "Saved to BroDue/JPG",
                                    subtitle = savedName,
                                    icon = { tint ->
                                        Image(
                                            imageVector = IonIcons.DownloadOutline,
                                            contentDescription = null,
                                            colorFilter = ColorFilter.tint(tint),
                                            modifier = Modifier.size(24.dp),
                                        )
                                    },
                                    durationMillis = 3500,
                                )
                            } else {
                                toastState.show(title = "Couldn't save the file", durationMillis = 3500)
                            }
                        } else {
                            val files = withContext(Dispatchers.IO) {
                                ShareExport.buildJpgs(context, personName, currencySymbol, netMinor, entries, showNote)
                            }
                            ShareExport.shareFiles(context, files, "image/jpeg", "Share JPG")
                        }
                    }
                },
                modifier = Modifier.weight(1f),
            ) {
                Image(
                    imageVector = IonIcons.ImageOutline,
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(LocalContentColor.current),
                    modifier = Modifier.size(22.dp),
                )
                Spacer(Modifier.width(8.dp))
                Text(text = "JPG", minFontScale = 0.99f)
            }
        }
    }
}

// Standalone share/download drawer (half-height): same options content, mode
// synced from the caller whenever the sheet is opened in share or download mode.
@Composable
fun ShareDownloadDrawer(
    sheetState: MochiSheetState,
    downloadMode: Boolean,
    person: Person,
    transactions: List<Transaction>,
    currencySymbol: String,
    netMinor: Long,
    toastState: MochiToastState,
) {
    var mode by remember { mutableStateOf(downloadMode) }
    LaunchedEffect(downloadMode) { mode = downloadMode }
    BroDueSheet(state = sheetState) {
        AutoUnfocusOnPageChange(sheetState = sheetState)
        MochiSheetHeader(
            title = if (mode) "Download" else "Share",
            navigationIcon = {
                MochiBarIconButton(
                    onClick = { sheetState.hide() },
                    modifier = Modifier.semantics { contentDescription = "Close" },
                ) {
                    MochiIonicon("close")
                }
            },
            actions = {
                // OK: same accent checkmark button as the graph header.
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
        ShareOptionsContent(
            personName = person.name,
            transactions = transactions,
            currencySymbol = currencySymbol,
            netMinor = netMinor,
            downloadMode = mode,
            toastState = toastState,
            onClose = { sheetState.hide() },
        )
    }
}

private const val InfoRoute = "info"
private const val ShareOptionsRoute = "share-options"
private const val EditPersonRoute = "edit-person"

// Same currency list as the Add Person sheet (label to symbol).
private val personCurrencyOptions = listOf(
    "Rupee" to "₹", "Dollar" to "$", "Euro" to "€", "Pound" to "£", "Yen/Yuan" to "¥",
    "Ruble" to "₽", "Won" to "₩", "Lira" to "₺", "Peso" to "₱", "Dong" to "₫",
)

private val personNameWhitespace = Regex("\\s+")

// Same name rules as Add Person: single-spaced, no leading space, max 30 chars.
internal fun sanitizePersonName(input: String): String =
    input.replace(personNameWhitespace, " ").trimStart().take(30)

// Archive undo toast (countdown ring + Undo), shown from a page-level toast host
// right after archiving; Undo flips the archived flag back.
internal fun showArchiveUndoToast(
    toastState: MochiToastState,
    context: Context,
    archivedPerson: Person,
    onPersonUpdated: (Person) -> Unit,
) {
    toastState.showUndo(title = "${archivedPerson.name} - Archived", actionLabel = "Undo") {
        val restored = archivedPerson.copy(archived = false)
        PersonStore.save(context, PersonStore.load(context).map { if (it.id == archivedPerson.id) restored else it })
        onPersonUpdated(restored)
        // Archive is local-only: nothing to sync on undo.
    }
}

// Plain toast shown when a person is unarchived/restored (no undo action).
internal fun showRestoredToast(toastState: MochiToastState, person: Person) {
    toastState.show(
        title = "${person.name} - Restored",
        icon = { tint ->
            Image(
                imageVector = IonIcons.Refresh,
                contentDescription = null,
                colorFilter = ColorFilter.tint(tint),
                modifier = Modifier.size(24.dp),
            )
        },
        durationMillis = 3500,
    )
}

// Entry-deleted undo toast: title is the formatted amount, Undo re-inserts the entry.
internal fun showEntryDeletedUndoToast(toastState: MochiToastState, amountText: String, onUndo: () -> Unit) {
    toastState.showUndo(title = "$amountText - Deleted", actionLabel = "Undo") { onUndo() }
}

// Person-deleted undo toast: Undo restores the person and all their entries.
internal fun showPersonDeletedUndoToast(toastState: MochiToastState, personName: String, onUndo: () -> Unit) {
    toastState.showUndo(title = "$personName - Deleted", actionLabel = "Undo") { onUndo() }
}

@Composable
fun PersonInfoDrawer(
    sheetState: MochiSheetState,
    person: Person,
    transactions: List<Transaction>,
    currencySymbol: String,
    netMinor: Long,
    onPersonUpdated: (Person) -> Unit,
    onArchived: () -> Unit,
    onArchiveUndoToast: ((Person) -> Unit)? = null,
    onUnarchivedToast: ((Person) -> Unit)? = null,
) {
    val infoNav = rememberMochiNavigator(InfoRoute)
    // Reset to the root page only once the close animation has fully finished
    // (onDismiss): resetting on isVisible popped during the exit slide, so the
    // inner page slid back to Info while the drawer was still closing.
    BroDueSheet(
        state = sheetState,
        navigator = infoNav,
        onDismiss = { if (infoNav.canPop) infoNav.popTo(0) },
    ) {
        PersonInfoContent(
            person = person,
            transactions = transactions,
            currencySymbol = currencySymbol,
            netMinor = netMinor,
            onPersonUpdated = onPersonUpdated,
            onArchived = onArchived,
            onArchiveUndoToast = onArchiveUndoToast,
            onUnarchivedToast = onUnarchivedToast,
            onCloseSheet = { sheetState.hide() },
            sheetState = sheetState,
            navigator = infoNav,
        )
    }
}

// The info drawer's pages (root info, share/download options, edit person) without
// the sheet around them, so other hosts (e.g. the archive drawer's NavHost) can
// embed them as pages. [onCloseSheet] replaces sheetState.hide() for close/OK.
@Composable
internal fun PersonInfoContent(
    person: Person,
    transactions: List<Transaction>,
    currencySymbol: String,
    netMinor: Long,
    onPersonUpdated: (Person) -> Unit,
    onArchived: () -> Unit,
    onArchiveUndoToast: ((Person) -> Unit)? = null,
    onUnarchivedToast: ((Person) -> Unit)? = null,
    onCloseSheet: () -> Unit,
    sheetState: MochiSheetState? = null,
    navigator: MochiNavigator? = null,
) {
    val context = LocalContext.current
    val palette = LocalIosPalette.current
    val receiveColor = palette.green
    val sendColor = palette.red
    val infoNav = navigator ?: rememberMochiNavigator(InfoRoute)
    val shareToast = rememberMochiToastState()
    val scope = rememberCoroutineScope()
    var shareDownloadMode by rememberSaveable { mutableStateOf(false) }
    var personEditSaving by remember { mutableStateOf(false) }
    var saveButtonWidthPx by remember { mutableIntStateOf(0) }
    var editName by remember { mutableStateOf("") }
    var editMobile by remember { mutableStateOf("") }
    var editCurrencyIndex by remember { mutableIntStateOf(0) }
    var editCurrencyExpanded by remember { mutableStateOf(false) }
    val totalReceived = transactions.filter { it.type == "Receive" }.sumOf { it.amount }
    val totalGave = transactions.filter { it.type == "Send" }.sumOf { it.amount }
    val receivedCount = transactions.count { it.type == "Receive" }
    val gaveCount = transactions.count { it.type == "Send" }
    fun personSyncFailureTitle(result: SyncResult): String = when (result.status) {
        SyncStatus.NOT_SIGNED_IN -> "Couldn't save - sign in to sync"
        SyncStatus.QUOTA_FULL -> "Couldn't save - sync limit reached"
        SyncStatus.FORBIDDEN -> "Only the owner can do this"
        else -> "Couldn't save - check your internet and try again"
    }

    // Saves the edit page: updates the stored person (transactions stay keyed by
    // the stable id, so nothing moves) and notifies the caller (Home/Logs refresh).
    // Synced persons save to the server first (owner-only PATCH) so the change
    // reaches every device; the edit page stays open on failure for retry.
    fun savePersonEdit() {
        val old = person
        if (old.frozen) return
        val updated = old.copy(
            name = editName.trim(),
            mobile = editMobile.trim(),
            currency = personCurrencyOptions[editCurrencyIndex].second,
        )
        if (updated == old) {
            infoNav.pop()
            return
        }
        fun applyLocal(saved: Person) {
            PersonStore.save(context, PersonStore.load(context).map { if (it.id == saved.id) saved else it })
            // Transactions are keyed by the person's stable id, so edits never move them.
            onPersonUpdated(saved)
            infoNav.pop()
        }
        if (!old.syncEnabled) {
            applyLocal(updated)
            return
        }
        personEditSaving = true
        scope.launch {
            val result = SyncManager.updatePersonDetails(context, updated)
            if (result.status == SyncStatus.SYNCED) {
                // Keep personEditSaving=true while popping so the exit element
                // is the loading pill, morphing into the Info page's Edit button.
                // Reset shortly after the morph finishes so reopening the
                // page never inherits a stuck loading state.
                applyLocal(updated.copy(syncVersion = result.version.coerceAtLeast(updated.syncVersion)))
                delay(600)
                personEditSaving = false
            } else {
                personEditSaving = false
                shareToast.show(title = personSyncFailureTitle(result), durationMillis = 4000)
            }
        }
    }

    // Archives/unarchives this person: only the archived flag changes; the person
    // record and all transactions stay exactly as they are. Archive is a
    // local-only feature (never stored on or fetched from the database),
    // for synced and local persons alike.
    fun setPersonArchived(archived: Boolean) {
        val old = person
        if (old.syncEnabled) return // synced persons cannot be archived until sync is off / group left
        if (old.archived == archived) return
        val saved = old.copy(archived = archived)
        PersonStore.save(context, PersonStore.load(context).map { if (it.id == saved.id) saved else it })
        onPersonUpdated(saved)
        if (archived) {
            onArchiveUndoToast?.invoke(saved)
            onArchived()
        } else {
            onUnarchivedToast?.invoke(saved)
        }
    }
    MochiToastHost(state = shareToast)
    AutoUnfocusOnPageChange(navigator = infoNav, sheetState = sheetState)
    MochiNavHost(infoNav) { route ->
            when (route) {
                ShareOptionsRoute -> {
                    Column(Modifier.fillMaxSize().navigationBarsPadding()) {
                        MochiSheetHeader(
                            title = if (shareDownloadMode) "Download" else "Share",
                            navigationIcon = { MochiBackButton() },
                            actions = {
                                // OK: same accent checkmark button as the graph header.
                                MochiBarIconButton(
                                    onClick = { onCloseSheet() },
                                    modifier = Modifier.semantics { contentDescription = "OK" },
                                    colors = MochiButtonDefaults.colors(MochiButtonStyle.Filled),
                                    navId = "done",
                                    contentKey = "checkmark",
                                ) {
                                    MochiIonicon("checkmark")
                                }
                            },
                        )
                        ShareOptionsContent(
                            personName = person.name,
                            transactions = transactions,
                            currencySymbol = currencySymbol,
                            netMinor = netMinor,
                            downloadMode = shareDownloadMode,
                            toastState = shareToast,
                            onClose = { onCloseSheet() },
                        )
                    }
                }
                EditPersonRoute -> {
                    Column(Modifier.fillMaxSize()) {
                        val editedSymbol = personCurrencyOptions[editCurrencyIndex].second
                        val changed = person != null &&
                            (editName.trim() != person.name ||
                                editMobile.trim() != person.mobile ||
                                editedSymbol != person.currency)
                        val canSavePerson = editName.isNotBlank() && changed
                        val editCurrencyItems = remember {
                            persistentListOf(
                                currencyItem("Rupee", "₹"),
                                currencyItem("Dollar", "$"),
                                currencyItem("Euro", "€"),
                                currencyItem("Pound", "£"),
                                currencyItem("Yen/Yuan", "¥"),
                                currencyItem("Ruble", "₽"),
                                currencyItem("Won", "₩"),
                                currencyItem("Lira", "₺"),
                                currencyItem("Peso", "₱"),
                                currencyItem("Dong", "₫"),
                            )
                        }
                        MochiSheetHeader(
                            title = "Edit Person",
                            navigationIcon = { MochiBackButton() },
                            actions = {
                                // Static shell (morphs with the Info page's Edit
                                // pencil via navId "edit"); only its content
                                // crossfades — "Save" blurs out, spinner blurs in.
                                val savePersonColors = if (canSavePerson) {
                                    MochiButtonDefaults.colors(MochiButtonStyle.Filled)
                                } else {
                                    MochiButtonDefaults.barColors()
                                }
                                // Shell text stays real (so it morphs with the
                                // button across pages); only its color fades
                                // out while the spinner blurs in.
                                val saveTextAlpha by animateFloatAsState(if (personEditSaving) 0f else 1f, tween(150))
                                Box(contentAlignment = Alignment.Center) {
                                    // Invisible measuring copy: captures exact Save width.
                                    MochiBarButton(
                                        text = "Save",
                                        onClick = {},
                                        enabled = false,
                                        colors = savePersonColors,
                                        modifier = Modifier
                                            .alpha(0f)
                                            .onGloballyPositioned { if (it.size.width > 0) saveButtonWidthPx = it.size.width },
                                    )
                                    MochiBarButton(
                                        text = "Save",
                                        onClick = {
                                            if (!personEditSaving && canSavePerson) {
                                                savePersonEdit()
                                            }
                                        },
                                        enabled = personEditSaving || canSavePerson,
                                        colors = savePersonColors.copy(content = savePersonColors.content.copy(alpha = saveTextAlpha)),
                                        modifier = Modifier
                                            .then(
                                                if (saveButtonWidthPx > 0) {
                                                    Modifier.width(with(LocalDensity.current) { saveButtonWidthPx.toDp() })
                                                } else {
                                                    Modifier
                                                },
                                            )
                                            .semantics { contentDescription = if (personEditSaving) "Saving" else "Save" },
                                        navId = "edit",
                                    )
                                    MochiBlurCrossfade(personEditSaving, transition = MochiBlurTransitions.Subtle, contentAlignment = Alignment.Center) { isSaving ->
                                        if (isSaving) {
                                            MochiActivityIndicator(
                                                size = 18.dp,
                                                color = if (canSavePerson) Color.White else MochiTheme.colorScheme.onSurfaceVariant,
                                            )
                                        } else {
                                            Box(Modifier.size(18.dp))
                                        }
                                    }
                                }
                            },
                        )
                        Spacer(Modifier.height(8.dp))
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp),
                        ) {
                            MochiTextField(
                                value = editName,
                                onValueChange = { editName = sanitizePersonName(it) },
                                placeholder = "Name",
                                leading = { MochiIonicon("person", style = MochiIconStyle.Filled) },
                                keyboardOptions = KeyboardOptions(
                                    capitalization = KeyboardCapitalization.Words,
                                ),
                            )
                            MobileNumberField(
                                value = editMobile,
                                onValueChange = { editMobile = it },
                            )
                            MochiListCard {
                                MochiListRow(
                                    title = "Currency",
                                    trailing = {
                                        MochiDropdown(
                                            expanded = editCurrencyExpanded,
                                            onExpandedChange = { editCurrencyExpanded = it },
                                            items = editCurrencyItems,
                                            onItemClick = { editCurrencyIndex = it },
                                            selectedIndex = editCurrencyIndex,
                                            colors = MochiDropdownDefaults.dropdownColors(
                                                buttonColor = MochiDefaults.fill(),
                                                buttonContentColor = MochiTheme.colorScheme.onSurface,
                                            ),
                                            behavior = MochiDropdownDefaults.behavior(
                                                openMode = MochiOpenMode.Cover,
                                                align = MochiAlign.End,
                                                liquidCover = true,
                                            ),
                                            buttonMinHeight = 34.dp,
                                            buttonPadding = PaddingValues(start = 12.dp, end = 10.dp),
                                        ) {
                                            MochiBlurText(
                                                personCurrencyOptions[editCurrencyIndex].second,
                                                color = MochiTheme.colorScheme.onSurface,
                                                style = MochiTheme.textStyles.body.copy(fontWeight = FontWeight.SemiBold),
                                                minFontScale = 0.99f,
                                            )
                                            Spacer(Modifier.width(6.dp))
                                            MochiBlurText(
                                                personCurrencyOptions[editCurrencyIndex].first,
                                                style = MochiTheme.textStyles.body,
                                                minFontScale = 0.99f,
                                            )
                                            Spacer(Modifier.width(6.dp))
                                            MochiIonicon("chevron-expand", size = 13.dp)
                                        }
                                    },
                                )
                            }
                        }
                    }
                }
                else -> {
                    Column(Modifier.fillMaxSize()) {
                        MochiSheetHeader(
                            title = "",
                            navigationIcon = {
                                // Same navId as MochiBackButton on pushed pages, different
                                // contentKey: mochi morphs this close icon into the back
                                // chevron when a page is pushed, and back on pop.
                                MochiBarIconButton(
                                    onClick = { onCloseSheet() },
                                    modifier = Modifier.semantics { contentDescription = "Close" },
                                    navId = "mochi.back",
                                    contentKey = "close",
                                ) {
                                    MochiIonicon("close")
                                }
                            },
                            actions = {
                                // Edit button like the entry drawer's: create icon only.
                                // Owner-only on synced persons (viewers/writers don't see it);
                                // frozen detached copies are read-only too.
                                if (person.isSyncOwner && !person.frozen) {
                                MochiBarIconButton(
                                    onClick = {
                                        personEditSaving = false
                                        editName = person.name
                                        editMobile = person.mobile.orEmpty()
                                        editCurrencyIndex = personCurrencyOptions
                                            .indexOfFirst { it.second == person.currency }
                                            .takeIf { it >= 0 } ?: 0
                                        infoNav.pushOnce(EditPersonRoute)
                                    },
                                    modifier = Modifier.semantics { contentDescription = "Edit" },
                                    navId = "edit",
                                    contentKey = "create",
                                ) {
                                    MochiIonicon("create")
                                }
                                } else {
                                    // No Edit affordance by role: OK fills the slot.
                                    MochiBarIconButton(
                                        onClick = { onCloseSheet() },
                                        modifier = Modifier.semantics { contentDescription = "OK" },
                                        colors = MochiButtonDefaults.colors(MochiButtonStyle.Filled),
                                        navId = "done",
                                        contentKey = "checkmark",
                                    ) {
                                        MochiIonicon("checkmark")
                                    }
                                }
                            },
                        )
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp).navigationBarsPadding(),
        ) {
            // Avatar, name and actions, centered.
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                // Same initials rule as the Home avatar: max two letters, only from multi-word names.
                val initials = (person.effectiveDisplayName).trim().split(Regex("\\s+"))
                    .filter { it.isNotEmpty() }
                    .take(2)
                    .joinToString("") { it.first().uppercase() }
                Box {
                    MochiAvatar(initials = initials, size = 120.dp)
                    if (person.showsOwnerPhoto) {
                        AsyncImage(
                            model = person.ownerPhotoUrl,
                            contentDescription = person.effectiveDisplayName,
                            contentScale = androidx.compose.ui.layout.ContentScale.Crop,
                            modifier = Modifier.size(120.dp).clip(androidx.compose.foundation.shape.CircleShape),
                        )
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text(
                    text = person.effectiveDisplayName,
                    modifier = Modifier.fillMaxWidth(),
                    style = MochiTheme.textStyles.largeTitle.copy(textAlign = TextAlign.Center),
                    color = MochiTheme.colorScheme.onSurface,
                    maxLines = 2,
                )
                if (person.showsAsOwner) {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = person.name,
                        modifier = Modifier.fillMaxWidth(),
                        style = MochiTheme.textStyles.footnote.copy(textAlign = TextAlign.Center),
                        color = MochiTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                    )
                }
                Spacer(Modifier.height(20.dp))
                val mobile = person.mobile.orEmpty()
                MochiButtonGroup {
                    MochiIconButton(
                        onClick = {
                            runCatching {
                                context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$mobile")))
                            }
                        },
                        enabled = mobile.isNotBlank(),
                        modifier = Modifier.semantics { contentDescription = "Call" },
                    ) {
                        Image(
                            imageVector = IonIcons.CallOutline,
                            contentDescription = null,
                            colorFilter = ColorFilter.tint(LocalContentColor.current),
                            modifier = Modifier.size(22.dp),
                        )
                    }
                    MochiButton(
                        onClick = {
                            shareDownloadMode = true
                            infoNav.pushOnce(ShareOptionsRoute)
                        },
                        modifier = Modifier.semantics { contentDescription = "Download" },
                    ) {
                        Image(
                            imageVector = IonIcons.DownloadOutline,
                            contentDescription = null,
                            colorFilter = ColorFilter.tint(LocalContentColor.current),
                            modifier = Modifier.size(22.dp),
                        )
                        // minFontScale ~1 stops mochi's button autosize from shrinking the
                        // label to fit the group's first (capped) measure on first open.
                        Text(text = "Download", minFontScale = 0.99f)
                    }
                    MochiIconButton(
                        onClick = {
                            shareDownloadMode = false
                            infoNav.pushOnce(ShareOptionsRoute)
                        },
                        modifier = Modifier.semantics { contentDescription = "Share" },
                    ) {
                        Image(
                            imageVector = IonIcons.ShareOutline,
                            contentDescription = null,
                            colorFilter = ColorFilter.tint(LocalContentColor.current),
                            modifier = Modifier.size(22.dp),
                        )
                    }
                }
            }
            Spacer(Modifier.height(24.dp))
            // Net balance under the buttons, on a card background like the entries,
            // with a much larger value, centered.
            val netText = currencySymbol + formatAmountInput(minorUnitsToAmount(kotlin.math.abs(netMinor)))
            val netColor = when {
                netMinor > 0 -> receiveColor
                netMinor < 0 -> sendColor
                else -> MochiTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            }
            MochiListCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = "Net Balance",
                        style = MochiTheme.textStyles.subhead,
                        color = MochiTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = if (netMinor < 0) "-$netText" else netText,
                        style = MochiTheme.textStyles.largeTitle.copy(
                            fontSize = 44.sp,
                            lineHeight = 52.sp,
                            fontWeight = FontWeight.Bold,
                        ),
                        color = netColor,
                    )
                }
            }
            Spacer(Modifier.height(16.dp))
            // Received and gave totals, laid out like the entry rows on this page:
            // accent tile with arrow, bold label, amount at the right in entry size.
            MochiListCard(modifier = Modifier.fillMaxWidth()) {
                MochiListRow(
                    title = "",
                    titleTrailing = {
                        Column(horizontalAlignment = Alignment.Start) {
                            Text(
                                text = "Received",
                                style = MochiTheme.textStyles.subhead.copy(fontWeight = FontWeight.Bold),
                                color = MochiTheme.colorScheme.onSurface.copy(alpha = 0.75f),
                            )
                            Text(
                                text = if (receivedCount == 1) "1 entry" else "$receivedCount entries",
                                style = MochiTheme.textStyles.footnote,
                                color = MochiTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    },
                    trailing = {
                        Text(
                            text = currencySymbol + formatAmountInput(minorUnitsToAmount(totalReceived)),
                            style = MochiTheme.textStyles.subhead.copy(fontWeight = FontWeight.Bold),
                            color = receiveColor,
                        )
                    },
                    leadingStyle = MochiListLeadingStyle.Tile,
                    leadingSize = 34.dp,
                    leading = {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .background(
                                    receiveColor.copy(alpha = 0.18f),
                                    MochiRoundedRectangle(MochiListDefaults.LeadingCorner),
                                ),
                            contentAlignment = Alignment.Center,
                        ) {
                            Image(
                                imageVector = IonIcons.ArrowDown,
                                contentDescription = null,
                                colorFilter = ColorFilter.tint(receiveColor),
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    },
                )
                MochiListRow(
                    title = "",
                    titleTrailing = {
                        Column(horizontalAlignment = Alignment.Start) {
                            Text(
                                text = "Gave",
                                style = MochiTheme.textStyles.subhead.copy(fontWeight = FontWeight.Bold),
                                color = MochiTheme.colorScheme.onSurface.copy(alpha = 0.75f),
                            )
                            Text(
                                text = if (gaveCount == 1) "1 entry" else "$gaveCount entries",
                                style = MochiTheme.textStyles.footnote,
                                color = MochiTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    },
                    trailing = {
                        Text(
                            text = currencySymbol + formatAmountInput(minorUnitsToAmount(totalGave)),
                            style = MochiTheme.textStyles.subhead.copy(fontWeight = FontWeight.Bold),
                            color = sendColor,
                        )
                    },
                    leadingStyle = MochiListLeadingStyle.Tile,
                    leadingSize = 34.dp,
                    leading = {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .background(
                                    sendColor.copy(alpha = 0.18f),
                                    MochiRoundedRectangle(MochiListDefaults.LeadingCorner),
                                ),
                            contentAlignment = Alignment.Center,
                        ) {
                            Image(
                                imageVector = IonIcons.ArrowUp,
                                contentDescription = null,
                                colorFilter = ColorFilter.tint(sendColor),
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    },
                )
            }
            Spacer(Modifier.weight(1f))
            // Favorite toggle: star morphs outline -> filled with a subtle gold tint.
            val favoriteColors = if (person.favorite) {
                MochiButtonDefaults.colors(MochiButtonStyle.Tonal).copy(
                    container = Color(0xFFC99800).copy(alpha = 0.18f),
                    content = if (MochiTheme.colorScheme.isDark) Color(0xFFE8B93C) else Color(0xFF8A6D00),
                )
            } else {
                MochiButtonDefaults.colors(MochiButtonStyle.Tonal)
            }
            MochiButton(
                onClick = {
                    val updated = person.copy(favorite = !person.favorite)
                    PersonStore.save(context, PersonStore.load(context).map { if (it.id == person.id) updated else it })
                    onPersonUpdated(updated)
                },
                modifier = Modifier.fillMaxWidth(),
                colors = favoriteColors,
            ) {
                val starIcon = rememberMochiIonicon("star", if (person.favorite) MochiIconStyle.Filled else MochiIconStyle.Outline)
                starIcon?.let { MochiMorphIcon(it, size = 22.dp) }
                Text(text = "Favorite", minFontScale = 0.99f)
            }
            Spacer(Modifier.height(12.dp))
            // Archive: single tap opens the confirmation popup (same as Home's).
            // Only sets the archived flag (person hidden from Home main list, kept
            // under Archived); no data is deleted.
            // Archive is local-only, and locked entirely while synced:
            // turn sync off (owner) or leave the group (member) first.
            // The two states blur-crossfade into each other when sync toggles.
            var showArchiveConfirm by remember { mutableStateOf(false) }
            var showSyncOffConfirm by remember { mutableStateOf(false) }
            var syncOffInProgress by remember { mutableStateOf(false) }
            MochiBlurCrossfade(person.syncEnabled, modifier = Modifier.fillMaxWidth()) { synced ->
                if (!synced) {
            MochiButton(
                onClick = {
                    if (person.archived) {
                        setPersonArchived(false)
                    } else {
                        showArchiveConfirm = true
                    }
                },
                // Archive (destructive-ish) gets a subtle red tint; Unarchive stays neutral.
                colors = if (person.archived) {
                    MochiButtonDefaults.colors(MochiButtonStyle.Tonal)
                } else {
                    val archiveRed = LocalIosPalette.current.red
                    MochiButtonDefaults.colors(MochiButtonStyle.Tonal).copy(
                        container = archiveRed.copy(alpha = 0.15f),
                        content = archiveRed,
                        pressedContainer = archiveRed.copy(alpha = 0.22f),
                    )
                },
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
                    .semantics { contentDescription = if (person.archived == true) "Unarchive" else "Archive" },
            ) {
                Image(
                    imageVector = IonIcons.ArchiveOutline,
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(LocalContentColor.current),
                    modifier = Modifier.size(22.dp),
                )
                Text(
                    text = if (person.archived == true) "Unarchive" else "Archive",
                    minFontScale = 0.99f,
                )
            }
            if (showArchiveConfirm) {
                MochiDialog(
                    visible = true,
                    onDismissRequest = { showArchiveConfirm = false },
                    title = "Archive \"${person.name}\"?",
                    message = "\"${person.name}\" will be moved to Archived and hidden from Home. Nothing will be deleted. All entries and data remain unchanged, and you can restore this person anytime from the Archived drawer in Logs.",
                    colors = MochiDialogDefaults.colors(container = MochiTheme.colorScheme.surfaceContainerLowest, message = MochiTheme.colorScheme.onSurfaceVariant),
                    actions = persistentListOf(
                        MochiDialogAction(
                            label = "Cancel",
                            role = MochiDialogActionRole.Cancel,
                            onClick = { showArchiveConfirm = false },
                        ),
                        MochiDialogAction(
                            label = "Archive",
                            role = MochiDialogActionRole.Destructive,
                            onClick = {
                                showArchiveConfirm = false
                                setPersonArchived(true)
                            },
                        ),
                    ),
                )
            }
                } else {
                // Synced persons can't be archived: owner disables sync,
                // member leaves the group (both confirmed in a dialog).
                val syncOffLabel = if (person.isSyncOwner) "Disable Sync" else "Leave the Group"
                val syncOffIcon = if (person.isSyncOwner) IonIcons.CloudOfflineOutline else IonIcons.ExitOutline
                val syncRed = LocalIosPalette.current.red
                MochiButton(
                    onClick = { showSyncOffConfirm = true },
                    colors = MochiButtonDefaults.colors(MochiButtonStyle.Tonal).copy(
                        container = syncRed.copy(alpha = 0.15f),
                        content = syncRed,
                        pressedContainer = syncRed.copy(alpha = 0.22f),
                    ),
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
                        .semantics { contentDescription = syncOffLabel },
                ) {
                    Image(
                        imageVector = syncOffIcon,
                        contentDescription = null,
                        colorFilter = ColorFilter.tint(LocalContentColor.current),
                        modifier = Modifier.size(22.dp),
                    )
                    Text(
                        text = syncOffLabel,
                        minFontScale = 0.99f,
                    )
                }
                if (showSyncOffConfirm) {
                    MochiDialog(
                        visible = true,
                        onDismissRequest = { if (!syncOffInProgress) showSyncOffConfirm = false },
                        title = if (person.isSyncOwner) "Disable sync?" else "Leave the group?",
                        message = if (person.isSyncOwner) {
                            "Syncing will stop for \"${person.name}\". Its cloud copy will be removed for everyone in the group. A copy stays on this device."
                        } else {
                            "You will leave this group and lose access to its cloud data. A copy stays on this device."
                        },
                        colors = MochiDialogDefaults.colors(container = MochiTheme.colorScheme.surfaceContainerLowest, message = MochiTheme.colorScheme.onSurfaceVariant),
                        actions = persistentListOf(
                            MochiDialogAction(
                                label = "Cancel",
                                role = MochiDialogActionRole.Cancel,
                                onClick = { if (!syncOffInProgress) showSyncOffConfirm = false },
                            ),
                            MochiDialogAction(
                                label = if (syncOffInProgress) {
                                    if (person.isSyncOwner) "Disabling…" else "Leaving…"
                                } else {
                                    syncOffLabel
                                },
                                role = MochiDialogActionRole.Destructive,
                                holdToConfirm = true,
                                onClick = {
                                    if (syncOffInProgress) return@MochiDialogAction
                                    syncOffInProgress = true
                                    scope.launch {
                                        val storedPerson = PersonStore.load(context).firstOrNull { it.id == person.id } ?: person
                                        if (!SyncManager.fetchPendingBeforeDetach(context, storedPerson)) {
                                            syncOffInProgress = false
                                            showSyncOffConfirm = false
                                            shareToast.show(
                                                title = "Couldn't fetch latest entries - check your internet and try again",
                                                durationMillis = 4000,
                                            )
                                            return@launch
                                        }
                                        val result = SyncManager.unsyncPerson(context, person.id)
                                        syncOffInProgress = false
                                        showSyncOffConfirm = false
                                        if (result.status == SyncStatus.SYNCED || result.status == SyncStatus.NOT_SIGNED_IN) {
                                            val saved = storedPerson.copy(syncEnabled = false, frozen = true)
                                            PersonStore.save(context, PersonStore.load(context).map { if (it.id == saved.id) saved else it })
                                            onPersonUpdated(saved)
                                            shareToast.show(
                                                title = "${person.name} - Sync off",
                                                icon = { tint ->
                                                    Image(
                                                        imageVector = syncOffIcon,
                                                        contentDescription = null,
                                                        colorFilter = ColorFilter.tint(tint),
                                                        modifier = Modifier.size(24.dp),
                                                    )
                                                },
                                                durationMillis = 3500,
                                            )
                                            onCloseSheet()
                                        } else {
                                            shareToast.show(title = "Couldn't turn off sync - try again", durationMillis = 4000)
                                        }
                                    }
                                },
                            ),
                        ),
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
