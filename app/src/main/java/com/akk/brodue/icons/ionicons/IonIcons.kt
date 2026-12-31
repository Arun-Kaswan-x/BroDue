// Ionicons icons converted to Compose ImageVectors from the upstream SVG
// sources (ionic-team/ionicons, tag v8.1.1). Ionicons is MIT licensed by
// Ionic; see IONICONS-LICENSE.txt next to this file. This folder is
// self-contained: deleting it removes the whole Ionicons addition, and
// nothing outside this folder references it. Regenerate with
// generate_ionicons.py in this folder.

package com.akk.brodue.icons.ionicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * Direct Ionicons [ImageVector]s, mirroring the upstream icon names
 * (filled by default, `*Outline` for the outline variants). Use with the
 * regular Compose `Icon`/`Image`, tinting and sizing as usual; these do
 * not participate in mochi's icon morph animations.
 */
object IonIcons {
    val Home: ImageVector by lazy {
        ImageVector.Builder(
            name = "Home",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(261.56f, 101.28f)
            arcTo(8.0f, 8.0f, 0.0f, false, false, 250.5f, 101.28f)
            lineTo(66.4f, 277.15f)
            arcTo(8.0f, 8.0f, 0.0f, false, false, 63.93f, 282.94f)
            lineTo(63.9f, 448.0f)
            arcTo(32.0f, 32.0f, 0.0f, false, false, 95.9f, 480.0f)
            horizontalLineTo(192.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 208.0f, 464.0f)
            verticalLineTo(328.0f)
            arcTo(8.0f, 8.0f, 0.0f, false, true, 216.0f, 320.0f)
            horizontalLineTo(296.0f)
            arcTo(8.0f, 8.0f, 0.0f, false, true, 304.0f, 328.0f)
            lineTo(304.0f, 464.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 320.0f, 480.0f)
            horizontalLineTo(416.06f)
            arcTo(32.0f, 32.0f, 0.0f, false, false, 448.06f, 448.0f)
            lineTo(448.06f, 282.94f)
            arcTo(8.0f, 8.0f, 0.0f, false, false, 445.59f, 277.15f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(490.91f, 244.15f)
            lineTo(416.11f, 172.59f)
            lineTo(416.11f, 64.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 400.11f, 48.0f)
            horizontalLineTo(352.11f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 336.11f, 64.0f)
            lineTo(336.11f, 96.0f)
            lineTo(278.19f, 40.62f)
            curveTo(272.77f, 35.14f, 264.71f, 32.0f, 256.0f, 32.0f)
            horizontalLineTo(256.0f)
            curveTo(247.32f, 32.0f, 239.28f, 35.14f, 233.86f, 40.63f)
            lineTo(21.16f, 244.13f)
            curveTo(14.94f, 250.13f, 14.16f, 260.0f, 19.82f, 266.5f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 43.0f, 267.56f)
            lineTo(250.5f, 69.28f)
            arcTo(8.0f, 8.0f, 0.0f, false, true, 261.56f, 69.28f)
            lineTo(469.08f, 267.56f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 491.67f, 267.12f)
            curveTo(497.81f, 260.76f, 497.3f, 250.26f, 490.91f, 244.15f)
            close()
          }
            }
            .build()
    }

