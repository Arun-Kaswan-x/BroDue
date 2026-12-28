// Copyright 2026, mochi-compose contributors
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.pages

import android.graphics.RenderEffect as AndroidEffect
import android.graphics.RuntimeShader
import android.graphics.Shader
import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.annotation.RequiresApi
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlurEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.RenderEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.akk.brodue.auth.GoogleSignInButton
import com.akk.brodue.auth.rememberAccount
import com.akk.brodue.common.BetaDialog
import com.akk.brodue.theme.ThemeSetting
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.sin
import kotlinx.collections.immutable.persistentListOf
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import ui.feice.mochi.basic.LocalMochiFontCrossfade
import ui.feice.mochi.basic.MochiAlign
import ui.feice.mochi.basic.MochiButton
import ui.feice.mochi.basic.MochiButtonDefaults
import ui.feice.mochi.basic.MochiDropdown
import ui.feice.mochi.basic.MochiDropdownDefaults
import ui.feice.mochi.basic.MochiItem
import ui.feice.mochi.basic.MochiOpenMode
import ui.feice.mochi.basic.MochiPageControl
import ui.feice.mochi.basic.MochiSelectFrame
import ui.feice.mochi.basic.MochiSelectionCheck
import ui.feice.mochi.basic.MochiSwitch
import ui.feice.mochi.basic.MochiTrigger
import ui.feice.mochi.basic.Text
import ui.feice.mochi.effect.content.MochiBlurText
import ui.feice.mochi.effect.content.mochiBlur
import ui.feice.mochi.effect.content.mochiBlurAlpha
import ui.feice.mochi.effect.content.mochiBlurReveal
import ui.feice.mochi.effect.mask.mochiScrollFadeMask
import ui.feice.mochi.effect.overscroll.MochiScrollDefaults
import ui.feice.mochi.effect.overscroll.ProvideMochiOverscroll
import ui.feice.mochi.icons.MochiIonicon
import ui.feice.mochi.list.MochiListDefaults
import ui.feice.mochi.list.MochiListRow
import ui.feice.mochi.list.MochiListSection
import ui.feice.mochi.navigation.MochiBackButton
import ui.feice.mochi.navigation.MochiTitleBarDefaults
import ui.feice.mochi.shape.MochiCapsule
import ui.feice.mochi.shape.MochiRoundedRectangle
import ui.feice.mochi.theme.LocalMochiContentMaxWidth
import ui.feice.mochi.theme.MochiDefaults
import ui.feice.mochi.theme.MochiGraphics
import ui.feice.mochi.theme.MochiTheme
import ui.feice.mochi.theme.MochiTopBarStyle
import ui.feice.mochi.theme.emphasized
import ui.feice.mochi.utils.rememberMochiHaptics

/**
 * First-run onboarding layer (copied from the mochi demo app's onboarding,
 * iOS-setup-assistant style): covers the app until completed. It cannot be
 * skipped. Pages: welcome, appearance (theme + materials), ready.
 * Texts/logo are BroDue's; controls write the real app settings.
 */
@Composable
fun OnboardingLayer(
    visible: Boolean,
    themeSetting: ThemeSetting,
    onThemeSettingChange: (ThemeSetting) -> Unit,
    liquidGlass: Boolean,
    onLiquidGlassChange: (Boolean) -> Unit,
    topBarStyle: MochiTopBarStyle,
    onTopBarStyleChange: (MochiTopBarStyle) -> Unit,
    currencyIndex: Int,
    onCurrencyChange: (Int) -> Unit,
    onThemeShadeReveal: (fromDark: Boolean, toDark: Boolean, change: () -> Unit) -> Unit,
    onFinish: () -> Unit,
) {
    val open = remember { Animatable(0f) }
    var present by remember { mutableStateOf(visible) }
    LaunchedEffect(visible) {
        if (visible) {
            present = true
            open.animateTo(1f, spring(dampingRatio = 0.68f, stiffness = 230f))
        } else if (present) {
            open.animateTo(0f, spring(dampingRatio = 1f, stiffness = 240f))
            present = false
        }
    }
    if (!present) return
    Box(
        Modifier
            .fillMaxSize()
            .graphicsLayer {
                val p = open.value
                val s = 0.92f + 0.08f * p
                scaleX = s
                scaleY = s
                mochiBlurAlpha(p.coerceIn(0f, 1f), 24.dp * (1f - p), continuous = true)
            }
            .mochiBlur(continuous = true) { 24.dp * (1f - open.value) }
            .graphicsLayer {
                val p = open.value
                val moving = p < 0.999f
                clip = moving
                if (moving) shape = MochiRoundedRectangle(((1f - p).coerceIn(0f, 1f) * 44f).dp)
            }
            // Block touches to the app underneath.
            .pointerInput(Unit) { awaitPointerEventScope { while (true) awaitPointerEvent() } },
    ) {
        // Onboarding sits outside the app's overscroll scope; wrap its own.
        // Font changes crossfade in place instead of a full-screen transition.
        CompositionLocalProvider(LocalMochiFontCrossfade provides true) {
            ProvideMochiOverscroll {
                BroDueOnboarding(
                    themeSetting = themeSetting,
                    onThemeSettingChange = onThemeSettingChange,
                    liquidGlass = liquidGlass,
                    onLiquidGlassChange = onLiquidGlassChange,
                    topBarStyle = topBarStyle,
                    onTopBarStyleChange = onTopBarStyleChange,
                    currencyIndex = currencyIndex,
                    onCurrencyChange = onCurrencyChange,
                    onThemeShadeReveal = onThemeShadeReveal,
                    onFinish = onFinish,
                )
            }
        }
    }
}

