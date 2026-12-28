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
public val restaurant: ImageVector
  get() {
    if (_restaurant != null) {
      return _restaurant!!
    }
    _restaurant =
      ImageVector.Builder(
          name = "restaurant",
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
            moveTo(7.25f, 9.12f)
            verticalLineTo(3f)
            quadToRelative(0f, -0.32f, 0.22f, -0.53f)
            reflectiveQuadTo(8f, 2.25f)
            reflectiveQuadTo(8.53f, 2.47f)
            reflectiveQuadTo(8.75f, 3f)
            verticalLineTo(9.12f)
            horizontalLineToRelative(1.38f)
            verticalLineTo(3f)
            quadToRelative(0f, -0.32f, 0.22f, -0.53f)
            reflectiveQuadTo(10.88f, 2.25f)
            reflectiveQuadToRelative(0.53f, 0.22f)
            reflectiveQuadTo(11.63f, 3f)
            verticalLineTo(9.12f)
            quadToRelative(0f, 1.34f, -0.83f, 2.31f)
            reflectiveQuadTo(8.75f, 12.66f)
            verticalLineTo(21f)
            quadToRelative(0f, 0.32f, -0.22f, 0.53f)
            reflectiveQuadTo(8f, 21.75f)
            reflectiveQuadTo(7.47f, 21.53f)
            reflectiveQuadTo(7.25f, 21f)
            verticalLineTo(12.66f)
            quadTo(6.03f, 12.39f, 5.2f, 11.43f)
            reflectiveQuadTo(4.37f, 9.12f)
            verticalLineTo(3f)
            quadToRelative(0f, -0.32f, 0.22f, -0.53f)
            reflectiveQuadTo(5.12f, 2.25f)
            reflectiveQuadTo(5.65f, 2.47f)
            reflectiveQuadTo(5.87f, 3f)
            verticalLineTo(9.12f)
            horizontalLineTo(7.25f)
            close()
            moveToRelative(9.62f, 4.63f)
            horizontalLineTo(15.04f)
            quadToRelative(-0.39f, 0f, -0.65f, -0.26f)
            reflectiveQuadTo(14.13f, 12.85f)
            verticalLineTo(7f)
            quadToRelative(0f, -1.88f, 1.09f, -3.32f)
            reflectiveQuadTo(17.44f, 2.25f)
            quadToRelative(0.42f, 0f, 0.67f, 0.3f)
            reflectiveQuadToRelative(0.25f, 0.76f)
            verticalLineTo(21f)
            quadToRelative(0f, 0.32f, -0.22f, 0.53f)
            reflectiveQuadToRelative(-0.53f, 0.22f)
            reflectiveQuadTo(17.08f, 21.53f)
            reflectiveQuadTo(16.87f, 21f)
            verticalLineTo(13.75f)
            close()
          }
        }
        .build()
    return _restaurant!!
  }

private var _restaurant: ImageVector? = null
