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
public val motorcycle: ImageVector
  get() {
    if (_motorcycle != null) {
      return _motorcycle!!
    }
    _motorcycle =
      ImageVector.Builder(
          name = "motorcycle",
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
            moveTo(10.62f, 11f)
            horizontalLineTo(9.66f)
            quadToRelative(-0.1f, 0f, -0.41f, 0f)
            reflectiveQuadToRelative(-0.8f, 0f)
            horizontalLineToRelative(4.42f)
            horizontalLineTo(10.62f)
            close()
            moveTo(5.19f, 18.5f)
            quadToRelative(-1.87f, 0f, -3.19f, -1.31f)
            reflectiveQuadTo(0.69f, 14f)
            reflectiveQuadTo(2.01f, 10.81f)
            reflectiveQuadTo(5.19f, 9.5f)
            horizontalLineTo(16.91f)
            lineTo(14.49f, 7.09f)
            quadTo(14.45f, 7.04f, 14.39f, 7.02f)
            reflectiveQuadTo(14.28f, 7f)
            horizontalLineTo(11.94f)
            quadTo(11.62f, 7f, 11.41f, 6.78f)
            reflectiveQuadTo(11.19f, 6.25f)
            reflectiveQuadTo(11.41f, 5.72f)
            reflectiveQuadTo(11.94f, 5.5f)
            horizontalLineToRelative(2.32f)
            quadToRelative(0.36f, 0f, 0.7f, 0.14f)
            reflectiveQuadToRelative(0.58f, 0.39f)
            lineToRelative(3.5f, 3.5f)
            quadToRelative(1.81f, 0.07f, 3.03f, 1.37f)
            reflectiveQuadTo(23.31f, 14f)
            quadToRelative(0f, 1.87f, -1.31f, 3.19f)
            reflectiveQuadTo(18.81f, 18.5f)
            reflectiveQuadTo(15.62f, 17.19f)
            reflectiveQuadTo(14.31f, 14f)
            quadToRelative(0f, -0.61f, 0.21f, -1.18f)
            reflectiveQuadToRelative(0.57f, -1.05f)
            horizontalLineTo(14.24f)
            lineToRelative(-2.71f, 2.71f)
            quadToRelative(-0.14f, 0.14f, -0.3f, 0.21f)
            reflectiveQuadToRelative(-0.34f, 0.07f)
            horizontalLineTo(9.61f)
            quadToRelative(-0.25f, 1.62f, -1.5f, 2.69f)
            reflectiveQuadTo(5.19f, 18.5f)
            close()
            moveTo(18.81f, 17f)
            quadToRelative(1.25f, 0f, 2.13f, -0.88f)
            reflectiveQuadTo(21.81f, 14f)
            reflectiveQuadTo(20.93f, 11.88f)
            reflectiveQuadTo(18.81f, 11f)
            reflectiveQuadToRelative(-2.13f, 0.88f)
            reflectiveQuadTo(15.81f, 14f)
            reflectiveQuadToRelative(0.88f, 2.13f)
            reflectiveQuadTo(18.81f, 17f)
            close()
            moveTo(5.19f, 17f)
            quadToRelative(1.03f, 0f, 1.82f, -0.63f)
            reflectiveQuadTo(8.07f, 14.75f)
            horizontalLineTo(5.94f)
            quadToRelative(-0.32f, 0f, -0.53f, -0.22f)
            reflectiveQuadTo(5.19f, 14f)
            reflectiveQuadTo(5.41f, 13.47f)
            reflectiveQuadTo(5.94f, 13.25f)
            horizontalLineTo(8.07f)
            quadTo(7.81f, 12.26f, 7.02f, 11.63f)
            reflectiveQuadTo(5.19f, 11f)
            quadTo(3.94f, 11f, 3.07f, 11.88f)
            reflectiveQuadTo(2.19f, 14f)
            reflectiveQuadToRelative(0.88f, 2.13f)
            reflectiveQuadTo(5.19f, 17f)
            close()
            moveTo(9.66f, 13.25f)
            horizontalLineToRelative(0.96f)
            lineTo(12.87f, 11f)
            horizontalLineTo(8.45f)
            quadToRelative(0.49f, 0.43f, 0.8f, 1.01f)
            reflectiveQuadToRelative(0.41f, 1.24f)
            close()
          }
        }
        .build()
    return _motorcycle!!
  }

private var _motorcycle: ImageVector? = null