/** Hand-drawn blur radius follows the active graphics tier. */
internal fun inkBlur(radius: Float): BlurEffect? {
    val r = radius * MochiGraphics.blurScale
    return if (r > 0.5f && MochiGraphics.blur) BlurEffect(r, r, TileMode.Decal) else null
}

private const val PageCount = 3
private val PageCorner = 32.dp
private const val StaggerMillis = 1300f
private const val WelcomeLeadMillis = 700L

@Composable
private fun BroDueOnboarding(
    themeSetting: ThemeSetting,
    onThemeSettingChange: (ThemeSetting) -> Unit,
    liquidGlass: Boolean,
    onLiquidGlassChange: (Boolean) -> Unit,
    topBarStyle: MochiTopBarStyle,
    onTopBarStyleChange: (MochiTopBarStyle) -> Unit,
    currencyIndex: Int,
    onCurrencyChange: (Int) -> Unit,
    onThemeShadeReveal: (fromDark: Boolean, toDark: Boolean, change: () -> Unit) -> Unit,
    onFinish: () -> Unit,
) {
    var step by rememberSaveable { mutableIntStateOf(0) }
    val pager = remember { Animatable(step.toFloat()) }
    val staggers = remember { List(PageCount) { Animatable(0f) } }
    LaunchedEffect(step) { pager.animateTo(step.toFloat(), spring(dampingRatio = 0.92f, stiffness = 210f)) }
    // Wait for the layer to settle and the first layout pass before the welcome entrance.
    var firstWelcome by rememberSaveable { mutableStateOf(true) }
    LaunchedEffect(step) {
        staggers[step].snapTo(0f)
        if (step == 0 && firstWelcome) delay(WelcomeLeadMillis)
        if (step > 0) firstWelcome = false
        staggers[step].animateTo(1f, tween(StaggerMillis.toInt(), easing = LinearEasing))
    }
    BackHandler(enabled = step > 0) { step-- }
    val finish = onFinish
    Column(
        Modifier
            .fillMaxSize()
            .background(MochiDefaults.groupedBackground())
            .systemBarsPadding()
            .brodueReadableWidth(),
    ) {
        // Same size as MochiTitleBar so buttons align with other pages' top bars.
        Row(
            Modifier
                .fillMaxWidth()
                .height(MochiTitleBarDefaults.Height)
                .padding(horizontal = MochiButtonDefaults.BarHorizontalPadding),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(Modifier.weight(1f)) {
                // No close/skip button: onboarding is mandatory to complete.
                TopIcon(visible = step > 0) { MochiBackButton(onClick = { if (step > 0) step-- }) }
            }
        }
        BoxWithConstraints(Modifier.weight(1f).fillMaxWidth().clipToBounds()) {
            val width = constraints.maxWidth.toFloat()
            for (i in 0 until PageCount) {
                key(i) {
                    // Pre-compose the neighbouring pages so paging never starts cold.
                    val present by remember { derivedStateOf { abs(i - pager.value) < 0.999f || abs(i - step) == 1 } }
                    if (present) {
                        Box(
                            Modifier
                                .fillMaxSize()
                                .graphicsLayer {
                                    val d = i - pager.value
                                    if (d >= 0f) {
                                        translationX = d * width
                                    } else {
                                        translationX = d * width * 0.28f
                                        val s = 1f + d * 0.06f
                                        scaleX = s
                                        scaleY = s
                                        mochiBlurAlpha((1f + d).coerceIn(0f, 1f), 10.dp * -d, continuous = true)
                                    }
                                }
                                .mochiBlur(continuous = true) {
                                    val d = i - pager.value
                                    if (d >= 0f) 12.dp * d else 10.dp * -d
                                }
                                .graphicsLayer {
                                    val d = i - pager.value
                                    val moving = abs(d) > 0.001f
                                    clip = moving
                                    if (moving) shape = MochiRoundedRectangle(PageCorner * (abs(d) * 6f).coerceAtMost(1f))
                                },
                        ) {
                            val t = { staggers[i].value }
                            when (i) {
                                0 -> WelcomePage(t, lead = if (firstWelcome) WelcomeLeadMillis else 0L)
                                1 -> AppearancePage(
                                    themeSetting = themeSetting,
                                    onThemeSettingChange = onThemeSettingChange,
                                    onThemeShadeReveal = onThemeShadeReveal,
                                    liquidGlass = liquidGlass,
                                    onLiquidGlassChange = onLiquidGlassChange,
                                    topBarStyle = topBarStyle,
                                    onTopBarStyleChange = onTopBarStyleChange,
                                    currencyIndex = currencyIndex,
                                    onCurrencyChange = onCurrencyChange,
                                    t = t,
                                )

                                else -> DonePage(themeSetting, liquidGlass, topBarStyle, t, active = step == i)
                            }
                        }
                    }
                }
            }
        }
        Box(Modifier.align(Alignment.CenterHorizontally)) {
            MochiPageControl(
                pageCount = PageCount,
                position = { pager.value },
                onPageSelect = { step = it },
                modifier = Modifier.mochiBlurReveal({ pager.value.coerceIn(0f, 1f) }, blur = 6.dp),
            )
            if (step == 0) {
                // The indicator is hidden on the welcome page; cover it to catch taps.
                Box(Modifier.matchParentSize().pointerInput(Unit) { awaitPointerEventScope { while (true) awaitPointerEvent() } })
            }
        }
        Spacer(Modifier.height(12.dp))
        MochiButton(
            onClick = { if (step < PageCount - 1) step++ else finish() },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
            minHeight = 54.dp,
        ) {
            MochiBlurText(if (step < PageCount - 1) "Continue" else "Get started", style = MochiTheme.textStyles.bodyLarge.emphasized())
        }
        Spacer(Modifier.height(16.dp))
    }
}