    val HomeOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "HomeOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(80.0f, 212.0f)
            verticalLineTo(448.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 96.0f, 464.0f)
            horizontalLineTo(192.0f)
            verticalLineTo(328.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 216.0f, 304.0f)
            horizontalLineTo(296.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 320.0f, 328.0f)
            verticalLineTo(464.0f)
            horizontalLineTo(416.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 432.0f, 448.0f)
            verticalLineTo(212.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(480.0f, 256.0f)
            lineTo(266.89f, 52.0f)
            curveTo(261.89f, 46.72f, 250.2f, 46.66f, 245.11f, 52.0f)
            lineTo(32.0f, 256.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(400.0f, 179.0f)
            lineTo(400.0f, 64.0f)
            lineTo(352.0f, 64.0f)
            lineTo(352.0f, 133.0f)
          }
            }
            .build()
    }

    val FileTrayFull: ImageVector by lazy {
        ImageVector.Builder(
            name = "FileTrayFull",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(479.66f, 268.7f)
            lineTo(447.66f, 116.89f)
            curveTo(441.48f, 83.77f, 417.68f, 64.0f, 384.0f, 64.0f)
            horizontalLineTo(128.0f)
            curveTo(111.2f, 64.0f, 97.0f, 68.69f, 85.9f, 77.94f)
            reflectiveCurveTo(67.53f, 100.25f, 64.32f, 116.83f)
            lineTo(32.32f, 268.7f)
            arcTo(16.65f, 16.65f, 0.0f, false, false, 32.0f, 272.0f)
            verticalLineTo(384.0f)
            arcTo(64.0f, 64.0f, 0.0f, false, false, 96.0f, 448.0f)
            horizontalLineTo(416.0f)
            arcTo(64.0f, 64.0f, 0.0f, false, false, 480.0f, 384.0f)
            verticalLineTo(272.0f)
            arcTo(16.65f, 16.65f, 0.0f, false, false, 479.66f, 268.7f)
            close()
            moveTo(95.66f, 123.3f)
            curveTo(95.66f, 123.2f, 95.66f, 123.11f, 95.66f, 123.02f)
            curveTo(99.21f, 104.59f, 109.47f, 96.02f, 127.95f, 96.02f)
            horizontalLineTo(384.0f)
            curveTo(402.61f, 96.02f, 412.87f, 104.57f, 416.27f, 122.93f)
            curveTo(416.27f, 123.06f, 416.32f, 123.19f, 416.34f, 123.32f)
            lineTo(443.27f, 251.2f)
            arcTo(4.0f, 4.0f, 0.0f, false, true, 439.35f, 256.02f)
            horizontalLineTo(320.0f)
            arcTo(15.92f, 15.92f, 0.0f, false, false, 304.0f, 271.84f)
            arcTo(48.0f, 48.0f, 0.0f, true, true, 208.0f, 271.84f)
            arcTo(15.92f, 15.92f, 0.0f, false, false, 192.0f, 256.0f)
            horizontalLineTo(72.65f)
            arcTo(4.0f, 4.0f, 0.0f, false, true, 68.73f, 251.18f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(368.0f, 160.0f)
            horizontalLineTo(144.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 144.0f, 128.0f)
            horizontalLineTo(368.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 368.0f, 160.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(384.0f, 224.0f)
            horizontalLineTo(128.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 128.0f, 192.0f)
            horizontalLineTo(384.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 384.0f, 224.0f)
            close()
          }
            }
            .build()
    }

    val FileTrayFullOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "FileTrayFullOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(384.0f, 80.0f)
            horizontalLineTo(128.0f)
            curveTo(102.0f, 80.0f, 85.0f, 94.0f, 80.0f, 120.0f)
            lineTo(48.0f, 272.0f)
            verticalLineTo(384.0f)
            arcTo(48.14f, 48.14f, 0.0f, false, false, 96.0f, 432.0f)
            horizontalLineTo(416.0f)
            arcTo(48.14f, 48.14f, 0.0f, false, false, 464.0f, 384.0f)
            verticalLineTo(272.0f)
            lineTo(432.0f, 120.0f)
            curveTo(427.0f, 93.0f, 409.0f, 80.0f, 384.0f, 80.0f)
            close()
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(48.0f, 272.0f)
            lineTo(192.0f, 272.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(320.0f, 272.0f)
            lineTo(464.0f, 272.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(192.0f, 272.0f)
            arcTo(64.0f, 64.0f, 0.0f, false, false, 320.0f, 272.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(144.0f, 144.0f)
            lineTo(368.0f, 144.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(128.0f, 208.0f)
            lineTo(384.0f, 208.0f)
          }
            }
            .build()
    }

    val Close: ImageVector by lazy {
        ImageVector.Builder(
            name = "Close",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(289.94f, 256.0f)
            lineTo(384.94f, 161.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, false, 351.0f, 127.0f)
            lineTo(256.0f, 222.0f)
            lineTo(161.0f, 127.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, false, 127.0f, 161.0f)
            lineTo(222.0f, 256.0f)
            lineTo(127.0f, 351.0f)
            arcTo(24.0f, 24.0f, 0.0f, true, false, 161.0f, 385.0f)
            lineTo(256.0f, 290.0f)
            lineTo(351.0f, 385.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, false, 385.0f, 351.0f)
            close()
          }
            }
            .build()
    }

    val Person: ImageVector by lazy {
        ImageVector.Builder(
            name = "Person",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(332.64f, 64.58f)
            curveTo(313.18f, 43.57f, 286.0f, 32.0f, 256.0f, 32.0f)
            curveTo(225.84f, 32.0f, 198.57f, 43.5f, 179.2f, 64.38f)
            curveTo(159.62f, 85.49f, 150.08f, 114.18f, 152.32f, 145.16f)
            curveTo(156.76f, 206.28f, 203.27f, 256.0f, 256.0f, 256.0f)
            reflectiveCurveTo(355.16f, 206.29f, 359.67f, 145.18f)
            curveTo(361.94f, 114.48f, 352.34f, 85.85f, 332.64f, 64.58f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(432.0f, 480.0f)
            horizontalLineTo(80.0f)
            arcTo(31.0f, 31.0f, 0.0f, false, true, 55.8f, 468.87f)
            curveTo(49.3f, 461.1f, 46.68f, 450.49f, 48.62f, 439.76f)
            curveTo(57.06f, 392.94f, 83.4f, 353.61f, 124.8f, 326.0f)
            curveTo(161.58f, 301.49f, 208.17f, 288.0f, 256.0f, 288.0f)
            reflectiveCurveTo(350.42f, 301.5f, 387.2f, 326.0f)
            curveTo(428.6f, 353.6f, 454.94f, 392.93f, 463.38f, 439.75f)
            curveTo(465.32f, 450.48f, 462.7f, 461.09f, 456.2f, 468.86f)
            arcTo(31.0f, 31.0f, 0.0f, false, true, 432.0f, 480.0f)
            close()
          }
            }
            .build()
    }

    val ChevronExpand: ImageVector by lazy {
        ImageVector.Builder(
            name = "ChevronExpand",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 48.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(136.0f, 208.0f)
            lineTo(256.0f, 104.0f)
            lineTo(376.0f, 208.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 48.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(136.0f, 304.0f)
            lineTo(256.0f, 408.0f)
            lineTo(376.0f, 304.0f)
          }
            }
            .build()
    }

    val PersonAdd: ImageVector by lazy {
        ImageVector.Builder(
            name = "PersonAdd",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(288.0f, 256.0f)
            curveTo(340.79f, 256.0f, 387.43f, 206.29f, 392.0f, 145.18f)
            curveTo(394.27f, 114.48f, 384.64f, 85.85f, 364.88f, 64.58f)
            curveTo(345.33f, 43.57f, 318.0f, 32.0f, 288.0f, 32.0f)
            curveTo(257.76f, 32.0f, 230.41f, 43.5f, 211.0f, 64.38f)
            curveTo(191.37f, 85.49f, 181.8f, 114.18f, 184.0f, 145.16f)
            curveTo(188.49f, 206.28f, 235.12f, 256.0f, 288.0f, 256.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(495.38f, 439.76f)
            curveTo(486.94f, 392.94f, 460.59f, 353.61f, 419.19f, 326.01f)
            curveTo(382.42f, 301.5f, 335.83f, 288.0f, 288.0f, 288.0f)
            reflectiveCurveTo(193.58f, 301.5f, 156.81f, 326.0f)
            curveTo(115.41f, 353.6f, 89.06f, 392.93f, 80.62f, 439.75f)
            curveTo(78.69f, 450.48f, 81.31f, 461.09f, 87.81f, 468.86f)
            arcTo(30.94f, 30.94f, 0.0f, false, false, 112.0f, 480.0f)
            horizontalLineTo(464.0f)
            arcTo(30.94f, 30.94f, 0.0f, false, false, 488.21f, 468.87f)
            curveTo(494.69f, 461.1f, 497.31f, 450.49f, 495.38f, 439.76f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(104.0f, 288.0f)
            verticalLineTo(248.0f)
            horizontalLineTo(144.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 144.0f, 216.0f)
            horizontalLineTo(104.0f)
            verticalLineTo(176.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 72.0f, 176.0f)
            verticalLineTo(216.0f)
            horizontalLineTo(32.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 32.0f, 248.0f)
            horizontalLineTo(72.0f)
            verticalLineTo(288.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 104.0f, 288.0f)
            close()
          }
            }
            .build()
    }

    val Settings: ImageVector by lazy {
        ImageVector.Builder(
            name = "Settings",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(208.0f, 256.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 304.0f, 256.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 208.0f, 256.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(470.39f, 300.0f)
            lineTo(469.92f, 299.62f)
            lineTo(438.36f, 274.87f)
            arcTo(16.11f, 16.11f, 0.0f, false, true, 432.26f, 261.54f)
            lineTo(432.26f, 249.98f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 438.37f, 236.76f)
            lineTo(469.92f, 212.0f)
            lineTo(470.39f, 211.62f)
            arcTo(26.68f, 26.68f, 0.0f, false, false, 476.29f, 177.56f)
            lineTo(433.58f, 103.66f)
            arcTo(1.59f, 1.59f, 0.0f, false, true, 433.45f, 103.44f)
            arcTo(26.86f, 26.86f, 0.0f, false, false, 401.0f, 92.14f)
            lineTo(400.65f, 92.27f)
            lineTo(363.55f, 107.2f)
            arcTo(15.94f, 15.94f, 0.0f, false, true, 349.08f, 105.91f)
            quadTo(344.16f, 102.81f, 339.08f, 100.05f)
            arcTo(15.94f, 15.94f, 0.0f, false, true, 330.89f, 88.23f)
            lineTo(325.3f, 48.64f)
            lineTo(325.18f, 47.92f)
            arcTo(27.22f, 27.22f, 0.0f, false, false, 298.76f, 26.0f)
            horizontalLineTo(213.24f)
            arcTo(26.92f, 26.92f, 0.0f, false, false, 186.79f, 48.39f)
            lineTo(186.7f, 48.95f)
            lineTo(181.13f, 88.62f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 173.0f, 100.44f)
            curveTo(169.58f, 102.28f, 166.24f, 104.23f, 163.0f, 106.26f)
            arcTo(15.92f, 15.92f, 0.0f, false, true, 148.57f, 107.53f)
            lineTo(111.44f, 92.53f)
            lineTo(111.09f, 92.39f)
            arcTo(26.87f, 26.87f, 0.0f, false, false, 78.61f, 103.73f)
            lineTo(78.48f, 103.95f)
            lineTo(35.71f, 177.9f)
            arcTo(26.71f, 26.71f, 0.0f, false, false, 41.61f, 212.0f)
            lineTo(42.08f, 212.38f)
            lineTo(73.64f, 237.13f)
            arcTo(16.11f, 16.11f, 0.0f, false, true, 79.74f, 250.46f)
            lineTo(79.74f, 262.02f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 73.63f, 275.24f)
            lineTo(42.08f, 300.0f)
            lineTo(41.61f, 300.38f)
            arcTo(26.68f, 26.68f, 0.0f, false, false, 35.71f, 334.44f)
            lineTo(78.42f, 408.34f)
            arcTo(1.59f, 1.59f, 0.0f, false, true, 78.55f, 408.56f)
            arcTo(26.86f, 26.86f, 0.0f, false, false, 111.0f, 419.86f)
            lineTo(111.35f, 419.73f)
            lineTo(148.42f, 404.8f)
            arcTo(15.94f, 15.94f, 0.0f, false, true, 162.89f, 406.09f)
            quadTo(167.81f, 409.2f, 172.89f, 411.95f)
            arcTo(15.94f, 15.94f, 0.0f, false, true, 181.08f, 423.77f)
            lineTo(186.64f, 463.36f)
            lineTo(186.76f, 464.08f)
            arcTo(27.22f, 27.22f, 0.0f, false, false, 213.24f, 486.0f)
            horizontalLineTo(298.76f)
            arcTo(26.92f, 26.92f, 0.0f, false, false, 325.21f, 463.61f)
            lineTo(325.3f, 463.05f)
            lineTo(330.87f, 423.38f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 339.05f, 411.56f)
            curveTo(342.47f, 409.72f, 345.81f, 407.77f, 349.05f, 405.74f)
            arcTo(15.92f, 15.92f, 0.0f, false, true, 363.48f, 404.47f)
            lineTo(400.61f, 419.42f)
            lineTo(400.96f, 419.56f)
            arcTo(26.85f, 26.85f, 0.0f, false, false, 433.44f, 408.22f)
            arcTo(2.53f, 2.53f, 0.0f, false, true, 433.57f, 408.0f)
            lineTo(476.28f, 334.11f)
            arcTo(26.7f, 26.7f, 0.0f, false, false, 470.39f, 300.0f)
            close()
            moveTo(335.91f, 259.76f)
            arcTo(80.0f, 80.0f, 0.0f, true, true, 252.25f, 176.09f)
            arcTo(80.21f, 80.21f, 0.0f, false, true, 335.91f, 259.76f)
            close()
          }
            }
            .build()
    }

    val Add: ImageVector by lazy {
        ImageVector.Builder(
            name = "Add",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 112.0f)
            lineTo(256.0f, 400.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(400.0f, 256.0f)
            lineTo(112.0f, 256.0f)
          }
            }
            .build()
    }

    val EyeOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "EyeOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(255.66f, 112.0f)
            curveTo(177.72f, 112.0f, 97.77f, 157.11f, 34.83f, 247.33f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 34.56f, 265.1f)
            curveTo(82.92f, 340.8f, 161.8f, 400.0f, 255.66f, 400.0f)
            curveTo(348.5f, 400.0f, 429.0f, 340.62f, 477.45f, 264.75f)
            arcTo(16.14f, 16.14f, 0.0f, false, false, 477.45f, 247.28f)
            curveTo(428.89f, 172.28f, 347.8f, 112.0f, 255.66f, 112.0f)
            close()
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Miter,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(176.0f, 256.0f)
            arcTo(80.0f, 80.0f, 0.0f, false, true, 336.0f, 256.0f)
            arcTo(80.0f, 80.0f, 0.0f, false, true, 176.0f, 256.0f)
            close()
          }
            }
            .build()
    }

    val EyeOffOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "EyeOffOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(432.0f, 448.0f)
            arcTo(15.92f, 15.92f, 0.0f, false, true, 420.69f, 443.31f)
            lineTo(68.69f, 91.31f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 91.31f, 68.69f)
            lineTo(443.31f, 420.69f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 432.0f, 448.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(255.66f, 384.0f)
            curveTo(214.17f, 384.0f, 174.16f, 371.72f, 136.74f, 347.5f)
            curveTo(102.67f, 325.5f, 72.0f, 293.99f, 48.04f, 256.5f)
            lineTo(48.04f, 256.42f)
            curveTo(67.98f, 227.85f, 89.82f, 203.69f, 113.28f, 184.21f)
            arcTo(2.0f, 2.0f, 0.0f, false, false, 113.42f, 181.27f)
            lineTo(93.5f, 161.38f)
            arcTo(2.0f, 2.0f, 0.0f, false, false, 90.79f, 161.26f)
            curveTo(65.87f, 182.26f, 42.74f, 208.02f, 21.71f, 238.18f)
            arcTo(31.92f, 31.92f, 0.0f, false, false, 21.07f, 273.72f)
            curveTo(47.48f, 315.05f, 81.47f, 349.86f, 119.35f, 374.37f)
            curveTo(162.0f, 402.0f, 207.9f, 416.0f, 255.66f, 416.0f)
            arcTo(239.13f, 239.13f, 0.0f, false, false, 331.46f, 403.42f)
            arcTo(2.0f, 2.0f, 0.0f, false, false, 332.23f, 400.11f)
            lineTo(310.65f, 378.53f)
            arcTo(4.0f, 4.0f, 0.0f, false, false, 306.82f, 377.53f)
            arcTo(204.8f, 204.8f, 0.0f, false, true, 255.66f, 384.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(490.84f, 238.6f)
            curveTo(464.38f, 197.68f, 430.05f, 162.92f, 391.57f, 138.07f)
            curveTo(349.0f, 110.55f, 302.0f, 96.0f, 255.66f, 96.0f)
            arcTo(227.34f, 227.34f, 0.0f, false, false, 180.77f, 108.83f)
            arcTo(2.0f, 2.0f, 0.0f, false, false, 180.02f, 112.14f)
            lineTo(201.57f, 133.69f)
            arcTo(4.0f, 4.0f, 0.0f, false, false, 205.45f, 134.69f)
            arcTo(192.82f, 192.82f, 0.0f, false, true, 255.66f, 128.0f)
            curveTo(296.35f, 128.0f, 336.24f, 140.43f, 374.21f, 165.0f)
            curveTo(408.92f, 187.4f, 439.95f, 218.88f, 463.97f, 256.0f)
            arcTo(0.13f, 0.13f, 0.0f, false, true, 463.97f, 256.16f)
            arcTo(310.72f, 310.72f, 0.0f, false, true, 399.85f, 328.89f)
            arcTo(2.0f, 2.0f, 0.0f, false, false, 399.7f, 331.84f)
            lineTo(419.6f, 351.73f)
            arcTo(2.0f, 2.0f, 0.0f, false, false, 422.3f, 351.86f)
            arcTo(343.49f, 343.49f, 0.0f, false, false, 490.94f, 273.38f)
            arcTo(32.2f, 32.2f, 0.0f, false, false, 490.84f, 238.6f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 160.0f)
            arcTo(95.88f, 95.88f, 0.0f, false, false, 234.63f, 162.4f)
            arcTo(2.0f, 2.0f, 0.0f, false, false, 233.63f, 165.78f)
            lineTo(346.22f, 278.34f)
            arcTo(2.0f, 2.0f, 0.0f, false, false, 349.6f, 277.34f)
            arcTo(96.0f, 96.0f, 0.0f, false, false, 256.0f, 160.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(165.78f, 233.66f)
            arcTo(2.0f, 2.0f, 0.0f, false, false, 162.4f, 234.66f)
            arcTo(96.0f, 96.0f, 0.0f, false, false, 277.4f, 349.66f)
            arcTo(2.0f, 2.0f, 0.0f, false, false, 278.4f, 346.28f)
            close()
          }
            }
            .build()
    }

    val ReorderTwo: ImageVector by lazy {
        ImageVector.Builder(
            name = "ReorderTwo",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 44.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(118.0f, 304.0f)
            lineTo(394.0f, 304.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 44.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(118.0f, 208.0f)
            lineTo(394.0f, 208.0f)
          }
            }
            .build()
    }

    val Trash: ImageVector by lazy {
        ImageVector.Builder(
            name = "Trash",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(432.0f, 96.0f)
            horizontalLineTo(336.0f)
            verticalLineTo(72.0f)
            arcTo(40.0f, 40.0f, 0.0f, false, false, 296.0f, 32.0f)
            horizontalLineTo(216.0f)
            arcTo(40.0f, 40.0f, 0.0f, false, false, 176.0f, 72.0f)
            verticalLineTo(96.0f)
            horizontalLineTo(80.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 80.0f, 128.0f)
            horizontalLineTo(97.0f)
            lineTo(116.0f, 432.92f)
            curveTo(117.42f, 459.77f, 138.0f, 480.0f, 164.0f, 480.0f)
            horizontalLineTo(348.0f)
            curveTo(374.13f, 480.0f, 394.3f, 460.22f, 396.0f, 433.0f)
            lineTo(415.0f, 128.0f)
            horizontalLineTo(432.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 432.0f, 96.0f)
            close()
            moveTo(192.57f, 416.0f)
            horizontalLineTo(192.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 176.0f, 400.57f)
            lineTo(168.0f, 176.57f)
            arcTo(16.0f, 16.0f, 0.0f, true, true, 200.0f, 175.43f)
            lineTo(208.0f, 399.43f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 192.57f, 416.0f)
            close()
            moveTo(272.0f, 400.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 240.0f, 400.0f)
            verticalLineTo(176.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 272.0f, 176.0f)
            close()
            moveTo(304.0f, 96.0f)
            horizontalLineTo(208.0f)
            verticalLineTo(72.0f)
            arcTo(7.91f, 7.91f, 0.0f, false, true, 216.0f, 64.0f)
            horizontalLineTo(296.0f)
            arcTo(7.91f, 7.91f, 0.0f, false, true, 304.0f, 72.0f)
            close()
            moveTo(336.0f, 400.57f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 320.0f, 416.0f)
            horizontalLineTo(319.42f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 304.0f, 399.43f)
            lineTo(312.0f, 175.43f)
            arcTo(16.0f, 16.0f, 0.0f, true, true, 344.0f, 176.57f)
            close()
          }
            }
            .build()
    }

    val Sunny: ImageVector by lazy {
        ImageVector.Builder(
            name = "Sunny",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 118.0f)
            arcTo(22.0f, 22.0f, 0.0f, false, true, 234.0f, 96.0f)
            verticalLineTo(48.0f)
            arcTo(22.0f, 22.0f, 0.0f, false, true, 278.0f, 48.0f)
            verticalLineTo(96.0f)
            arcTo(22.0f, 22.0f, 0.0f, false, true, 256.0f, 118.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 486.0f)
            arcTo(22.0f, 22.0f, 0.0f, false, true, 234.0f, 464.0f)
            verticalLineTo(416.0f)
            arcTo(22.0f, 22.0f, 0.0f, false, true, 278.0f, 416.0f)
            verticalLineTo(464.0f)
            arcTo(22.0f, 22.0f, 0.0f, false, true, 256.0f, 486.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(369.14f, 164.86f)
            arcTo(22.0f, 22.0f, 0.0f, false, true, 353.58f, 127.31f)
            lineTo(387.52f, 93.37f)
            arcTo(22.0f, 22.0f, 0.0f, false, true, 418.63f, 124.48f)
            lineTo(384.69f, 158.42f)
            arcTo(21.93f, 21.93f, 0.0f, false, true, 369.14f, 164.86f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(108.92f, 425.08f)
            arcTo(22.0f, 22.0f, 0.0f, false, true, 93.37f, 387.52f)
            lineTo(127.31f, 353.58f)
            arcTo(22.0f, 22.0f, 0.0f, true, true, 158.42f, 384.69f)
            lineTo(124.48f, 418.63f)
            arcTo(21.94f, 21.94f, 0.0f, false, true, 108.92f, 425.08f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(464.0f, 278.0f)
            horizontalLineTo(416.0f)
            arcTo(22.0f, 22.0f, 0.0f, false, true, 416.0f, 234.0f)
            horizontalLineTo(464.0f)
            arcTo(22.0f, 22.0f, 0.0f, false, true, 464.0f, 278.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(96.0f, 278.0f)
            horizontalLineTo(48.0f)
            arcTo(22.0f, 22.0f, 0.0f, false, true, 48.0f, 234.0f)
            horizontalLineTo(96.0f)
            arcTo(22.0f, 22.0f, 0.0f, false, true, 96.0f, 278.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(403.08f, 425.08f)
            arcTo(21.94f, 21.94f, 0.0f, false, true, 387.52f, 418.63f)
            lineTo(353.58f, 384.69f)
            arcTo(22.0f, 22.0f, 0.0f, false, true, 384.69f, 353.58f)
            lineTo(418.63f, 387.52f)
            arcTo(22.0f, 22.0f, 0.0f, false, true, 403.08f, 425.08f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(142.86f, 164.86f)
            arcTo(21.89f, 21.89f, 0.0f, false, true, 127.31f, 158.42f)
            lineTo(93.37f, 124.48f)
            arcTo(22.0f, 22.0f, 0.0f, false, true, 124.48f, 93.37f)
            lineTo(158.42f, 127.31f)
            arcTo(22.0f, 22.0f, 0.0f, false, true, 142.86f, 164.86f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 358.0f)
            arcTo(102.0f, 102.0f, 0.0f, true, true, 358.0f, 256.0f)
            arcTo(102.12f, 102.12f, 0.0f, false, true, 256.0f, 358.0f)
            close()
          }
            }
            .build()
    }

    val Moon: ImageVector by lazy {
        ImageVector.Builder(
            name = "Moon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(264.0f, 480.0f)
            arcTo(232.0f, 232.0f, 0.0f, false, true, 32.0f, 248.0f)
            curveTo(32.0f, 154.0f, 86.0f, 69.72f, 169.61f, 33.33f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 190.67f, 54.39f)
            curveTo(181.07f, 76.43f, 176.0f, 104.66f, 176.0f, 136.0f)
            curveTo(176.0f, 246.28f, 265.72f, 336.0f, 376.0f, 336.0f)
            curveTo(407.34f, 336.0f, 435.57f, 330.93f, 457.61f, 321.33f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 478.67f, 342.39f)
            curveTo(442.28f, 426.0f, 358.0f, 480.0f, 264.0f, 480.0f)
            close()
          }
            }
            .build()
    }

    val Contrast: ImageVector by lazy {
        ImageVector.Builder(
            name = "Contrast",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 32.0f)
            arcTo(224.0f, 224.0f, 0.0f, false, false, 97.61f, 414.39f)
            arcTo(224.0f, 224.0f, 0.0f, true, false, 414.39f, 97.61f)
            arcTo(222.53f, 222.53f, 0.0f, false, false, 256.0f, 32.0f)
            close()
            moveTo(64.0f, 256.0f)
            curveTo(64.0f, 150.13f, 150.13f, 64.0f, 256.0f, 64.0f)
            verticalLineTo(448.0f)
            curveTo(150.13f, 448.0f, 64.0f, 361.87f, 64.0f, 256.0f)
            close()
          }
            }
            .build()
    }

    val Search: ImageVector by lazy {
        ImageVector.Builder(
            name = "Search",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(456.69f, 421.39f)
            lineTo(362.6f, 327.3f)
            arcTo(173.81f, 173.81f, 0.0f, false, false, 397.44f, 222.72f)
            curveTo(397.44f, 126.38f, 319.06f, 48.0f, 222.72f, 48.0f)
            reflectiveCurveTo(48.0f, 126.38f, 48.0f, 222.72f)
            reflectiveCurveTo(126.38f, 397.44f, 222.72f, 397.44f)
            arcTo(173.81f, 173.81f, 0.0f, false, false, 327.3f, 362.6f)
            lineTo(421.39f, 456.69f)
            arcTo(25.0f, 25.0f, 0.0f, false, false, 456.69f, 421.39f)
            close()
            moveTo(97.92f, 222.72f)
            arcTo(124.8f, 124.8f, 0.0f, true, true, 222.72f, 347.52f)
            arcTo(124.95f, 124.95f, 0.0f, false, true, 97.92f, 222.72f)
            close()
          }
            }
            .build()
    }

    val ColorPalette: ImageVector by lazy {
        ImageVector.Builder(
            name = "ColorPalette",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(441.0f, 336.2f)
            lineTo(440.94f, 336.15f)
            curveTo(431.01f, 326.97f, 418.16f, 324.81f, 408.78f, 323.23f)
            lineTo(408.09f, 323.11f)
            curveTo(399.04f, 321.62f, 397.61f, 320.61f, 393.51f, 316.94f)
            curveTo(391.07f, 314.77f, 388.16f, 311.29f, 388.16f, 307.0f)
            reflectiveCurveTo(391.07f, 299.23f, 393.5f, 297.06f)
            lineTo(423.78f, 270.19f)
            curveTo(449.7f, 247.28f, 463.98f, 216.53f, 463.98f, 183.6f)
            reflectiveCurveTo(449.73f, 119.92f, 423.78f, 97.0f)
            curveTo(387.89f, 65.41f, 338.78f, 48.0f, 285.41f, 48.0f)
            curveTo(223.72f, 48.0f, 162.0f, 71.37f, 116.0f, 112.11f)
            curveTo(72.13f, 150.88f, 48.0f, 202.82f, 48.0f, 258.35f)
            reflectiveCurveTo(72.16f, 365.82f, 116.0f, 404.58f)
            curveTo(137.75f, 423.82f, 163.49f, 438.76f, 192.52f, 449.0f)
            arcTo(266.17f, 266.17f, 0.0f, false, false, 279.39f, 464.0f)
            horizontalLineTo(281.2f)
            curveTo(342.2f, 464.0f, 400.29f, 443.43f, 440.59f, 407.6f)
            curveTo(450.29f, 399.04f, 455.74f, 386.77f, 455.93f, 373.04f)
            curveTo(456.14f, 358.87f, 450.56f, 345.09f, 441.0f, 336.2f)
            close()
            moveTo(112.0f, 208.0f)
            arcTo(32.0f, 32.0f, 0.0f, true, true, 144.0f, 240.0f)
            arcTo(32.0f, 32.0f, 0.0f, false, true, 112.0f, 208.0f)
            close()
            moveTo(152.0f, 343.0f)
            arcTo(32.0f, 32.0f, 0.0f, true, true, 184.0f, 311.0f)
            arcTo(32.0f, 32.0f, 0.0f, false, true, 152.0f, 343.0f)
            close()
            moveTo(192.0f, 144.0f)
            arcTo(32.0f, 32.0f, 0.0f, true, true, 224.0f, 176.0f)
            arcTo(32.0f, 32.0f, 0.0f, false, true, 192.0f, 144.0f)
            close()
            moveTo(256.0f, 415.0f)
            arcTo(48.0f, 48.0f, 0.0f, true, true, 304.0f, 367.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 256.0f, 415.0f)
            close()
            moveTo(328.0f, 176.0f)
            arcTo(32.0f, 32.0f, 0.0f, true, true, 360.0f, 144.0f)
            arcTo(32.0f, 32.0f, 0.0f, false, true, 328.0f, 176.0f)
            close()
          }
            }
            .build()
    }

    val Refresh: ImageVector by lazy {
        ImageVector.Builder(
            name = "Refresh",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Miter,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(320.0f, 146.0f)
            reflectiveCurveTo(344.36f, 134.0f, 256.0f, 134.0f)
            arcTo(160.0f, 160.0f, 0.0f, true, false, 416.0f, 294.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 58.0f)
            lineTo(336.0f, 138.0f)
            lineTo(256.0f, 218.0f)
          }
            }
            .build()
    }

    val Create: ImageVector by lazy {
        ImageVector.Builder(
            name = "Create",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(459.94f, 53.25f)
            arcTo(16.06f, 16.06f, 0.0f, false, false, 436.72f, 52.69f)
            lineTo(424.35f, 65.0f)
            arcTo(8.0f, 8.0f, 0.0f, false, false, 424.35f, 76.31f)
            lineTo(435.69f, 87.63f)
            arcTo(8.0f, 8.0f, 0.0f, false, false, 447.03f, 87.63f)
            lineTo(459.09f, 75.63f)
            curveTo(465.19f, 69.54f, 465.76f, 59.62f, 459.94f, 53.25f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(399.34f, 90.0f)
            lineTo(218.82f, 270.2f)
            arcTo(9.0f, 9.0f, 0.0f, false, false, 216.51f, 274.13f)
            lineTo(208.16f, 299.0f)
            arcTo(3.91f, 3.91f, 0.0f, false, false, 213.02f, 303.86f)
            lineTo(237.87f, 295.51f)
            arcTo(9.0f, 9.0f, 0.0f, false, false, 241.8f, 293.2f)
            lineTo(422.0f, 112.66f)
            arcTo(9.0f, 9.0f, 0.0f, false, false, 422.0f, 100.0f)
            lineTo(412.05f, 90.0f)
            arcTo(9.0f, 9.0f, 0.0f, false, false, 399.34f, 90.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(386.34f, 193.66f)
            lineTo(264.45f, 315.79f)
            arcTo(41.08f, 41.08f, 0.0f, false, true, 247.58f, 326.0f)
            lineTo(221.68f, 334.67f)
            arcTo(35.92f, 35.92f, 0.0f, false, true, 177.35f, 290.34f)
            lineTo(186.02f, 264.44f)
            arcTo(41.08f, 41.08f, 0.0f, false, true, 196.21f, 247.57f)
            lineTo(318.34f, 125.66f)
            arcTo(8.0f, 8.0f, 0.0f, false, false, 312.69f, 112.0f)
            horizontalLineTo(104.0f)
            arcTo(56.0f, 56.0f, 0.0f, false, false, 48.0f, 168.0f)
            verticalLineTo(408.0f)
            arcTo(56.0f, 56.0f, 0.0f, false, false, 104.0f, 464.0f)
            horizontalLineTo(344.0f)
            arcTo(56.0f, 56.0f, 0.0f, false, false, 400.0f, 408.0f)
            verticalLineTo(199.31f)
            arcTo(8.0f, 8.0f, 0.0f, false, false, 386.34f, 193.66f)
            close()
          }
            }
            .build()
    }

    val Calendar: ImageVector by lazy {
        ImageVector.Builder(
            name = "Calendar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(480.0f, 128.0f)
            arcTo(64.0f, 64.0f, 0.0f, false, false, 416.0f, 64.0f)
            horizontalLineTo(400.0f)
            verticalLineTo(48.45f)
            curveTo(400.0f, 39.84f, 393.38f, 32.45f, 384.77f, 32.02f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 368.0f, 48.0f)
            verticalLineTo(64.0f)
            horizontalLineTo(144.0f)
            verticalLineTo(48.45f)
            curveTo(144.0f, 39.84f, 137.38f, 32.45f, 128.77f, 32.02f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 112.0f, 48.0f)
            verticalLineTo(64.0f)
            horizontalLineTo(96.0f)
            arcTo(64.0f, 64.0f, 0.0f, false, false, 32.0f, 128.0f)
            verticalLineTo(140.0f)
            arcTo(4.0f, 4.0f, 0.0f, false, false, 36.0f, 144.0f)
            horizontalLineTo(476.0f)
            arcTo(4.0f, 4.0f, 0.0f, false, false, 480.0f, 140.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(32.0f, 416.0f)
            arcTo(64.0f, 64.0f, 0.0f, false, false, 96.0f, 480.0f)
            horizontalLineTo(416.0f)
            arcTo(64.0f, 64.0f, 0.0f, false, false, 480.0f, 416.0f)
            verticalLineTo(179.0f)
            arcTo(3.0f, 3.0f, 0.0f, false, false, 477.0f, 176.0f)
            horizontalLineTo(35.0f)
            arcTo(3.0f, 3.0f, 0.0f, false, false, 32.0f, 179.0f)
            close()
            moveTo(376.0f, 208.0f)
            arcTo(24.0f, 24.0f, 0.0f, true, true, 352.0f, 232.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 376.0f, 208.0f)
            close()
            moveTo(376.0f, 288.0f)
            arcTo(24.0f, 24.0f, 0.0f, true, true, 352.0f, 312.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 376.0f, 288.0f)
            close()
            moveTo(296.0f, 208.0f)
            arcTo(24.0f, 24.0f, 0.0f, true, true, 272.0f, 232.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 296.0f, 208.0f)
            close()
            moveTo(296.0f, 288.0f)
            arcTo(24.0f, 24.0f, 0.0f, true, true, 272.0f, 312.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 296.0f, 288.0f)
            close()
            moveTo(296.0f, 368.0f)
            arcTo(24.0f, 24.0f, 0.0f, true, true, 272.0f, 392.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 296.0f, 368.0f)
            close()
            moveTo(216.0f, 288.0f)
            arcTo(24.0f, 24.0f, 0.0f, true, true, 192.0f, 312.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 216.0f, 288.0f)
            close()
            moveTo(216.0f, 368.0f)
            arcTo(24.0f, 24.0f, 0.0f, true, true, 192.0f, 392.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 216.0f, 368.0f)
            close()
            moveTo(136.0f, 288.0f)
            arcTo(24.0f, 24.0f, 0.0f, true, true, 112.0f, 312.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 136.0f, 288.0f)
            close()
            moveTo(136.0f, 368.0f)
            arcTo(24.0f, 24.0f, 0.0f, true, true, 112.0f, 392.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 136.0f, 368.0f)
            close()
          }
            }
            .build()
    }

    val Time: ImageVector by lazy {
        ImageVector.Builder(
            name = "Time",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 48.0f)
            curveTo(141.13f, 48.0f, 48.0f, 141.13f, 48.0f, 256.0f)
            reflectiveCurveTo(141.13f, 464.0f, 256.0f, 464.0f)
            reflectiveCurveTo(464.0f, 370.87f, 464.0f, 256.0f)
            reflectiveCurveTo(370.87f, 48.0f, 256.0f, 48.0f)
            close()
            moveTo(352.0f, 288.0f)
            horizontalLineTo(256.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 240.0f, 272.0f)
            verticalLineTo(128.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 272.0f, 128.0f)
            verticalLineTo(256.0f)
            horizontalLineTo(352.0f)
            arcTo(16.0f, 16.0f, 0.0f, false, true, 352.0f, 288.0f)
            close()
          }
            }
            .build()
    }

    val InformationCircleOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "InformationCircleOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Miter,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(248.0f, 64.0f)
            curveTo(146.39f, 64.0f, 64.0f, 146.39f, 64.0f, 248.0f)
            reflectiveCurveTo(146.39f, 432.0f, 248.0f, 432.0f)
            reflectiveCurveTo(432.0f, 349.61f, 432.0f, 248.0f)
            reflectiveCurveTo(349.61f, 64.0f, 248.0f, 64.0f)
            close()
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(220.0f, 220.0f)
            lineTo(252.0f, 220.0f)
            lineTo(252.0f, 336.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Miter,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(208.0f, 340.0f)
            lineTo(296.0f, 340.0f)
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(248.0f, 130.0f)
            arcTo(26.0f, 26.0f, 0.0f, true, false, 274.0f, 156.0f)
            arcTo(26.0f, 26.0f, 0.0f, false, false, 248.0f, 130.0f)
            close()
          }
            }
            .build()
    }

    val ArrowDown: ImageVector by lazy {
        ImageVector.Builder(
            name = "ArrowDown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 48.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(112.0f, 268.0f)
            lineTo(256.0f, 412.0f)
            lineTo(400.0f, 268.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 48.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 392.0f)
            lineTo(256.0f, 100.0f)
          }
            }
            .build()
    }

    val ArrowUp: ImageVector by lazy {
        ImageVector.Builder(
            name = "ArrowUp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 48.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(112.0f, 244.0f)
            lineTo(256.0f, 100.0f)
            lineTo(400.0f, 244.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 48.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 120.0f)
            lineTo(256.0f, 412.0f)
          }
            }
            .build()
    }

    val Call: ImageVector by lazy {
        ImageVector.Builder(
            name = "Call",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(391.0f, 480.0f)
            curveTo(371.48f, 480.0f, 344.06f, 472.94f, 303.0f, 450.0f)
            curveTo(253.07f, 422.0f, 214.45f, 396.15f, 164.79f, 346.62f)
            curveTo(116.91f, 298.77f, 93.61f, 267.79f, 61.0f, 208.45f)
            curveTo(24.16f, 141.45f, 30.44f, 106.33f, 37.46f, 91.32f)
            curveTo(45.82f, 73.38f, 58.16f, 62.65f, 74.11f, 52.0f)
            arcTo(176.3f, 176.3f, 0.0f, false, true, 102.75f, 36.8f)
            curveTo(103.75f, 36.37f, 104.68f, 35.96f, 105.51f, 35.59f)
            curveTo(110.46f, 33.36f, 117.96f, 29.99f, 127.46f, 33.59f)
            curveTo(133.8f, 35.97f, 139.46f, 40.84f, 148.32f, 49.59f)
            curveTo(166.49f, 67.51f, 191.32f, 107.42f, 200.48f, 127.02f)
            curveTo(206.63f, 140.23f, 210.7f, 148.95f, 210.71f, 158.73f)
            curveTo(210.71f, 170.18f, 204.95f, 179.01f, 197.96f, 188.54f)
            curveTo(196.65f, 190.33f, 195.35f, 192.04f, 194.09f, 193.7f)
            curveTo(186.48f, 203.7f, 184.81f, 206.59f, 185.91f, 211.75f)
            curveTo(188.14f, 222.12f, 204.77f, 252.99f, 232.1f, 280.26f)
            reflectiveCurveTo(289.41f, 323.11f, 299.82f, 325.33f)
            curveTo(305.2f, 326.48f, 308.15f, 324.74f, 318.47f, 316.86f)
            curveTo(319.95f, 315.73f, 321.47f, 314.56f, 323.06f, 313.39f)
            curveTo(333.72f, 305.46f, 342.14f, 299.85f, 353.32f, 299.85f)
            horizontalLineTo(353.38f)
            curveTo(363.11f, 299.85f, 371.44f, 304.07f, 385.24f, 311.03f)
            curveTo(403.24f, 320.11f, 444.35f, 344.62f, 462.38f, 362.81f)
            curveTo(471.15f, 371.65f, 476.04f, 377.29f, 478.43f, 383.62f)
            curveTo(482.03f, 393.15f, 478.64f, 400.62f, 476.43f, 405.62f)
            curveTo(476.06f, 406.45f, 475.65f, 407.36f, 475.22f, 408.37f)
            arcTo(176.49f, 176.49f, 0.0f, false, true, 459.93f, 436.95f)
            curveTo(449.3f, 452.85f, 438.53f, 465.16f, 420.55f, 473.53f)
            arcTo(67.42f, 67.42f, 0.0f, false, true, 391.0f, 480.0f)
            close()
          }
            }
            .build()
    }

    val ShareOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "ShareOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(336.0f, 192.0f)
            horizontalLineTo(376.0f)
            arcTo(40.0f, 40.0f, 0.0f, false, true, 416.0f, 232.0f)
            verticalLineTo(424.0f)
            arcTo(40.0f, 40.0f, 0.0f, false, true, 376.0f, 464.0f)
            horizontalLineTo(136.0f)
            arcTo(40.0f, 40.0f, 0.0f, false, true, 96.0f, 424.0f)
            verticalLineTo(232.0f)
            arcTo(40.0f, 40.0f, 0.0f, false, true, 136.0f, 192.0f)
            horizontalLineTo(176.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(336.0f, 128.0f)
            lineTo(256.0f, 48.0f)
            lineTo(176.0f, 128.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 321.0f)
            lineTo(256.0f, 48.0f)
          }
            }
            .build()
    }

    val DownloadOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "DownloadOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(336.0f, 176.0f)
            horizontalLineTo(376.0f)
            arcTo(40.0f, 40.0f, 0.0f, false, true, 416.0f, 216.0f)
            verticalLineTo(424.0f)
            arcTo(40.0f, 40.0f, 0.0f, false, true, 376.0f, 464.0f)
            horizontalLineTo(136.0f)
            arcTo(40.0f, 40.0f, 0.0f, false, true, 96.0f, 424.0f)
            verticalLineTo(216.0f)
            arcTo(40.0f, 40.0f, 0.0f, false, true, 136.0f, 176.0f)
            horizontalLineTo(176.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(176.0f, 272.0f)
            lineTo(256.0f, 352.0f)
            lineTo(336.0f, 272.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 48.0f)
            lineTo(256.0f, 336.0f)
          }
            }
            .build()
    }

    val PieChartOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "PieChartOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Miter,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.05f, 80.65f)
            quadTo(263.94f, 80.0f, 272.0f, 80.0f)
            curveTo(378.0f, 80.0f, 464.0f, 166.0f, 464.0f, 272.0f)
            reflectiveCurveTo(378.0f, 464.0f, 272.0f, 464.0f)
            arcTo(192.09f, 192.09f, 0.0f, false, true, 89.12f, 330.65f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 48.0f)
            curveTo(141.12f, 48.0f, 48.0f, 141.12f, 48.0f, 256.0f)
            arcTo(207.29f, 207.29f, 0.0f, false, false, 66.09f, 341.0f)
            lineTo(256.0f, 256.0f)
            close()
          }
            }
            .build()
    }

    val DocumentTextOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "DocumentTextOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(416.0f, 221.25f)
            verticalLineTo(416.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 368.0f, 464.0f)
            horizontalLineTo(144.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 96.0f, 416.0f)
            verticalLineTo(96.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 144.0f, 48.0f)
            horizontalLineTo(242.75f)
            arcTo(32.0f, 32.0f, 0.0f, false, true, 265.37f, 57.37f)
            lineTo(406.63f, 198.63f)
            arcTo(32.0f, 32.0f, 0.0f, false, true, 416.0f, 221.25f)
            close()
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 56.0f)
            verticalLineTo(176.0f)
            arcTo(32.0f, 32.0f, 0.0f, false, false, 288.0f, 208.0f)
            horizontalLineTo(408.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(176.0f, 288.0f)
            lineTo(336.0f, 288.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(176.0f, 368.0f)
            lineTo(336.0f, 368.0f)
          }
            }
            .build()
    }

    val ImageOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "ImageOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(96.0f, 80.0f)
            horizontalLineTo(416.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 464.0f, 128.0f)
            verticalLineTo(384.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 416.0f, 432.0f)
            horizontalLineTo(96.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 48.0f, 384.0f)
            verticalLineTo(128.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 96.0f, 80.0f)
            close()
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Miter,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(304.0f, 176.0f)
            arcTo(32.0f, 32.0f, 0.0f, false, true, 368.0f, 176.0f)
            arcTo(32.0f, 32.0f, 0.0f, false, true, 304.0f, 176.0f)
            close()
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(304.0f, 335.79f)
            lineTo(213.34f, 245.3f)
            arcTo(32.0f, 32.0f, 0.0f, false, false, 169.47f, 244.0f)
            lineTo(48.0f, 352.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(224.0f, 432.0f)
            lineTo(347.34f, 308.66f)
            arcTo(32.0f, 32.0f, 0.0f, false, true, 390.45f, 306.66f)
            lineTo(464.0f, 368.0f)
          }
            }
            .build()
    }

    val CallOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "CallOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Miter,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(451.0f, 374.0f)
            curveTo(435.12f, 358.0f, 396.66f, 334.65f, 378.0f, 325.24f)
            curveTo(353.7f, 313.0f, 351.7f, 312.0f, 332.6f, 326.19f)
            curveTo(319.86f, 335.66f, 311.39f, 344.12f, 296.48f, 340.94f)
            reflectiveCurveTo(249.17f, 319.83f, 220.8f, 291.55f)
            reflectiveCurveTo(173.46f, 229.93f, 170.27f, 215.07f)
            reflectiveCurveTo(175.68f, 191.84f, 185.06f, 179.07f)
            curveTo(198.28f, 161.07f, 197.28f, 158.07f, 185.98f, 133.77f)
            curveTo(177.17f, 114.87f, 153.14f, 76.77f, 137.08f, 60.97f)
            curveTo(119.9f, 44.0f, 119.9f, 47.0f, 108.83f, 51.6f)
            arcTo(160.15f, 160.15f, 0.0f, false, false, 83.0f, 65.37f)
            curveTo(67.0f, 76.0f, 58.12f, 84.83f, 51.91f, 98.1f)
            reflectiveCurveTo(42.91f, 142.48f, 74.98f, 200.74f)
            reflectiveCurveTo(129.55f, 288.79f, 176.12f, 335.23f)
            reflectiveCurveTo(258.5f, 406.64f, 310.85f, 436.0f)
            curveTo(375.61f, 472.27f, 400.45f, 465.2f, 413.76f, 459.0f)
            reflectiveCurveTo(435.94f, 444.0f, 446.59f, 428.0f)
            arcTo(159.09f, 159.09f, 0.0f, false, false, 460.39f, 402.2f)
            curveTo(465.0f, 391.17f, 468.0f, 391.17f, 451.0f, 374.0f)
            close()
          }
            }
            .build()
    }

    val ArchiveOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "ArchiveOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(80.0f, 152.0f)
            verticalLineTo(408.0f)
            arcTo(40.12f, 40.12f, 0.0f, false, false, 120.0f, 448.0f)
            horizontalLineTo(392.0f)
            arcTo(40.12f, 40.12f, 0.0f, false, false, 432.0f, 408.0f)
            verticalLineTo(152.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(76.0f, 64.0f)
            horizontalLineTo(436.0f)
            arcTo(28.0f, 28.0f, 0.0f, false, true, 464.0f, 92.0f)
            verticalLineTo(116.0f)
            arcTo(28.0f, 28.0f, 0.0f, false, true, 436.0f, 144.0f)
            horizontalLineTo(76.0f)
            arcTo(28.0f, 28.0f, 0.0f, false, true, 48.0f, 116.0f)
            verticalLineTo(92.0f)
            arcTo(28.0f, 28.0f, 0.0f, false, true, 76.0f, 64.0f)
            close()
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(320.0f, 304.0f)
            lineTo(256.0f, 368.0f)
            lineTo(192.0f, 304.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 345.89f)
            lineTo(256.0f, 224.0f)
          }
            }
            .build()
    }

    val CalendarOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "CalendarOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(96.0f, 80.0f)
            horizontalLineTo(416.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 464.0f, 128.0f)
            verticalLineTo(416.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 416.0f, 464.0f)
            horizontalLineTo(96.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 48.0f, 416.0f)
            verticalLineTo(128.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 96.0f, 80.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(272.0f, 232.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 320.0f, 232.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 272.0f, 232.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(352.0f, 232.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 400.0f, 232.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 352.0f, 232.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(272.0f, 312.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 320.0f, 312.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 272.0f, 312.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(352.0f, 312.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 400.0f, 312.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 352.0f, 312.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(112.0f, 312.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 160.0f, 312.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 112.0f, 312.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(192.0f, 312.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 240.0f, 312.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 192.0f, 312.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(112.0f, 392.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 160.0f, 392.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 112.0f, 392.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(192.0f, 392.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 240.0f, 392.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 192.0f, 392.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(272.0f, 392.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 320.0f, 392.0f)
            arcTo(24.0f, 24.0f, 0.0f, false, true, 272.0f, 392.0f)
            close()
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(128.0f, 48.0f)
            lineTo(128.0f, 80.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(384.0f, 48.0f)
            lineTo(384.0f, 80.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(464.0f, 160.0f)
            lineTo(48.0f, 160.0f)
          }
            }
            .build()
    }

    val TimeOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "TimeOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Miter,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 64.0f)
            curveTo(150.0f, 64.0f, 64.0f, 150.0f, 64.0f, 256.0f)
            reflectiveCurveTo(150.0f, 448.0f, 256.0f, 448.0f)
            reflectiveCurveTo(448.0f, 362.0f, 448.0f, 256.0f)
            reflectiveCurveTo(362.0f, 64.0f, 256.0f, 64.0f)
            close()
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 128.0f)
            lineTo(256.0f, 272.0f)
            lineTo(352.0f, 272.0f)
          }
            }
            .build()
    }

    val EllipsisVertical: ImageVector by lazy {
        ImageVector.Builder(
            name = "EllipsisVertical",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(208.0f, 256.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 304.0f, 256.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 208.0f, 256.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(208.0f, 416.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 304.0f, 416.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 208.0f, 416.0f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(208.0f, 96.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 304.0f, 96.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 208.0f, 96.0f)
            close()
          }
            }
            .build()
    }

    val CreateOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "CreateOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(384.0f, 224.0f)
            verticalLineTo(408.0f)
            arcTo(40.0f, 40.0f, 0.0f, false, true, 344.0f, 448.0f)
            horizontalLineTo(104.0f)
            arcTo(40.0f, 40.0f, 0.0f, false, true, 64.0f, 408.0f)
            verticalLineTo(168.0f)
            arcTo(40.0f, 40.0f, 0.0f, false, true, 104.0f, 128.0f)
            horizontalLineTo(271.48f)
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(459.94f, 53.25f)
            arcTo(16.06f, 16.06f, 0.0f, false, false, 436.72f, 52.69f)
            lineTo(424.35f, 65.0f)
            arcTo(8.0f, 8.0f, 0.0f, false, false, 424.35f, 76.31f)
            lineTo(435.69f, 87.63f)
            arcTo(8.0f, 8.0f, 0.0f, false, false, 447.03f, 87.63f)
            lineTo(459.09f, 75.63f)
            curveTo(465.19f, 69.54f, 465.76f, 59.62f, 459.94f, 53.25f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(399.34f, 90.0f)
            lineTo(218.82f, 270.2f)
            arcTo(9.0f, 9.0f, 0.0f, false, false, 216.51f, 274.13f)
            lineTo(208.16f, 299.0f)
            arcTo(3.91f, 3.91f, 0.0f, false, false, 213.02f, 303.86f)
            lineTo(237.87f, 295.51f)
            arcTo(9.0f, 9.0f, 0.0f, false, false, 241.8f, 293.2f)
            lineTo(422.0f, 112.66f)
            arcTo(9.0f, 9.0f, 0.0f, false, false, 422.0f, 100.0f)
            lineTo(412.05f, 90.0f)
            arcTo(9.0f, 9.0f, 0.0f, false, false, 399.34f, 90.0f)
            close()
          }
            }
            .build()
    }

    val TrashOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "TrashOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(112.0f, 112.0f)
            lineTo(132.0f, 432.0f)
            curveTo(132.95f, 450.49f, 146.4f, 464.0f, 164.0f, 464.0f)
            horizontalLineTo(348.0f)
            curveTo(365.67f, 464.0f, 378.87f, 450.49f, 380.0f, 432.0f)
            lineTo(400.0f, 112.0f)
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Miter,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(80.0f, 112.0f)
            lineTo(432.0f, 112.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(192.0f, 112.0f)
            verticalLineTo(72.0f)
            horizontalLineTo(192.0f)
            arcTo(23.93f, 23.93f, 0.0f, false, true, 216.0f, 48.0f)
            horizontalLineTo(296.0f)
            arcTo(23.93f, 23.93f, 0.0f, false, true, 320.0f, 72.0f)
            horizontalLineTo(320.0f)
            verticalLineTo(112.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 176.0f)
            lineTo(256.0f, 400.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(184.0f, 176.0f)
            lineTo(192.0f, 400.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(328.0f, 176.0f)
            lineTo(320.0f, 400.0f)
          }
            }
            .build()
    }

    val SettingsOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "SettingsOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(262.29f, 192.31f)
            arcTo(64.0f, 64.0f, 0.0f, true, false, 319.69f, 249.71f)
            arcTo(64.13f, 64.13f, 0.0f, false, false, 262.29f, 192.31f)
            close()
            moveTo(416.39f, 256.0f)
            arcTo(154.34f, 154.34f, 0.0f, false, true, 414.86f, 276.79f)
            lineTo(460.07f, 312.25f)
            arcTo(10.81f, 10.81f, 0.0f, false, true, 462.52f, 326.0f)
            lineTo(419.75f, 400.0f)
            arcTo(10.81f, 10.81f, 0.0f, false, true, 406.61f, 404.59f)
            lineTo(361.71f, 386.51f)
            arcTo(16.11f, 16.11f, 0.0f, false, false, 346.54f, 388.26f)
            arcTo(164.48f, 164.48f, 0.0f, false, true, 325.0f, 400.8f)
            arcTo(15.94f, 15.94f, 0.0f, false, false, 316.18f, 412.94f)
            lineTo(309.45f, 460.83f)
            arcTo(11.08f, 11.08f, 0.0f, false, true, 298.77f, 470.0f)
            horizontalLineTo(213.23f)
            arcTo(11.11f, 11.11f, 0.0f, false, true, 202.54f, 461.13f)
            lineTo(195.82f, 413.31f)
            arcTo(16.07f, 16.07f, 0.0f, false, false, 186.82f, 401.09f)
            arcTo(155.3f, 155.3f, 0.0f, false, true, 165.36f, 388.52f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 150.25f, 386.81f)
            lineTo(105.36f, 404.88f)
            arcTo(10.81f, 10.81f, 0.0f, false, true, 92.22f, 400.3f)
            lineTo(49.45f, 326.3f)
            arcTo(10.8f, 10.8f, 0.0f, false, true, 51.9f, 312.55f)
            lineTo(90.11f, 282.55f)
            arcTo(16.05f, 16.05f, 0.0f, false, false, 96.11f, 268.47f)
            curveTo(95.75f, 264.3f, 95.53f, 260.14f, 95.53f, 255.97f)
            reflectiveCurveTo(95.74f, 247.7f, 96.11f, 243.62f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 90.04f, 229.68f)
            lineTo(51.85f, 199.68f)
            arcTo(10.81f, 10.81f, 0.0f, false, true, 49.48f, 186.0f)
            lineTo(92.25f, 112.0f)
            arcTo(10.81f, 10.81f, 0.0f, false, true, 105.39f, 107.41f)
            lineTo(150.29f, 125.49f)
            arcTo(16.11f, 16.11f, 0.0f, false, false, 165.46f, 123.74f)
            arcTo(164.48f, 164.48f, 0.0f, false, true, 187.0f, 111.2f)
            arcTo(15.94f, 15.94f, 0.0f, false, false, 195.82f, 99.06f)
            lineTo(202.55f, 51.17f)
            arcTo(11.08f, 11.08f, 0.0f, false, true, 213.23f, 42.0f)
            horizontalLineTo(298.77f)
            arcTo(11.11f, 11.11f, 0.0f, false, true, 309.46f, 50.87f)
            lineTo(316.18f, 98.69f)
            arcTo(16.07f, 16.07f, 0.0f, false, false, 325.18f, 110.91f)
            arcTo(155.3f, 155.3f, 0.0f, false, true, 346.64f, 123.48f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 361.75f, 125.19f)
            lineTo(406.64f, 107.12f)
            arcTo(10.81f, 10.81f, 0.0f, false, true, 419.78f, 111.7f)
            lineTo(462.55f, 185.7f)
            arcTo(10.8f, 10.8f, 0.0f, false, true, 460.1f, 199.45f)
            lineTo(421.89f, 229.45f)
            arcTo(16.05f, 16.05f, 0.0f, false, false, 415.84f, 243.53f)
            curveTo(416.17f, 247.67f, 416.39f, 251.83f, 416.39f, 256.0f)
            close()
          }
            }
            .build()
    }

    val PersonCircleOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "PersonCircleOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(258.9f, 48.0f)
            curveTo(141.92f, 46.42f, 46.42f, 141.92f, 48.0f, 258.9f)
            curveTo(49.56f, 371.09f, 140.91f, 462.44f, 253.1f, 464.0f)
            curveTo(370.1f, 465.6f, 465.58f, 370.1f, 463.98f, 253.12f)
            curveTo(462.44f, 140.91f, 371.09f, 49.56f, 258.9f, 48.0f)
            close()
            moveTo(385.32f, 375.25f)
            arcTo(4.0f, 4.0f, 0.0f, false, true, 379.18f, 374.93f)
            arcTo(124.27f, 124.27f, 0.0f, false, false, 346.83f, 345.34f)
            curveTo(321.37f, 329.0f, 289.11f, 320.0f, 256.0f, 320.0f)
            reflectiveCurveTo(190.63f, 329.0f, 165.17f, 345.34f)
            arcTo(124.24f, 124.24f, 0.0f, false, false, 132.82f, 374.92f)
            arcTo(4.0f, 4.0f, 0.0f, false, true, 126.68f, 375.24f)
            arcTo(175.32f, 175.32f, 0.0f, false, true, 80.0f, 259.0f)
            curveTo(78.37f, 161.69f, 158.22f, 80.24f, 255.57f, 80.0f)
            reflectiveCurveTo(432.0f, 158.81f, 432.0f, 256.0f)
            arcTo(175.32f, 175.32f, 0.0f, false, true, 385.32f, 375.25f)
            close()
          }
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 144.0f)
            curveTo(236.28f, 144.0f, 218.45f, 151.39f, 205.78f, 164.82f)
            reflectiveCurveTo(186.78f, 196.82f, 188.21f, 216.75f)
            curveTo(191.11f, 256.0f, 221.52f, 288.0f, 256.0f, 288.0f)
            reflectiveCurveTo(320.83f, 256.0f, 323.79f, 216.76f)
            curveTo(325.27f, 197.02f, 318.99f, 178.62f, 306.11f, 164.94f)
            curveTo(293.39f, 151.44f, 275.59f, 144.0f, 256.0f, 144.0f)
            close()
          }
            }
            .build()
    }

    val Flask: ImageVector by lazy {
        ImageVector.Builder(
            name = "Flask",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(452.32f, 365.0f)
            lineTo(327.4f, 167.12f)
            arcTo(48.07f, 48.07f, 0.0f, false, true, 320.0f, 141.48f)
            verticalLineTo(64.0f)
            horizontalLineTo(335.56f)
            curveTo(344.17f, 64.0f, 351.56f, 57.38f, 351.99f, 48.77f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 336.0f, 32.0f)
            horizontalLineTo(176.45f)
            curveTo(167.84f, 32.0f, 160.45f, 38.62f, 160.02f, 47.23f)
            arcTo(16.0f, 16.0f, 0.0f, false, false, 176.0f, 64.0f)
            horizontalLineTo(192.0f)
            verticalLineTo(141.48f)
            arcTo(47.92f, 47.92f, 0.0f, false, true, 184.59f, 167.11f)
            lineTo(59.68f, 365.0f)
            arcTo(74.0f, 74.0f, 0.0f, false, false, 57.18f, 440.84f)
            curveTo(70.44f, 465.19f, 96.36f, 480.0f, 124.13f, 480.0f)
            horizontalLineTo(387.87f)
            curveTo(415.64f, 480.0f, 441.56f, 465.19f, 454.82f, 440.79f)
            arcTo(74.0f, 74.0f, 0.0f, false, false, 452.32f, 365.0f)
            close()
            moveTo(211.66f, 184.2f)
            arcTo(79.94f, 79.94f, 0.0f, false, false, 224.0f, 141.48f)
            verticalLineTo(68.0f)
            arcTo(4.0f, 4.0f, 0.0f, false, true, 228.0f, 64.0f)
            horizontalLineTo(284.0f)
            arcTo(4.0f, 4.0f, 0.0f, false, true, 288.0f, 68.0f)
            verticalLineTo(141.48f)
            arcTo(79.94f, 79.94f, 0.0f, false, false, 300.35f, 184.2f)
            lineTo(358.15f, 275.73f)
            arcTo(8.0f, 8.0f, 0.0f, false, true, 351.37f, 288.0f)
            horizontalLineTo(160.63f)
            arcTo(8.0f, 8.0f, 0.0f, false, true, 153.86f, 275.73f)
            close()
          }
            }
            .build()
    }

    val DocumentOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "DocumentOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(416.0f, 221.25f)
            verticalLineTo(416.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 368.0f, 464.0f)
            horizontalLineTo(144.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 96.0f, 416.0f)
            verticalLineTo(96.0f)
            arcTo(48.0f, 48.0f, 0.0f, false, true, 144.0f, 48.0f)
            horizontalLineTo(242.75f)
            arcTo(32.0f, 32.0f, 0.0f, false, true, 265.37f, 57.37f)
            lineTo(406.63f, 198.63f)
            arcTo(32.0f, 32.0f, 0.0f, false, true, 416.0f, 221.25f)
            close()
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 56.0f)
            verticalLineTo(176.0f)
            arcTo(32.0f, 32.0f, 0.0f, false, false, 288.0f, 208.0f)
            horizontalLineTo(408.0f)
          }
            }
            .build()
    }

    val CloudUploadOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "CloudUploadOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(320.0f, 367.79f)
            horizontalLineTo(396.0f)
            curveTo(451.0f, 367.79f, 496.0f, 338.58f, 496.0f, 284.19f)
            reflectiveCurveTo(443.0f, 202.72f, 400.0f, 200.59f)
            curveTo(391.11f, 115.53f, 329.0f, 63.79f, 256.0f, 63.79f)
            curveTo(187.0f, 63.79f, 142.56f, 109.58f, 128.0f, 154.99f)
            curveTo(68.0f, 160.69f, 16.0f, 198.87f, 16.0f, 261.39f)
            reflectiveCurveTo(70.0f, 367.79f, 136.0f, 367.79f)
            horizontalLineTo(192.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(320.0f, 255.79f)
            lineTo(256.0f, 191.79f)
            lineTo(192.0f, 255.79f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 448.21f)
            lineTo(256.0f, 207.79f)
          }
            }
            .build()
    }

    val CloudOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "CloudOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(400.0f, 240.0f)
            curveTo(391.11f, 150.46f, 329.0f, 96.0f, 256.0f, 96.0f)
            curveTo(187.0f, 96.0f, 142.56f, 144.2f, 128.0f, 192.0f)
            curveTo(68.0f, 198.0f, 16.0f, 241.59f, 16.0f, 304.0f)
            curveTo(16.0f, 370.0f, 70.0f, 416.0f, 136.0f, 416.0f)
            horizontalLineTo(396.0f)
            curveTo(451.0f, 416.0f, 496.0f, 388.56f, 496.0f, 328.0f)
            curveTo(496.0f, 268.18f, 443.0f, 242.24f, 400.0f, 240.0f)
            close()
          }
            }
            .build()
    }

    val PeopleOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "PeopleOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(402.0f, 168.0f)
            curveTo(399.07f, 208.67f, 368.9f, 240.0f, 336.0f, 240.0f)
            curveTo(303.1f, 240.0f, 272.88f, 208.68f, 270.0f, 168.0f)
            curveTo(267.0f, 125.69f, 296.37f, 96.0f, 336.0f, 96.0f)
            curveTo(375.63f, 96.0f, 405.0f, 126.46f, 402.0f, 168.0f)
            close()
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(336.0f, 304.0f)
            curveTo(270.83f, 304.0f, 208.16f, 336.37f, 192.46f, 399.41f)
            curveTo(190.38f, 407.75f, 195.61f, 416.0f, 204.18f, 416.0f)
            horizontalLineTo(467.83f)
            curveTo(476.4f, 416.0f, 481.6f, 407.75f, 479.55f, 399.41f)
            curveTo(463.85f, 335.36f, 401.18f, 304.0f, 336.0f, 304.0f)
            close()
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(200.0f, 185.94f)
            curveTo(197.66f, 218.42f, 173.28f, 244.0f, 147.0f, 244.0f)
            curveTo(120.72f, 244.0f, 96.3f, 218.43f, 94.0f, 185.94f)
            curveTo(91.61f, 152.15f, 115.34f, 128.0f, 147.0f, 128.0f)
            curveTo(178.66f, 128.0f, 202.39f, 152.77f, 200.0f, 185.94f)
            close()
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(206.0f, 306.0f)
            curveTo(187.95f, 297.73f, 168.07f, 294.55f, 147.0f, 294.55f)
            curveTo(95.0f, 294.55f, 44.9f, 320.4f, 32.35f, 370.75f)
            curveTo(30.7f, 377.41f, 34.88f, 384.0f, 41.72f, 384.0f)
            horizontalLineTo(154.0f)
          }
            }
            .build()
    }

    val KeyOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "KeyOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(218.1f, 167.17f)
            curveTo(218.1f, 180.17f, 218.1f, 192.77f, 222.2f, 204.57f)
            curveTo(179.1f, 255.17f, 65.3f, 388.87f, 54.7f, 399.07f)
            curveTo(53.03f, 401.36f, 50.91f, 403.28f, 49.75f, 405.86f)
            curveTo(48.59f, 408.44f, 48.28f, 411.27f, 48f, 414.07f)
            curveTo(48f, 422.57f, 53.2f, 430.77f, 57.6f, 435.37f)
            curveTo(64.2f, 442.27f, 92.4f, 468.37f, 97.6f, 463.37f)
            curveTo(113f, 448.37f, 116.1f, 444.37f, 122.4f, 438.17f)
            curveTo(131.9f, 428.87f, 121.4f, 409.87f, 124.7f, 402.17f)
            reflectiveCurveTo(131.5f, 392.97f, 137.2f, 391.77f)
            reflectiveCurveTo(153f, 394.67f, 160.9f, 394.77f)
            curveTo(169.2f, 394.87f, 173.7f, 391.37f, 179.9f, 385.57f)
            curveTo(184.9f, 380.97f, 188.5f, 376.67f, 188.6f, 369.97f)
            curveTo(188.8f, 360.97f, 175.8f, 349.07f, 185.5f, 339.57f)
            reflectiveCurveTo(209.2f, 345.77f, 219.5f, 344.57f)
            reflectiveCurveTo(242.3f, 329.07f, 243.6f, 322.97f)
            curveTo(231.9f, 301.17f, 233.9f, 292.27f, 244.3f, 319.97f)
            curveTo(245f, 316.97f, 251.1f, 309.97f, 255.7f, 308.97f)
            reflectiveCurveTo(280.7f, 315.87f, 285.3f, 314.87f)
            curveTo(290.9f, 313.67f, 297.4f, 307.77f, 302.7f, 304.47f)
            curveTo(318.2f, 311.17f, 332.3f, 313.87f, 350.4f, 313.87f)
            curveTo(418.9f, 313.87f, 474.4f, 260.47f, 474.4f, 194.67f)
            reflectiveCurveTo(408.5f, 48f, 340f, 48f)
            reflectiveCurveTo(218.1f, 101.37f, 218.1f, 167.17f)
            close()
            moveTo(400f, 144f)
            curveTo(400f, 161.67f, 385.67f, 176f, 368f, 176f)
            curveTo(350.33f, 176f, 336f, 161.67f, 336f, 144f)
            curveTo(336f, 126.33f, 350.33f, 112f, 368f, 112f)
            curveTo(385.67f, 112f, 400f, 126.33f, 400f, 144f)
            close()
          }
            }
            .build()
    }

    val CloudOfflineOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "CloudOfflineOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(93.72f, 183.25f)
            curveTo(49.49f, 198.05f, 16f, 233.1f, 16f, 288f)
            curveTo(16f, 354f, 70f, 400f, 136f, 400f)
            horizontalLineTo(320.37f)
            moveTo(467.82f, 377.74f)
            curveTo(485.24f, 363.3f, 496f, 341.61f, 496f, 312f)
            curveTo(496f, 252.18f, 443f, 226.24f, 400f, 224f)
            curveTo(391.11f, 134.46f, 329f, 80f, 256f, 80f)
            curveTo(229.84f, 80f, 207.21f, 86.93f, 188.4f, 98.14f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 10f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(448f, 448f)
            lineTo(64f, 64f)
          }
            }
            .build()
    }

    val ExitOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "ExitOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(320f, 176f)
            verticalLineTo(136f)
            curveTo(320f, 113.91f, 302.09f, 96f, 280f, 96f)
            horizontalLineTo(88f)
            curveTo(65.91f, 96f, 48f, 113.91f, 48f, 136f)
            verticalLineTo(376f)
            curveTo(48f, 398.09f, 65.91f, 416f, 88f, 416f)
            horizontalLineTo(280f)
            curveTo(302.09f, 416f, 320f, 398.09f, 320f, 376f)
            verticalLineTo(336f)
            moveTo(384f, 176f)
            lineTo(464f, 256f)
            lineTo(384f, 336f)
            moveTo(191f, 256f)
            horizontalLineTo(464f)
          }
            }
            .build()
    }

    val CloudDownloadOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "CloudDownloadOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(320.0f, 336.0f)
            horizontalLineTo(396.0f)
            curveTo(451.0f, 336.0f, 496.0f, 314.79f, 496.0f, 260.4f)
            reflectiveCurveTo(443.0f, 186.93f, 400.0f, 184.8f)
            curveTo(391.11f, 99.74f, 329.0f, 48.0f, 256.0f, 48.0f)
            curveTo(187.0f, 48.0f, 142.56f, 93.79f, 128.0f, 139.2f)
            curveTo(68.0f, 144.9f, 16.0f, 175.08f, 16.0f, 237.6f)
            reflectiveCurveTo(70.0f, 336.0f, 136.0f, 336.0f)
            horizontalLineTo(192.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(192.0f, 400.1f)
            lineTo(256.0f, 464.0f)
            lineTo(320.0f, 400.1f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 32.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 224.0f)
            lineTo(256.0f, 448.03f)
          }
            }
            .build()
    }
    val LogoGoogle: ImageVector by lazy {
        ImageVector.Builder(
            name = "LogoGoogle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(473.16f, 221.48f)
            lineTo(470.9f, 211.89f)
            horizontalLineTo(262.46f)
            verticalLineTo(300.11f)
            horizontalLineTo(387.0f)
            curveTo(374.07f, 361.51f, 314.07f, 393.83f, 265.06f, 393.83f)
            curveTo(229.4f, 393.83f, 191.81f, 378.83f, 166.93f, 354.72f)
            arcTo(140.08f, 140.08f, 0.0f, false, true, 125.13f, 255.84f)
            curveTo(125.13f, 218.68f, 141.83f, 181.51f, 166.13f, 157.06f)
            curveTo(190.43f, 132.61f, 227.13f, 118.93f, 263.62f, 118.93f)
            curveTo(305.41f, 118.93f, 335.36f, 141.12f, 346.56f, 151.24f)
            lineTo(409.25f, 88.88f)
            curveTo(390.86f, 72.72f, 340.34f, 32.0f, 261.6f, 32.0f)
            curveTo(200.85f, 32.0f, 142.6f, 55.27f, 100.02f, 97.71f)
            curveTo(58.0f, 139.5f, 36.25f, 199.93f, 36.25f, 256.0f)
            curveTo(36.25f, 312.07f, 56.83f, 369.48f, 97.55f, 411.6f)
            curveTo(141.06f, 456.52f, 202.68f, 480.0f, 266.13f, 480.0f)
            curveTo(323.86f, 480.0f, 378.58f, 457.38f, 417.58f, 416.34f)
            curveTo(455.92f, 375.94f, 475.75f, 320.04f, 475.75f, 261.44f)
            curveTo(475.75f, 236.77f, 473.27f, 222.12f, 473.16f, 221.48f)
            close()
          }
            }
            .build()
    }
    val LogoGithub: ImageVector by lazy {
        ImageVector.Builder(
            name = "LogoGithub",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(256.0f, 32.0f)
            curveTo(132.3f, 32.0f, 32.0f, 134.9f, 32.0f, 261.7f)
            curveTo(32.0f, 363.2f, 96.2f, 449.2f, 185.2f, 479.6f)
            arcTo(17.6f, 17.6f, 0.0f, false, false, 189.0f, 480.0f)
            curveTo(197.3f, 480.0f, 200.5f, 473.9f, 200.5f, 468.6f)
            curveTo(200.5f, 463.1f, 200.3f, 448.7f, 200.2f, 429.5f)
            arcTo(102.4f, 102.4f, 0.0f, false, true, 177.6f, 432.2f)
            curveTo(134.5f, 432.2f, 124.7f, 398.7f, 124.7f, 398.7f)
            curveTo(114.5f, 372.2f, 99.8f, 365.1f, 99.8f, 365.1f)
            curveTo(80.3f, 351.4f, 99.7f, 351.0f, 101.2f, 351.0f)
            horizontalLineTo(101.3f)
            curveTo(123.8f, 353.0f, 135.6f, 374.8f, 135.6f, 374.8f)
            curveTo(146.8f, 394.4f, 161.8f, 399.9f, 175.2f, 399.9f)
            arcTo(63.0f, 63.0f, 0.0f, false, false, 200.8f, 393.9f)
            curveTo(202.8f, 379.1f, 208.6f, 369.0f, 215.0f, 363.2f)
            curveTo(165.3f, 357.4f, 113.0f, 337.7f, 113.0f, 249.7f)
            curveTo(113.0f, 224.6f, 121.7f, 204.1f, 136.0f, 188.1f)
            curveTo(133.7f, 182.3f, 126.0f, 158.9f, 138.2f, 127.3f)
            arcTo(18.6f, 18.6f, 0.0f, false, true, 143.2f, 126.8f)
            curveTo(151.3f, 126.8f, 169.6f, 129.9f, 199.8f, 150.9f)
            arcTo(208.2f, 208.2f, 0.0f, false, true, 312.0f, 150.9f)
            curveTo(342.2f, 129.9f, 360.5f, 126.8f, 368.6f, 126.8f)
            arcTo(18.6f, 18.6f, 0.0f, false, true, 373.6f, 127.3f)
            curveTo(385.8f, 158.9f, 378.1f, 182.3f, 375.8f, 188.1f)
            curveTo(390.1f, 204.2f, 398.8f, 224.7f, 398.8f, 249.7f)
            curveTo(398.8f, 337.9f, 346.4f, 357.3f, 296.5f, 363.0f)
            curveTo(304.5f, 370.1f, 311.7f, 384.1f, 311.7f, 405.5f)
            curveTo(311.7f, 436.2f, 311.4f, 461.0f, 311.4f, 468.5f)
            curveTo(311.4f, 473.9f, 314.5f, 480.0f, 322.8f, 480.0f)
            arcTo(19.4f, 19.4f, 0.0f, false, false, 326.8f, 479.6f)
            curveTo(415.9f, 449.2f, 480.0f, 363.1f, 480.0f, 261.7f)
            curveTo(480.0f, 134.9f, 379.7f, 32.0f, 256.0f, 32.0f)
          }
            }
            .build()
    }

    val LinkOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "LinkOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        )
            .apply {
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 36.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(208.0f, 352.0f)
            horizontalLineTo(144.0f)
            arcTo(96.0f, 96.0f, 0.0f, false, true, 144.0f, 160.0f)
            horizontalLineTo(208.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 36.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(304.0f, 160.0f)
            horizontalLineTo(368.0f)
            arcTo(96.0f, 96.0f, 0.0f, false, true, 368.0f, 352.0f)
            horizontalLineTo(304.0f)
          }
          path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 36.0f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(163.29f, 256.0f)
            lineTo(350.71f, 256.0f)
          }
            }
            .build()
    }
}
