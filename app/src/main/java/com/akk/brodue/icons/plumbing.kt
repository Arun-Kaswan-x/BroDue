package com.akk.brodue.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

@Suppress("CheckReturnValue")
public val plumbing: ImageVector
  get() {
    if (_plumbing != null) {
      return _plumbing!!
    }
    _plumbing =
      ImageVector.Builder(
          name = "plumbing",
          defaultWidth = 24.dp,
          defaultHeight = 24.dp,
          viewportWidth = 24f,
          viewportHeight = 24f,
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
            moveTo(18.95f, 9.19f)
            lineTo(15.74f, 5.99f)
            lineTo(13.62f, 8.1f)
            lineTo(11.85f, 6.34f)
            lineTo(14.51f, 3.67f)
            quadTo(14.77f, 3.4f, 15.09f, 3.29f)
            reflectiveQuadTo(15.74f, 3.17f)
            quadToRelative(0.34f, 0f, 0.66f, 0.12f)
            reflectiveQuadToRelative(0.57f, 0.38f)
            lineTo(18.8f, 5.5f)
            quadToRelative(0.41f, 0.4f, 0.6f, 0.91f)
            reflectiveQuadTo(19.6f, 7.45f)
            quadToRelative(0f, 0.46f, -0.16f, 0.91f)
            reflectiveQuadTo(18.95f, 9.19f)
            close()
            moveTo(6.38f, 13.58f)
            quadTo(5.99f, 13.2f, 5.99f, 12.69f)
            reflectiveQuadTo(6.38f, 11.8f)
            lineTo(8.65f, 9.51f)
            lineToRelative(1.77f, 1.77f)
            lineToRelative(-2.3f, 2.3f)
            quadTo(7.75f, 13.97f, 7.25f, 13.97f)
            reflectiveQuadTo(6.38f, 13.58f)
            close()
            moveTo(4.9f, 20.73f)
            quadTo(4.65f, 20.47f, 4.52f, 20.14f)
            reflectiveQuadTo(4.4f, 19.47f)
            reflectiveQuadTo(4.52f, 18.8f)
            reflectiveQuadTo(4.9f, 18.22f)
            lineToRelative(6.95f, -6.93f)
            lineTo(8.5f, 7.92f)
            quadTo(8.12f, 7.55f, 8.12f, 7.05f)
            reflectiveQuadTo(8.51f, 6.17f)
            quadTo(8.88f, 5.79f, 9.38f, 5.8f)
            reflectiveQuadToRelative(0.89f, 0.39f)
            lineToRelative(3.34f, 3.34f)
            lineTo(15.04f, 8.1f)
            lineToRelative(2.54f, 2.57f)
            quadToRelative(0.23f, 0.23f, 0.23f, 0.52f)
            reflectiveQuadToRelative(-0.23f, 0.52f)
            quadToRelative(-0.23f, 0.22f, -0.54f, 0.21f)
            reflectiveQuadTo(16.45f, 11.64f)
            lineTo(7.38f, 20.72f)
            quadTo(7.11f, 20.98f, 6.8f, 21.1f)
            reflectiveQuadTo(6.15f, 21.23f)
            reflectiveQuadTo(5.48f, 21.1f)
            reflectiveQuadTo(4.9f, 20.73f)
            close()
          }
        }
        .build()
    return _plumbing!!
  }

private var _plumbing: ImageVector? = null