/** Top bar width matches body width on large screens. */
@Composable
private fun Modifier.brodueReadableWidth(): Modifier = windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal))
    .wrapContentWidth()
    .widthIn(max = LocalMochiContentMaxWidth.current)

@Composable
private fun TopIcon(visible: Boolean, content: @Composable () -> Unit) {
    val a by animateFloatAsState(if (visible) 1f else 0f, spring(dampingRatio = 0.8f, stiffness = 500f), label = "top")
    Box(
        Modifier
            .graphicsLayer {
                val s = 0.8f + 0.2f * a
                scaleX = s
                scaleY = s
            }
            .mochiBlurReveal({ a }, blur = 6.dp),
    ) {
        content()
        if (!visible) Box(Modifier.matchParentSize().pointerInput(Unit) { awaitPointerEventScope { while (true) awaitPointerEvent() } })
    }
}

/** Card-like elements pop in sequence: the [rise] entrance plus a springy scale. */
private fun Modifier.pop(t: () -> Float, i: Int): Modifier = graphicsLayer {
    val ms = t() * StaggerMillis - i * 70f
    val k = if (ms <= 0f) 0f else 1f - exp(-ms / 120f) * cos(ms / 75f)
    val sc = 0.82f + 0.18f * k
    scaleX = sc
    scaleY = sc
}.mochiBlurReveal({
    val v = ((t() * StaggerMillis - i * 70f) / 360f).coerceIn(0f, 1f)
    1f - (1f - v) * (1f - v) * (1f - v)
}, blur = 10.dp, rise = 18.dp)

/** Page elements rise in sequence: element [i] starts 70ms after the previous one. */
private fun Modifier.rise(t: () -> Float, i: Int): Modifier = mochiBlurReveal({
    val v = ((t() * StaggerMillis - i * 70f) / 480f).coerceIn(0f, 1f)
    1f - (1f - v) * (1f - v) * (1f - v)
}, blur = 10.dp, rise = 22.dp)

@Composable
private fun PageColumn(content: @Composable ColumnScope.() -> Unit) {
    val scroll = rememberScrollState()
    Column(
        Modifier
            .fillMaxSize()
            .mochiScrollFadeMask(scroll)
            .verticalScroll(scroll, flingBehavior = MochiScrollDefaults.flingBehavior())
            .padding(horizontal = 24.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        content = content,
    )
}

/** Centered page (welcome, done): short content can still be dragged out and bounce back. */
@Composable
private fun CenteredPage(content: @Composable ColumnScope.() -> Unit) {
    val scroll = rememberScrollState()
    BoxWithConstraints(Modifier.fillMaxSize()) {
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(scroll, flingBehavior = MochiScrollDefaults.flingBehavior())
                .heightIn(min = maxHeight)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            content = content,
        )
    }
}

@Composable
private fun PageHeading(title: String, subtitle: String, t: () -> Float) {
    val ts = MochiTheme.textStyles
    Column(Modifier.fillMaxWidth().padding(bottom = 28.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, style = ts.largeTitle.copy(textAlign = TextAlign.Center), modifier = Modifier.rise(t, 0))
        Spacer(Modifier.height(8.dp))
        MochiBlurText(
            subtitle,
            style = ts.bodyLarge.copy(textAlign = TextAlign.Center),
            color = MochiTheme.colorScheme.onSurfaceVariant,
            contentAlignment = Alignment.Center,
            modifier = Modifier.rise(t, 1),
        )
    }
}

// ---------- Page 1: Welcome ----------

@Composable
private fun WelcomePage(t: () -> Float, lead: Long) {
    val ts = MochiTheme.textStyles
    // Snapshot the lead-in delay once: later changes must not restart the animation.
    val startDelay = remember { lead }
    CenteredPage {
        GlassBroDueMark(Modifier.size(168.dp), startDelay)
        Spacer(Modifier.height(20.dp))
        HandwrittenHello(
            MochiTheme.colorScheme.primary,
            Modifier.fillMaxWidth().height(96.dp),
            startDelay = startDelay,
        )
        Spacer(Modifier.height(18.dp))
        Text("Welcome to BroDue", style = ts.titleLarge.emphasized(), modifier = Modifier.rise(t, 2))
        Spacer(Modifier.height(8.dp))
        Text(
            "Track who owes whom.\nFirst, pick a theme.",
            style = ts.bodyLarge.copy(textAlign = TextAlign.Center),
            color = MochiTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.rise(t, 3),
        )
    }
}

/** Welcome logo mark: pops in as glass, then settles solid; tap toggles. Draw-phase only. */
@Composable
private fun GlassBroDueMark(modifier: Modifier = Modifier, startDelay: Long = 0L) {
    val haptics = rememberMochiHaptics()
    val scope = rememberCoroutineScope()
    val density = LocalDensity.current
    val appear = remember { Animatable(0f) }
    val glass = remember { Animatable(1f) }
    val poke = remember { Animatable(0f) }
    var glassy by rememberSaveable { mutableStateOf(true) }
    var touched by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        delay(220 + startDelay)
        launch { appear.animateTo(1f, spring(dampingRatio = 0.55f, stiffness = 170f)) }
        delay(2700)
        if (!touched) glassy = false
    }
    LaunchedEffect(glassy) {
        glass.animateTo(if (glassy) 1f else 0f, tween(if (glassy) 700 else 1000, easing = FastOutSlowInEasing))
    }
    val blurPx = with(density) { 14.dp.toPx() }
    Box(
        modifier
            .graphicsLayer {
                val a = appear.value
                val s = 0.7f + 0.3f * a
                scaleX = s
                scaleY = s
                alpha = (a * 2.2f).coerceIn(0f, 1f)
            }
            .glassInk(
                glass = { glass.value },
                glint = { size -> -10f * (size.width + size.height) },
                bevel = 3.5.dp,
                blur = { (1f - appear.value).coerceIn(0f, 1f) * blurPx },
            )
            .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null) {
                touched = true
                glassy = !glassy
                haptics.tick()
                scope.launch {
                    poke.animateTo(1f, spring(dampingRatio = 1f, stiffness = 1600f))
                    poke.animateTo(0f, spring(dampingRatio = 0.32f, stiffness = 420f))
                }
            },
    ) {
        BroDueMark(Modifier.fillMaxSize(), poke = { poke.value })
    }
}

