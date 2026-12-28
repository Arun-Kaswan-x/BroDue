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
public val grocery: ImageVector
  get() {
    if (_grocery != null) {
      return _grocery!!
    }
    _grocery =
      ImageVector.Builder(
          name = "grocery",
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
            moveTo(7.51f, 11.4f)
            close()
            moveTo(16f, 21.5f)
            quadToRelative(-2.29f, 0f, -3.89f, -1.61f)
            reflectiveQuadTo(10.5f, 16f)
            reflectiveQuadToRelative(1.61f, -3.89f)
            reflectiveQuadTo(16f, 10.5f)
            reflectiveQuadToRelative(3.89f, 1.61f)
            reflectiveQuadTo(21.5f, 16f)
            reflectiveQuadToRelative(-1.61f, 3.89f)
            reflectiveQuadTo(16f, 21.5f)
            close()
            moveTo(16f, 20f)
            quadToRelative(1.65f, 0f, 2.82f, -1.18f)
            reflectiveQuadTo(20f, 16f)
            reflectiveQuadTo(18.83f, 13.18f)
            reflectiveQuadTo(16f, 12f)
            reflectiveQuadToRelative(-2.82f, 1.17f)
            reflectiveQuadTo(12f, 16f)
            reflectiveQuadToRelative(1.18f, 2.82f)
            reflectiveQuadTo(16f, 20f)
            close()
            moveTo(4.31f, 19.5f)
            quadToRelative(-0.76f, 0f, -1.28f, -0.52f)
            reflectiveQuadTo(2.5f, 17.69f)
            verticalLineTo(10.46f)
            quadToRelative(0f, -0.2f, 0.06f, -0.43f)
            reflectiveQuadTo(2.69f, 9.6f)
            lineTo(4.8f, 4.81f)
            horizontalLineTo(4.33f)
            quadTo(3.95f, 4.81f, 3.72f, 4.57f)
            reflectiveQuadTo(3.48f, 3.96f)
            verticalLineTo(3.35f)
            quadToRelative(0f, -0.38f, 0.23f, -0.61f)
            reflectiveQuadTo(4.33f, 2.5f)
            horizontalLineToRelative(6.35f)
            quadToRelative(0.38f, 0f, 0.61f, 0.23f)
            reflectiveQuadToRelative(0.23f, 0.61f)
            verticalLineTo(3.96f)
            quadToRelative(0f, 0.38f, -0.23f, 0.61f)
            reflectiveQuadTo(10.67f, 4.81f)
            horizontalLineTo(10.2f)
            lineToRelative(2.07f, 4.72f)
            quadToRelative(-0.34f, 0.18f, -0.65f, 0.4f)
            reflectiveQuadToRelative(-0.6f, 0.49f)
            lineTo(8.58f, 4.81f)
            horizontalLineTo(6.42f)
            lineTo(4f, 10.37f)
            verticalLineToRelative(7.32f)
            quadToRelative(0f, 0.13f, 0.09f, 0.22f)
            reflectiveQuadTo(4.31f, 18f)
            horizontalLineTo(8.77f)
            quadToRelative(0.1f, 0.4f, 0.26f, 0.78f)
            reflectiveQuadTo(9.4f, 19.5f)
            horizontalLineTo(4.31f)
            close()
            moveTo(16f, 9.31f)
            quadTo(15.15f, 9.22f, 14.58f, 8.6f)
            reflectiveQuadTo(14f, 7.1f)
            reflectiveQuadTo(14.58f, 5.6f)
            reflectiveQuadTo(16f, 4.88f)
            verticalLineTo(9.31f)
            quadTo(16.09f, 8.46f, 16.71f, 7.88f)
            reflectiveQuadToRelative(1.5f, -0.58f)
            reflectiveQuadToRelative(1.5f, 0.58f)
            reflectiveQuadToRelative(0.71f, 1.42f)
            horizontalLineTo(16f)
            close()
            moveTo(16f, 16f)
            close()
          }
        }
        .build()
    return _grocery!!
  }

private var _grocery: ImageVector? = null
