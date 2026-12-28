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
public val warning: ImageVector
  get() {
    if (_warning != null) {
      return _warning!!
    }
    _warning =
      ImageVector.Builder(
          name = "warning",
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
            moveTo(3.43f, 20.5f)
            quadToRelative(-0.25f, 0f, -0.46f, -0.12f)
            reflectiveQuadTo(2.65f, 20.05f)
            quadTo(2.54f, 19.85f, 2.53f, 19.61f)
            reflectiveQuadTo(2.65f, 19.14f)
            lineTo(11.21f, 4.36f)
            quadTo(11.35f, 4.13f, 11.56f, 4.01f)
            reflectiveQuadTo(12f, 3.9f)
            reflectiveQuadToRelative(0.44f, 0.11f)
            reflectiveQuadToRelative(0.35f, 0.34f)
            lineToRelative(8.56f, 14.79f)
            quadToRelative(0.14f, 0.23f, 0.13f, 0.46f)
            reflectiveQuadToRelative(-0.13f, 0.44f)
            reflectiveQuadToRelative(-0.32f, 0.33f)
            reflectiveQuadTo(20.57f, 20.5f)
            horizontalLineTo(3.43f)
            close()
            moveTo(4.45f, 19f)
            horizontalLineToRelative(15.1f)
            lineTo(12f, 6f)
            lineTo(4.45f, 19f)
            close()
            moveToRelative(8.12f, -1.43f)
            quadTo(12.81f, 17.34f, 12.81f, 17f)
            reflectiveQuadTo(12.57f, 16.43f)
            reflectiveQuadTo(12f, 16.19f)
            reflectiveQuadToRelative(-0.57f, 0.23f)
            reflectiveQuadTo(11.19f, 17f)
            reflectiveQuadToRelative(0.23f, 0.57f)
            reflectiveQuadTo(12f, 17.81f)
            reflectiveQuadToRelative(0.57f, -0.23f)
            close()
            moveToRelative(-0.04f, -2.6f)
            quadToRelative(0.22f, -0.22f, 0.22f, -0.53f)
            verticalLineToRelative(-3.5f)
            quadToRelative(0f, -0.32f, -0.22f, -0.53f)
            reflectiveQuadTo(12f, 10.19f)
            reflectiveQuadToRelative(-0.53f, 0.22f)
            reflectiveQuadToRelative(-0.22f, 0.53f)
            verticalLineToRelative(3.5f)
            quadToRelative(0f, 0.32f, 0.22f, 0.53f)
            reflectiveQuadTo(12f, 15.19f)
            reflectiveQuadToRelative(0.53f, -0.22f)
            close()
            moveTo(12f, 12.5f)
            close()
          }
        }
        .build()
    return _warning!!
  }

private var _warning: ImageVector? = null