// ---------- Page 2: Appearance (theme shades) ----------

/** The three theme thumbs, like the mochi demo's shade picker. Auto (first) follows the system. */
internal enum class Shade(val label: String) {
    Auto("Auto"),
    Light("Light"),
    Dark("Dark"),
    ;

    fun themeSetting(): ThemeSetting = when (this) {
        Light -> ThemeSetting.Light
        Dark -> ThemeSetting.Dark
        Auto -> ThemeSetting.FollowSystem
    }

    fun isDark(systemDark: Boolean): Boolean = when (this) {
        Light -> false
        Dark -> true
        Auto -> systemDark
    }
}

internal fun ThemeSetting.shade(): Shade = when (this) {
    ThemeSetting.Light -> Shade.Light
    ThemeSetting.Dark -> Shade.Dark
    ThemeSetting.FollowSystem -> Shade.Auto
}

internal fun ThemeSetting.isDark(systemDark: Boolean): Boolean = when (this) {
    ThemeSetting.Light -> false
    ThemeSetting.Dark -> true
    ThemeSetting.FollowSystem -> systemDark
}

/** Shade thumbnail (continuous-corner shapes cached); Auto is split light/dark diagonally. */
@Composable
internal fun ShadeThumb(shade: Shade, accent: Color) {
    Spacer(
        Modifier
            .fillMaxSize()
            .drawWithCache {
                val pad = size.width * 0.12f
                val w = (size.width - pad * 2f).coerceAtLeast(0f)
                val r = (size.width * 0.08f).toDp()
                val rectShape = MochiRoundedRectangle(r)
                val topBarOutline = rectShape.createOutline(Size(w * 0.55f, size.height * 0.035f), layoutDirection, this)
                val card1Outline = rectShape.createOutline(Size(w, size.height * 0.28f), layoutDirection, this)
                val rowLineOutline = rectShape.createOutline(Size(w * 0.5f, size.height * 0.03f), layoutDirection, this)
                val card2Outline = rectShape.createOutline(Size(w, size.height * 0.16f), layoutDirection, this)
                val buttonOutline = MochiCapsule.createOutline(Size(w, size.height * 0.08f), layoutDirection, this)
                val cut = Path().apply {
                    moveTo(size.width, 0f)
                    lineTo(size.width, size.height)
                    lineTo(0f, size.height)
                    close()
                }
                onDrawBehind {
                    fun screen(dark: Boolean) {
                        val bg = if (dark) Color(0xFF111111) else Color(0xFFF2F2F7)
                        val card = if (dark) Color(0xFF2A2A2C) else Color.White
                        val bar = if (dark) Color.White.copy(alpha = 0.22f) else Color.Black.copy(alpha = 0.12f)
                        drawRect(bg)
                        translate(pad, size.height * 0.1f) { drawOutline(topBarOutline, bar) }
                        translate(pad, size.height * 0.2f) { drawOutline(card1Outline, card) }
                        for (k2 in 0 until 3) {
                            val y = size.height * (0.24f + k2 * 0.08f)
                            drawCircle(
                                if (k2 == 0) accent else bar,
                                size.width * 0.045f,
                                Offset(pad + w * 0.14f, y + size.height * 0.015f),
                            )
                            translate(pad + w * 0.28f, y) { drawOutline(rowLineOutline, bar) }
                        }
                        translate(pad, size.height * 0.53f) { drawOutline(card2Outline, card) }
                        translate(pad, size.height * 0.82f) { drawOutline(buttonOutline, accent) }
                    }
                    when (shade) {
                        Shade.Light -> screen(false)

                        Shade.Dark -> screen(true)

                        Shade.Auto -> {
                            screen(false)
                            clipPath(cut) { screen(true) }
                        }
                    }
                }
            },
    )
}

// ---------- Appearance: materials ----------

