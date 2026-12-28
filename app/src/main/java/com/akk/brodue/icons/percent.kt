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
public val percent: ImageVector
  get() {
    if (_percent != null) {
      return _percent!!
    }
    _percent =
      ImageVector.Builder(
          name = "percent",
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
            moveTo(7.66f, 10.82f)
            quadToRelative(-1.31f, 0f, -2.24f, -0.93f)
            reflectiveQuadTo(4.5f, 7.65f)
            reflectiveQuadTo(5.43f, 5.42f)
            reflectiveQuadTo(7.66f, 4.49f)
            reflectiveQuadTo(9.9f, 5.42f)
            reflectiveQuadToRelative(0.93f, 2.24f)
            reflectiveQuadTo(9.9f, 9.89f)
            reflectiveQuadTo(7.66f, 10.82f)
            close()
            moveToRelative(-0f, -1.5f)
            quadToRelative(0.69f, 0f, 1.18f, -0.49f)
            reflectiveQuadTo(9.33f, 7.65f)
            reflectiveQuadTo(8.84f, 6.48f)
            reflectiveQuadTo(7.66f, 5.99f)
            reflectiveQuadTo(6.49f, 6.48f)
            reflectiveQuadTo(6f, 7.65f)
            reflectiveQuadTo(6.49f, 8.83f)
            reflectiveQuadTo(7.66f, 9.32f)
            close()
            moveTo(16.35f, 19.5f)
            quadToRelative(-1.31f, 0f, -2.24f, -0.93f)
            reflectiveQuadTo(13.18f, 16.34f)
            reflectiveQuadTo(14.11f, 14.1f)
            reflectiveQuadToRelative(2.24f, -0.93f)
            reflectiveQuadToRelative(2.24f, 0.93f)
            reflectiveQuadToRelative(0.93f, 2.24f)
            reflectiveQuadToRelative(-0.93f, 2.24f)
            reflectiveQuadTo(16.35f, 19.5f)
            close()
            moveToRelative(1.18f, -1.98f)
            quadToRelative(0.49f, -0.49f, 0.49f, -1.18f)
            reflectiveQuadTo(17.52f, 15.16f)
            reflectiveQuadTo(16.35f, 14.67f)
            reflectiveQuadToRelative(-1.18f, 0.49f)
            reflectiveQuadToRelative(-0.49f, 1.18f)
            reflectiveQuadToRelative(0.49f, 1.18f)
            reflectiveQuadTo(16.35f, 18f)
            reflectiveQuadToRelative(1.18f, -0.49f)
            close()
            moveTo(4.92f, 18.35f)
            quadToRelative(0f, -0.32f, 0.21f, -0.52f)
            lineTo(17.85f, 5.1f)
            quadTo(18.06f, 4.9f, 18.37f, 4.9f)
            reflectiveQuadToRelative(0.52f, 0.21f)
            reflectiveQuadToRelative(0.21f, 0.52f)
            reflectiveQuadTo(18.89f, 6.16f)
            lineTo(6.16f, 18.89f)
            quadToRelative(-0.21f, 0.21f, -0.52f, 0.2f)
            reflectiveQuadTo(5.12f, 18.88f)
            reflectiveQuadTo(4.92f, 18.35f)
            close()
          }
        }
        .build()
    return _percent!!
  }

private var _percent: ImageVector? = null
