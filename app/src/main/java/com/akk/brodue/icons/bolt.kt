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
public val bolt: ImageVector
  get() {
    if (_bolt != null) {
      return _bolt!!
    }
    _bolt =
      ImageVector.Builder(
          name = "bolt",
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
            moveTo(10.55f, 18.2f)
            lineTo(15.73f, 12f)
            horizontalLineToRelative(-4f)
            lineTo(12.45f, 6.32f)
            lineTo(7.83f, 13f)
            horizontalLineTo(11.3f)
            lineToRelative(-0.75f, 5.2f)
            close()
            moveTo(9.58f, 14.5f)
            horizontalLineTo(6.53f)
            quadToRelative(-0.5f, 0f, -0.74f, -0.45f)
            reflectiveQuadTo(5.85f, 13.19f)
            lineTo(12.41f, 3.74f)
            quadToRelative(0.2f, -0.28f, 0.52f, -0.39f)
            reflectiveQuadToRelative(0.65f, 0.02f)
            reflectiveQuadToRelative(0.5f, 0.41f)
            reflectiveQuadToRelative(0.12f, 0.63f)
            lineTo(13.43f, 10.5f)
            horizontalLineToRelative(3.73f)
            quadToRelative(0.53f, 0f, 0.75f, 0.48f)
            reflectiveQuadToRelative(-0.13f, 0.89f)
            lineToRelative(-7.24f, 8.68f)
            quadToRelative(-0.22f, 0.26f, -0.53f, 0.33f)
            reflectiveQuadTo(9.4f, 20.82f)
            reflectiveQuadTo(8.94f, 20.4f)
            reflectiveQuadTo(8.82f, 19.78f)
            lineTo(9.58f, 14.5f)
            close()
            moveToRelative(2.2f, -2.25f)
            close()
          }
        }
        .build()
    return _bolt!!
  }

private var _bolt: ImageVector? = null