@Composable
private fun AppearancePage(
    themeSetting: ThemeSetting,
    onThemeSettingChange: (ThemeSetting) -> Unit,
    onThemeShadeReveal: (fromDark: Boolean, toDark: Boolean, change: () -> Unit) -> Unit,
    liquidGlass: Boolean,
    onLiquidGlassChange: (Boolean) -> Unit,
    topBarStyle: MochiTopBarStyle,
    onTopBarStyleChange: (MochiTopBarStyle) -> Unit,
    currencyIndex: Int,
    onCurrencyChange: (Int) -> Unit,
    t: () -> Float,
) {
    var topBarExpanded by remember { mutableStateOf(false) }
    var currencyExpanded by remember { mutableStateOf(false) }
    var showProgressiveBlurBeta by remember { mutableStateOf(false) }
    var topBarBeforeBeta by remember { mutableStateOf<MochiTopBarStyle?>(null) }
    val topBarItems = remember {
        persistentListOf(
            MochiItem(label = "Translucent Fade"),
            MochiItem(label = "Frosted Blur"),
            MochiItem(label = "Progressive Blur (Beta)"),
        )
    }
    val currencyItems = remember {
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
    val currencySymbols = remember { listOf("₹", "$", "€", "£", "¥", "₽", "₩", "₺", "₱", "₫") }
    val topBarOptions = listOf("Translucent Fade", "Frosted Blur", "Progressive Blur")
    val topBarSelectedIndex = when (topBarStyle) {
        MochiTopBarStyle.TranslucentFade -> 0
        MochiTopBarStyle.Frosted -> 1
        MochiTopBarStyle.GradientBlur -> 2
        else -> 0
    }

    // Beta warning for Progressive Blur: OK applies it, Revert restores the previous style.
    BetaDialog(
        visible = showProgressiveBlurBeta,
        heading = "Progressive Blur",
        description = "This is an experimental option. It may cause performance issues, higher battery use, and visual glitches.",
        onDismiss = { showProgressiveBlurBeta = false },
        onOk = {
            showProgressiveBlurBeta = false
            onTopBarStyleChange(MochiTopBarStyle.GradientBlur)
        },
        onRevert = {
            showProgressiveBlurBeta = false
            topBarBeforeBeta?.let { onTopBarStyleChange(it) }
        },
    )

    PageColumn {
        PageHeading("Appearance", "Choose a theme, glass, top bar style and currency.", t)
        val shade = themeSetting.shade()
        val systemDark = isSystemInDarkTheme()
        val nowDark = themeSetting.isDark(systemDark)
        Row(Modifier.fillMaxWidth().pop(t, 2), horizontalArrangement = Arrangement.SpaceEvenly) {
            Shade.entries.forEach { s ->
                val selectShade = {
                    if (s != shade) {
                        // Shade flips use the circular reveal, like the mochi demo.
                        onThemeShadeReveal(nowDark, s.isDark(systemDark)) {
                            onThemeSettingChange(s.themeSetting())
                        }
                    }
                }
                Column(
                    Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                    ) { selectShade() },
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    MochiSelectFrame(s == shade, cornerRadius = 20.dp, modifier = Modifier.width(84.dp).aspectRatio(0.56f), onClick = selectShade) {
                        ShadeThumb(s, MochiTheme.colorScheme.primary)
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(s.label, style = MochiTheme.textStyles.bodyMedium)
                    Spacer(Modifier.height(6.dp))
                    MochiSelectionCheck(s == shade)
                }
            }
        }
        Spacer(Modifier.height(28.dp))
        Column(Modifier.fillMaxWidth().pop(t, 3), verticalArrangement = Arrangement.spacedBy(MochiListDefaults.SectionSpacing)) {
            MochiListSection {
                MochiListRow(
                    "Liquid Glass",
                    trailing = { MochiSwitch(liquidGlass, onLiquidGlassChange) },
                )
                if (liquidGlass) {
                    MochiListRow(
                        "Top bar style",
                        trailing = {
                            MochiDropdown(
                                expanded = topBarExpanded,
                                onExpandedChange = { topBarExpanded = it },
                                items = topBarItems,
                                onItemClick = { index ->
                                    // Progressive Blur is beta: warn first, apply only on OK.
                                    if (index == 2) {
                                        topBarBeforeBeta = topBarStyle
                                        showProgressiveBlurBeta = true
                                    } else {
                                        onTopBarStyleChange(
                                            when (index) {
                                                1 -> MochiTopBarStyle.Frosted
                                                else -> MochiTopBarStyle.TranslucentFade
                                            },
                                        )
                                    }
                                },
                                selectedIndex = topBarSelectedIndex,
                                colors = MochiDropdownDefaults.dropdownColors(
                                    buttonColor = MochiDefaults.fill(),
                                    buttonContentColor = MochiTheme.colorScheme.onSurface,
                                ),
                                behavior = MochiDropdownDefaults.behavior(
                                    openMode = MochiOpenMode.Cover,
                                    align = MochiAlign.End,
                                    liquidCover = true,
                                    trigger = MochiTrigger.LongPress,
                                ),
                                buttonMinHeight = 34.dp,
                                buttonPadding = PaddingValues(start = 12.dp, end = 10.dp),
                            ) {
                                MochiBlurText(
                                    topBarOptions[topBarSelectedIndex],
                                    style = MochiTheme.textStyles.body,
                                    maxLines = 1,
                                    minFontScale = 0.99f,
                                )
                                Spacer(Modifier.width(6.dp))
                                MochiIonicon("chevron-expand", size = 13.dp)
                            }
                        },
                    )
                }
            }
            // Currency picker at the bottom, same dropdown as Settings.
            MochiListSection {
                MochiListRow(
                    "Currency",
                    trailing = {
                        MochiDropdown(
                            expanded = currencyExpanded,
                            onExpandedChange = { currencyExpanded = it },
                            items = currencyItems,
                            onItemClick = { index -> onCurrencyChange(index) },
                            selectedIndex = currencyIndex.coerceIn(0, 9),
                            colors = MochiDropdownDefaults.dropdownColors(
                                buttonColor = MochiDefaults.fill(),
                                buttonContentColor = MochiTheme.colorScheme.onSurface,
                            ),
                            behavior = MochiDropdownDefaults.behavior(
                                openMode = MochiOpenMode.Cover,
                                align = MochiAlign.End,
                                liquidCover = true,
                                trigger = MochiTrigger.LongPress,
                            ),
                            buttonMinHeight = 34.dp,
                            buttonPadding = PaddingValues(start = 12.dp, end = 10.dp),
                        ) {
                            MochiBlurText(
                                currencySymbols[currencyIndex.coerceIn(0, 9)],
                                color = MochiTheme.colorScheme.onSurface,
                                style = MochiTheme.textStyles.body.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold),
                                minFontScale = 0.99f,
                            )
                            Spacer(Modifier.width(8.dp))
                            MochiBlurText(
                                currencyItems[currencyIndex.coerceIn(0, 9)].label,
                                style = MochiTheme.textStyles.body,
                                maxLines = 1,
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

// ---------- Page 3: Ready ----------

@Composable
private fun DonePage(
    themeSetting: ThemeSetting,
    liquidGlass: Boolean,
    topBarStyle: MochiTopBarStyle,
    t: () -> Float,
    active: Boolean,
) {
    val haptics = rememberMochiHaptics()
    val ring = remember { Animatable(0f) }
    val tick = remember { Animatable(0f) }
    val pop = remember { Animatable(0.7f) }
    LaunchedEffect(active) {
        if (!active) return@LaunchedEffect
        ring.snapTo(0f)
        tick.snapTo(0f)
        pop.snapTo(0.7f)
        delay(260)
        launch { pop.animateTo(1f, spring(dampingRatio = 0.42f, stiffness = 260f)) }
        ring.animateTo(1f, tween(520, easing = FastOutSlowInEasing))
        haptics.confirm()
        tick.animateTo(1f, tween(300, easing = FastOutSlowInEasing))
    }
    val cs = MochiTheme.colorScheme
    val ts = MochiTheme.textStyles
    val account = rememberAccount()
    CenteredPage {
        val path = remember { Path() }
        val part = remember { Path() }
        val measure = remember { PathMeasure() }
        Canvas(
            Modifier.size(112.dp).graphicsLayer {
                scaleX = pop.value
                scaleY = pop.value
                alpha = (ring.value * 3f).coerceIn(0f, 1f)
            },
        ) {
            val stroke = 5.dp.toPx()
            val r = size.minDimension / 2f - stroke / 2f
            drawCircle(cs.primary.copy(alpha = tick.value), r)
            drawArc(
                cs.primary,
                -90f,
                360f * ring.value,
                false,
                Offset(stroke / 2f, stroke / 2f),
                Size(r * 2f, r * 2f),
                style = Stroke(stroke, cap = StrokeCap.Round),
            )
            if (tick.value > 0f) {
                path.reset()
                path.moveTo(size.width * 0.3f, size.height * 0.52f)
                path.lineTo(size.width * 0.44f, size.height * 0.66f)
                path.lineTo(size.width * 0.71f, size.height * 0.37f)
                measure.setPath(path, false)
                part.reset()
                measure.getSegment(0f, measure.length * tick.value, part, true)
                drawPath(part, cs.onPrimary, style = Stroke(stroke * 1.3f, cap = StrokeCap.Round, join = StrokeJoin.Round))
            }
        }
        Spacer(Modifier.height(28.dp))
        Text("Ready", style = ts.largeTitle, modifier = Modifier.rise(t, 1))
        Spacer(Modifier.height(8.dp))
        MochiBlurText(
            summary(themeSetting, liquidGlass, topBarStyle),
            style = ts.bodyLarge.emphasized().copy(textAlign = TextAlign.Center),
            color = cs.primary,
            contentAlignment = Alignment.Center,
            modifier = Modifier.rise(t, 2),
        )
        Spacer(Modifier.height(12.dp))
        Text(
            "You can change these in Settings.",
            style = ts.bodyMedium.copy(textAlign = TextAlign.Center),
            color = cs.onSurfaceVariant,
            modifier = Modifier.rise(t, 3),
        )
        Spacer(Modifier.height(20.dp))
        if (account == null) {
            // Sign-in stays optional here; Get started works either way.
            Column(
                Modifier.fillMaxWidth().rise(t, 4),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                GoogleSignInButton(Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                Text(
                    "Optional. You can sign in later in Settings.",
                    style = ts.footnote.copy(textAlign = TextAlign.Center),
                    color = cs.onSurfaceVariant,
                )
            }
        } else {
            Text(
                "Signed in as ${account.email ?: account.name ?: "Google account"}",
                style = ts.bodyMedium.emphasized().copy(textAlign = TextAlign.Center),
                color = cs.primary,
                modifier = Modifier.rise(t, 4),
            )
        }
    }
}

private fun summary(themeSetting: ThemeSetting, liquidGlass: Boolean, topBarStyle: MochiTopBarStyle): String {
    val themeLabel = when (themeSetting) {
        ThemeSetting.FollowSystem -> "Follow System"
        ThemeSetting.Light -> "Light"
        ThemeSetting.Dark -> "Dark"
    }
    val glassLabel = if (liquidGlass) "Liquid Glass" else "Glass off"
    val topBarLabel = when (topBarStyle) {
        MochiTopBarStyle.Frosted -> "Frosted Blur"
        MochiTopBarStyle.GradientBlur -> "Progressive Blur"
        else -> "Translucent Fade"
    }
    return if (liquidGlass) "$themeLabel, $glassLabel, $topBarLabel" else "$themeLabel, $glassLabel"
}

// ---------- Glass-ink shader (adapted from the mochi demo) ----------

private interface BroDueShader {
    fun setFloatUniform(name: String, vararg values: Float)
    fun effect(blur: Float = 0f): RenderEffect
}

private fun createBroDueShader(source: String): BroDueShader? {
    if (Build.VERSION.SDK_INT < 33) return null
    return runCatching { AndroidBroDueShader(RuntimeShader(source)) }.getOrNull()
}

@RequiresApi(33)
private class AndroidBroDueShader(private val shader: RuntimeShader) : BroDueShader {
    override fun setFloatUniform(name: String, vararg values: Float) {
        shader.setFloatUniform(name, values)
    }

    override fun effect(blur: Float): RenderEffect {
        val effect = AndroidEffect.createRuntimeShaderEffect(shader, "content")
        if (blur <= 0.5f) return effect.asComposeRenderEffect()
        val filter = AndroidEffect.createBlurEffect(blur, blur, Shader.TileMode.DECAL)
        return AndroidEffect.createChainEffect(filter, effect).asComposeRenderEffect()
    }
}

/**
 * Lights hand-drawn shapes like thick glass: alpha is height, gradient is the
 * surface normal. Android 13+ at high graphics tiers; otherwise blur only.
 *
 * @param glass 0 = as-is, 1 = fully glass
 * @param glint glint band center along (x + 0.55y) (px)
 * @param specular highlight strength (lower for thin strokes)
 * @param blur extra blur radius (px)
 */
@Composable
private fun Modifier.glassInk(
    glass: () -> Float,
    glint: (Size) -> Float,
    bevel: Dp,
    specular: Float = 1f,
    blur: () -> Float = { 0f },
): Modifier {
    val shader = remember { createBroDueShader(GLASS_AGSL) }
    return graphicsLayer {
        val b = blur()
        renderEffect = if (shader != null && MochiGraphics.shaders) {
            val r = if (MochiGraphics.blur) b * MochiGraphics.blurScale else 0f
            shader.setFloatUniform("uGlass", glass().coerceIn(0f, 1f))
            shader.setFloatUniform("uGlint", glint(size))
            shader.setFloatUniform("uR", bevel.toPx().coerceAtLeast(0.5f))
            shader.setFloatUniform("uSpec", specular)
            shader.effect(r)
        } else {
            inkBlur(b)
        }
    }
}

private const val GLASS_AGSL = """
uniform shader content;
uniform float uGlass;
uniform float uGlint;
uniform float uR;
uniform float uSpec;

float A(float2 p) { return content.eval(p).a; }
half4 main(float2 p) {
    half4 c = content.eval(p);
    if (c.a < 0.003) { return half4(0.0); }
    float r = uR;
    float r2 = uR * 2.2;
    float2 g = float2(A(p + float2(r, 0.0)) - A(p - float2(r, 0.0)), A(p + float2(0.0, r)) - A(p - float2(0.0, r)));
    g += 0.6 * float2(A(p + float2(r2, 0.0)) - A(p - float2(r2, 0.0)), A(p + float2(0.0, r2)) - A(p - float2(0.0, r2)));
    float3 n = normalize(float3(-g * 1.4, 1.0));
    float3 L = normalize(float3(-0.45, -0.75, 0.55));
    float3 H = normalize(L + float3(0.0, 0.0, 1.0));
    float diff = clamp(dot(n, L), 0.0, 1.0);
    float spec = pow(clamp(dot(n, H), 0.0, 1.0), 48.0) * uSpec;
    float fres = pow(1.0 - n.z, 1.6);
    float caus = pow(clamp(dot(n, normalize(float3(0.45, 0.75, 0.55))), 0.0, 1.0), 5.0);

    float3 base = float3(c.rgb) / max(float(c.a), 0.001);
    float d = (p.x + p.y * 0.55) - uGlint;
    float bw = uR * 6.0;
    float band = exp(-d * d / (2.0 * bw * bw));

    float3 body = mix(base, float3(1.0), 0.3 + 0.45 * fres) * (0.82 + 0.3 * diff) + base * caus * 0.55;
    float ga = 0.2 + 0.6 * fres + caus * 0.3 + band * 0.45 + spec * 0.8;
    float3 gcol = body + float3(band * 0.8 + spec * 1.1);
    ga = clamp(ga, 0.0, 1.0) * float(c.a);
    float3 glass = clamp(gcol, 0.0, 1.0) * ga;

    float gloss = (spec * 0.5 + band * 0.3) * float(c.a);
    float3 solid = clamp(float3(c.rgb) + float3(gloss), 0.0, float(c.a));

    float3 rgb = mix(solid, glass, uGlass);
    float a = mix(float(c.a), ga, uGlass);
    return half4(half3(rgb), half(a));
}
"""

// ---------- BroDue logo mark (launcher foreground paths, cropped to content) ----------

private val BroDueMarkPaths = listOf(
    // Up arrow head + shaft.
    "M44,34 L34,50 L54,50 Z",
    "M41,48 L47,48 L47,68 L41,68 Z",
    // Down arrow shaft + head.
    "M61,40 L67,40 L67,60 L61,60 Z",
    "M64,74 L54,58 L74,58 Z",
)

/** BroDue's two-arrow logo, drawn in the primary color. [poke] separates the arrows. */
@Composable
private fun BroDueMark(modifier: Modifier = Modifier, poke: () -> Float = { 0f }) {
    val color = MochiTheme.colorScheme.primary
    val paths = remember { BroDueMarkPaths.map { PathParser().parsePathString(it).toPath() } }
    Canvas(modifier) {
        val p = poke()
        // Content bounds in the 108-unit launcher canvas: x 34..74, y 34..74.
        val k = size.minDimension / 40f
        translate((size.width - 40f * k) / 2f - 34f * k, (size.height - 40f * k) / 2f - 34f * k) {
            scale(k, k, Offset.Zero) {
                scale(1f - 0.08f * p, 1f + 0.05f * p, Offset(54f, 54f)) {
                    paths.forEachIndexed { index, path ->
                        val shift = if (index < 2) -3f * p else 3f * p
                        translate(shift, 0f) { drawPath(path, color) }
                    }
                }
            }
        }
    }
}

// ---------- Handwritten greeting (adapted from the mochi demo) ----------

/**
 * A handwritten word: centerline strokes in writing order, [box] is the design space.
 * [lift] = pen lifts between strokes; false = connected (segmented per letter).
 */
private class InkWord(paths: List<String>, val box: Rect, val lift: Boolean) {
    val strokes: List<Path> = paths.map { PathParser().parsePathString(it).toPath() }
    val lengths: FloatArray = strokes.map { PathMeasure().apply { setPath(it, false) }.length }.toFloatArray()
    val durations: FloatArray = FloatArray(strokes.size) { i ->
        if (lift) 90f + lengths[i] * 1.35f else 120f + lengths[i] * 1.55f
    }
    val gap: Float = if (lift) 40f else 0f
    val starts: FloatArray = FloatArray(strokes.size).also { s ->
        var acc = 0f
        for (i in strokes.indices) {
            s[i] = acc
            acc += durations[i] + gap
        }
    }
    val end: Float = starts.last() + durations.last()
    val easing: Easing = if (lift) StrokeEasing else LetterEasing

    /** Length of stroke [i] written at [clock] (ms). */
    fun written(i: Int, clock: Float): Float {
        val t = ((clock - starts[i]) / durations[i]).coerceIn(0f, 1f)
        return lengths[i] * easing.transform(t)
    }
}

private val StrokeEasing = CubicBezierEasing(0.3f, 0.15f, 0.35f, 1f)

// Connected letters keep their speed through the joins.
private val LetterEasing = CubicBezierEasing(0.32f, 0.12f, 0.5f, 0.9f)

private const val InkWidth = 7f

private val Hello = InkWord(
    listOf(
        // h
        "M14,104 C34,92 56,62 58,38 C60,18 50,12 44,16 C36,22 34,60 33,104 C38,84 48,72 58,72 C68,72 70,82 70,92 C70,100 72,104 80,103",
        // e
        "M80,103 C92,101 106,92 108,82 C110,72 100,68 94,72 C86,78 86,98 100,103 C112,107 124,98 132,86",
        // l
        "M132,86 C142,70 152,48 152,32 C152,18 144,14 140,18 C134,26 132,64 134,90 C135,100 140,104 148,102",
        // l
        "M148,102 C160,98 170,72 174,50 C177,32 172,16 166,18 C160,22 158,62 160,88 C161,100 168,104 176,100",
        // o
        "M176,100 C184,96 186,84 196,76 C206,70 218,74 218,88 C218,100 206,106 198,102 C190,98 190,82 202,76 C212,72 222,76 232,70",
    ),
    Rect(6f, 6f, 240f, 112f),
    lift = false,
)

private val Words = listOf(Hello)

/** Width bounce after a stroke finishes (t: ms since). */
private fun strokeBounce(t: Float, amount: Float): Float = if (t < 0f) 0f else amount * exp(-t / 150f) * sin(t / 46f)

/** Scale bounce once the whole word is written. */
private fun wordBounce(t: Float): Float = if (t < 0f) 0f else 0.045f * exp(-t / 210f) * sin(t / 62f)

/** Writes the greeting by hand in a loop; progress is read in draw phase only. */
@Composable
private fun HandwrittenHello(color: Color, modifier: Modifier = Modifier, startDelay: Long = 0L) {
    val haptics = rememberMochiHaptics()
    var index by remember { mutableIntStateOf(0) }
    val clock = remember { Animatable(0f) }
    val fade = remember { Animatable(1f) }
    LaunchedEffect(Unit) {
        delay(650 + startDelay)
        while (true) {
            for (i in Words.indices) {
                val word = Words[i]
                index = i
                fade.snapTo(1f)
                clock.snapTo(0f)
                for (s in word.strokes.indices) {
                    val end = word.starts[s] + word.durations[s]
                    clock.animateTo(end, tween(word.durations[s].toInt(), easing = LinearEasing))
                    if (word.lift || s == word.strokes.lastIndex) haptics.tick()
                    if (word.lift && s < word.strokes.lastIndex) {
                        clock.animateTo(end + word.gap, tween(word.gap.toInt(), easing = LinearEasing))
                    }
                }
                clock.animateTo(word.end + 1500f, tween(1500, easing = LinearEasing))
                fade.animateTo(0f, tween(460, easing = FastOutSlowInEasing))
                delay(180)
            }
        }
    }
    val word = Words[index]
    val measure = remember { PathMeasure() }
    val part = remember { Path() }
    Canvas(
        modifier
            .graphicsLayer {
                mochiBlurAlpha(fade.value, 10.dp * (1f - fade.value), continuous = true)
                val b = 1f + wordBounce(clock.value - word.end)
                scaleX = b
                scaleY = b
            }
            // Changes every frame; blur cannot cache, downsampling keeps it cheap.
            .mochiBlur(continuous = true) { 10.dp * (1f - fade.value) },
    ) {
        val c = clock.value
        val k = minOf(size.width / word.box.width, size.height / word.box.height)
        val dx = (size.width - word.box.width * k) / 2f - word.box.left * k
        val dy = (size.height - word.box.height * k) / 2f - word.box.top * k
        translate(dx, dy) {
            withTransform({ scale(k, k, Offset.Zero) }) {
                for (i in word.strokes.indices) {
                    val len = word.written(i, c)
                    if (len <= 0f) break
                    measure.setPath(word.strokes[i], false)
                    part.reset()
                    measure.getSegment(0f, len, part, true)
                    val doneAt = word.starts[i] + word.durations[i]
                    val width = InkWidth * (1f + strokeBounce(c - doneAt, if (word.lift) 0.1f else 0.3f))
                    drawPath(part, color, style = Stroke(width, cap = StrokeCap.Round, join = StrokeJoin.Round))
                }
            }
        }
    }
}
