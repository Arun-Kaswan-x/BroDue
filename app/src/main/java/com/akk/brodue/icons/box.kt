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
public val box: ImageVector
  get() {
    if (_box != null) {
      return _box!!
    }
    _box =
      ImageVector.Builder(
          name = "box",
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
            moveTo(5f, 7.9f)
            verticalLineTo(18.69f)
            quadToRelative(0f, 0.13f, 0.09f, 0.22f)
            reflectiveQuadTo(5.31f, 19f)
            horizontalLineTo(18.69f)
            quadToRelative(0.13f, 0f, 0.22f, -0.09f)
            reflectiveQuadTo(19f, 18.69f)
            verticalLineTo(7.9f)
            horizontalLineTo(15.5f)
            verticalLineToRelative(5.92f)
            quadToRelative(0f, 0.52f, -0.43f, 0.78f)
            reflectiveQuadToRelative(-0.88f, 0.03f)
            lineTo(12f, 13.55f)
            lineTo(9.81f, 14.64f)
            quadTo(9.35f, 14.87f, 8.93f, 14.61f)
            reflectiveQuadTo(8.5f, 13.83f)
            verticalLineTo(7.9f)
            horizontalLineTo(5f)
            close()
            moveTo(5.31f, 20.5f)
            quadToRelative(-0.75f, 0f, -1.28f, -0.53f)
            reflectiveQuadTo(3.5f, 18.69f)
            verticalLineTo(7.01f)
            quadTo(3.5f, 6.68f, 3.6f, 6.39f)
            reflectiveQuadTo(3.91f, 5.86f)
            lineToRelative(1.4f, -1.7f)
            quadTo(5.56f, 3.84f, 5.93f, 3.67f)
            reflectiveQuadTo(6.71f, 3.5f)
            horizontalLineTo(17.27f)
            quadToRelative(0.41f, 0f, 0.79f, 0.17f)
            reflectiveQuadToRelative(0.62f, 0.49f)
            lineToRelative(1.41f, 1.72f)
            quadToRelative(0.21f, 0.25f, 0.31f, 0.54f)
            reflectiveQuadToRelative(0.1f, 0.62f)
            verticalLineTo(18.69f)
            quadToRelative(0f, 0.75f, -0.53f, 1.28f)
            reflectiveQuadTo(18.69f, 20.5f)
            horizontalLineTo(5.31f)
            close()
            moveTo(5.39f, 6.4f)
            horizontalLineTo(18.6f)
            lineTo(17.51f, 5.11f)
            quadTo(17.46f, 5.06f, 17.4f, 5.03f)
            reflectiveQuadTo(17.27f, 5f)
            horizontalLineTo(6.72f)
            quadTo(6.65f, 5f, 6.59f, 5.03f)
            reflectiveQuadTo(6.48f, 5.11f)
            lineTo(5.39f, 6.4f)
            close()
            moveTo(10f, 7.9f)
            verticalLineToRelative(4.95f)
            lineToRelative(2f, -1f)
            lineToRelative(2f, 1f)
            verticalLineTo(7.9f)
            horizontalLineTo(10f)
            close()
            moveToRelative(-5f, 0f)
            horizontalLineTo(8.5f)
            quadToRelative(0f, 0f, 0.43f, 0f)
            reflectiveQuadToRelative(0.88f, 0f)
            horizontalLineTo(12f)
            horizontalLineToRelative(2.19f)
            quadToRelative(0.45f, 0f, 0.88f, 0f)
            reflectiveQuadToRelative(0.43f, 0f)
            horizontalLineTo(19f)
            quadToRelative(0f, 0f, -0.09f, 0f)
            reflectiveQuadToRelative(-0.22f, 0f)
            horizontalLineTo(5.31f)
            quadToRelative(-0.13f, 0f, -0.22f, 0f)
            reflectiveQuadTo(5f, 7.9f)
            close()
          }
        }
        .build()
    return _box!!
  }

private var _box: ImageVector? = null
