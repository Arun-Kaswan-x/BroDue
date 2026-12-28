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
public val laptop_mac: ImageVector
  get() {
    if (_laptop_mac != null) {
      return _laptop_mac!!
    }
    _laptop_mac =
      ImageVector.Builder(
          name = "laptop_mac",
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
            moveTo(2.13f, 19.63f)
            quadToRelative(-0.67f, 0f, -1.15f, -0.48f)
            reflectiveQuadTo(0.5f, 18f)
            horizontalLineTo(4.31f)
            quadTo(3.55f, 18f, 3.03f, 17.48f)
            reflectiveQuadTo(2.5f, 16.19f)
            verticalLineTo(5.31f)
            quadTo(2.5f, 4.55f, 3.03f, 4.03f)
            reflectiveQuadTo(4.31f, 3.5f)
            horizontalLineTo(19.69f)
            quadToRelative(0.76f, 0f, 1.28f, 0.52f)
            reflectiveQuadTo(21.5f, 5.31f)
            verticalLineTo(16.19f)
            quadToRelative(0f, 0.76f, -0.52f, 1.28f)
            reflectiveQuadTo(19.69f, 18f)
            horizontalLineTo(23.5f)
            quadToRelative(0f, 0.67f, -0.48f, 1.15f)
            reflectiveQuadToRelative(-1.15f, 0.48f)
            horizontalLineTo(2.13f)
            close()
            moveTo(12.57f, 18.65f)
            quadToRelative(0.23f, -0.23f, 0.23f, -0.57f)
            reflectiveQuadTo(12.57f, 17.5f)
            reflectiveQuadTo(12f, 17.27f)
            reflectiveQuadTo(11.43f, 17.5f)
            reflectiveQuadToRelative(-0.23f, 0.57f)
            reflectiveQuadToRelative(0.23f, 0.57f)
            reflectiveQuadTo(12f, 18.88f)
            reflectiveQuadToRelative(0.57f, -0.23f)
            close()
            moveTo(4.31f, 16.5f)
            horizontalLineTo(19.69f)
            quadToRelative(0.12f, 0f, 0.21f, -0.1f)
            reflectiveQuadTo(20f, 16.19f)
            verticalLineTo(5.31f)
            quadTo(20f, 5.19f, 19.9f, 5.1f)
            reflectiveQuadTo(19.69f, 5f)
            horizontalLineTo(4.31f)
            quadTo(4.19f, 5f, 4.1f, 5.1f)
            reflectiveQuadTo(4f, 5.31f)
            verticalLineTo(16.19f)
            quadToRelative(0f, 0.12f, 0.1f, 0.21f)
            reflectiveQuadToRelative(0.21f, 0.1f)
            close()
            moveTo(4f, 16.5f)
            quadToRelative(0f, 0f, 0f, -0.1f)
            reflectiveQuadTo(4f, 16.19f)
            verticalLineTo(5.31f)
            quadTo(4f, 5.19f, 4f, 5.1f)
            reflectiveQuadTo(4f, 5f)
            quadTo(4f, 5f, 4f, 5.1f)
            reflectiveQuadTo(4f, 5.31f)
            verticalLineTo(16.19f)
            quadToRelative(0f, 0.12f, 0f, 0.21f)
            reflectiveQuadToRelative(0f, 0.1f)
            close()
          }
        }
        .build()
    return _laptop_mac!!
  }

private var _laptop_mac: ImageVector? = null
