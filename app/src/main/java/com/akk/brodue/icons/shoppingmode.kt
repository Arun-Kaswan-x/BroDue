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
public val shoppingmode: ImageVector
  get() {
    if (_shoppingmode != null) {
      return _shoppingmode!!
    }
    _shoppingmode =
      ImageVector.Builder(
          name = "shoppingmode",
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
            moveTo(11.08f, 21.5f)
            quadToRelative(-0.34f, 0f, -0.68f, -0.14f)
            reflectiveQuadTo(9.78f, 20.96f)
            lineTo(3.03f, 14.2f)
            quadTo(2.75f, 13.93f, 2.63f, 13.6f)
            reflectiveQuadTo(2.5f, 12.92f)
            reflectiveQuadTo(2.63f, 12.24f)
            reflectiveQuadToRelative(0.4f, -0.61f)
            lineTo(11.6f, 3.04f)
            quadToRelative(0.25f, -0.25f, 0.59f, -0.4f)
            reflectiveQuadTo(12.89f, 2.5f)
            horizontalLineToRelative(6.78f)
            quadToRelative(0.76f, 0f, 1.29f, 0.53f)
            reflectiveQuadToRelative(0.53f, 1.28f)
            verticalLineTo(11.1f)
            quadToRelative(0f, 0.37f, -0.14f, 0.7f)
            reflectiveQuadToRelative(-0.39f, 0.58f)
            lineToRelative(-8.59f, 8.58f)
            quadToRelative(-0.27f, 0.27f, -0.61f, 0.41f)
            reflectiveQuadTo(11.08f, 21.5f)
            close()
            moveTo(10.85f, 19.9f)
            quadToRelative(0.1f, 0.1f, 0.23f, 0.1f)
            reflectiveQuadTo(11.3f, 19.9f)
            lineTo(19.9f, 11.3f)
            quadToRelative(0.05f, -0.05f, 0.07f, -0.11f)
            reflectiveQuadToRelative(0.02f, -0.12f)
            verticalLineTo(4.32f)
            quadToRelative(0f, -0.13f, -0.09f, -0.22f)
            reflectiveQuadTo(19.67f, 4.01f)
            horizontalLineTo(12.78f)
            lineTo(4.1f, 12.7f)
            quadTo(4f, 12.79f, 4f, 12.92f)
            reflectiveQuadToRelative(0.1f, 0.23f)
            lineToRelative(6.76f, 6.76f)
            close()
            moveTo(17.46f, 7.78f)
            quadToRelative(0.52f, 0f, 0.89f, -0.36f)
            reflectiveQuadTo(18.72f, 6.53f)
            quadTo(18.72f, 6f, 18.35f, 5.64f)
            reflectiveQuadTo(17.46f, 5.27f)
            reflectiveQuadTo(16.57f, 5.64f)
            reflectiveQuadTo(16.21f, 6.52f)
            reflectiveQuadToRelative(0.36f, 0.89f)
            reflectiveQuadToRelative(0.89f, 0.37f)
            close()
            moveToRelative(-5.47f, 4.24f)
            close()
          }
        }
        .build()
    return _shoppingmode!!
  }

private var _shoppingmode: ImageVector? = null
