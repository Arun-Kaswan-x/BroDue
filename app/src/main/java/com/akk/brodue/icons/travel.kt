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
public val travel: ImageVector
  get() {
    if (_travel != null) {
      return _travel!!
    }
    _travel =
      ImageVector.Builder(
          name = "travel",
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
            moveTo(11.17f, 10.39f)
            lineTo(4.84f, 7.68f)
            quadTo(4.34f, 7.46f, 4.23f, 6.95f)
            reflectiveQuadTo(4.52f, 6.04f)
            lineTo(4.84f, 5.71f)
            quadTo(5.01f, 5.54f, 5.25f, 5.46f)
            reflectiveQuadTo(5.73f, 5.43f)
            lineToRelative(8.86f, 1.55f)
            lineTo(17.71f, 3.84f)
            quadToRelative(0.5f, -0.5f, 1.22f, -0.5f)
            reflectiveQuadToRelative(1.22f, 0.5f)
            reflectiveQuadToRelative(0.5f, 1.22f)
            reflectiveQuadToRelative(-0.5f, 1.22f)
            lineTo(17.02f, 9.41f)
            lineToRelative(1.54f, 8.84f)
            quadToRelative(0.04f, 0.25f, -0.03f, 0.49f)
            reflectiveQuadToRelative(-0.24f, 0.41f)
            lineToRelative(-0.33f, 0.31f)
            quadToRelative(-0.39f, 0.39f, -0.91f, 0.29f)
            reflectiveQuadTo(16.3f, 19.16f)
            lineTo(13.61f, 12.82f)
            lineTo(10.8f, 15.62f)
            lineToRelative(0.54f, 3.11f)
            quadToRelative(0.04f, 0.2f, -0.02f, 0.39f)
            reflectiveQuadToRelative(-0.2f, 0.34f)
            lineToRelative(-0.35f, 0.34f)
            quadToRelative(-0.29f, 0.29f, -0.7f, 0.23f)
            reflectiveQuadTo(9.47f, 19.59f)
            lineTo(7.7f, 16.3f)
            lineTo(4.41f, 14.53f)
            quadTo(4.05f, 14.33f, 3.98f, 13.92f)
            reflectiveQuadToRelative(0.23f, -0.7f)
            lineTo(4.55f, 12.88f)
            quadTo(4.69f, 12.73f, 4.88f, 12.67f)
            reflectiveQuadTo(5.28f, 12.65f)
            lineToRelative(3.09f, 0.53f)
            lineToRelative(2.8f, -2.79f)
            close()
          }
        }
        .build()
    return _travel!!
  }

private var _travel: ImageVector? = null
