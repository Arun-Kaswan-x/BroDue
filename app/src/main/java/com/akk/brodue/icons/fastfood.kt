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
public val fastfood: ImageVector
  get() {
    if (_fastfood != null) {
      return _fastfood!!
    }
    _fastfood =
      ImageVector.Builder(
          name = "fastfood",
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
            moveTo(13.85f, 13.69f)
            quadTo(13.12f, 12.45f, 11.71f, 12.01f)
            reflectiveQuadTo(8.78f, 11.58f)
            reflectiveQuadTo(5.85f, 12.01f)
            reflectiveQuadTo(3.7f, 13.69f)
            horizontalLineTo(13.85f)
            close()
            moveTo(8.78f, 10.08f)
            quadToRelative(1f, 0f, 2.1f, 0.22f)
            reflectiveQuadTo(12.95f, 11f)
            reflectiveQuadToRelative(1.68f, 1.25f)
            reflectiveQuadToRelative(0.96f, 1.85f)
            quadToRelative(0.1f, 0.42f, -0.18f, 0.76f)
            reflectiveQuadToRelative(-0.71f, 0.33f)
            horizontalLineTo(2.85f)
            quadToRelative(-0.43f, 0f, -0.71f, -0.33f)
            reflectiveQuadTo(1.97f, 14.1f)
            quadTo(2.21f, 13.01f, 2.93f, 12.25f)
            reflectiveQuadTo(4.63f, 11f)
            reflectiveQuadTo(6.69f, 10.3f)
            reflectiveQuadTo(8.78f, 10.08f)
            close()
            moveTo(2.47f, 18.85f)
            quadToRelative(-0.32f, 0f, -0.53f, -0.22f)
            reflectiveQuadTo(1.72f, 18.1f)
            reflectiveQuadTo(1.94f, 17.56f)
            reflectiveQuadTo(2.47f, 17.35f)
            horizontalLineTo(15.09f)
            quadToRelative(0.32f, 0f, 0.53f, 0.22f)
            reflectiveQuadToRelative(0.22f, 0.53f)
            reflectiveQuadToRelative(-0.22f, 0.53f)
            reflectiveQuadToRelative(-0.53f, 0.22f)
            horizontalLineTo(2.47f)
            close()
            moveTo(19.34f, 22.5f)
            horizontalLineTo(18.59f)
            quadToRelative(-0.32f, 0f, -0.53f, -0.22f)
            reflectiveQuadTo(17.84f, 21.75f)
            reflectiveQuadToRelative(0.22f, -0.53f)
            reflectiveQuadTo(18.59f, 21f)
            horizontalLineToRelative(0.65f)
            lineTo(20.64f, 7.19f)
            horizontalLineTo(12.07f)
            quadToRelative(-0.32f, 0f, -0.53f, -0.22f)
            reflectiveQuadTo(11.33f, 6.44f)
            reflectiveQuadTo(11.54f, 5.91f)
            reflectiveQuadTo(12.07f, 5.69f)
            horizontalLineToRelative(3.9f)
            verticalLineTo(2.44f)
            quadToRelative(0f, -0.32f, 0.22f, -0.53f)
            reflectiveQuadTo(16.72f, 1.69f)
            reflectiveQuadToRelative(0.53f, 0.22f)
            reflectiveQuadToRelative(0.22f, 0.53f)
            verticalLineTo(5.69f)
            horizontalLineToRelative(3.81f)
            quadToRelative(0.41f, 0f, 0.68f, 0.29f)
            reflectiveQuadToRelative(0.22f, 0.7f)
            lineTo(20.71f, 21.32f)
            quadToRelative(-0.07f, 0.52f, -0.45f, 0.85f)
            reflectiveQuadTo(19.34f, 22.5f)
            close()
            moveTo(17.84f, 21f)
            horizontalLineToRelative(1.4f)
            horizontalLineToRelative(-1.4f)
            close()
            moveTo(2.47f, 22.5f)
            quadToRelative(-0.32f, 0f, -0.53f, -0.22f)
            reflectiveQuadTo(1.72f, 21.75f)
            reflectiveQuadTo(1.94f, 21.22f)
            reflectiveQuadTo(2.47f, 21f)
            horizontalLineTo(15.09f)
            quadToRelative(0.32f, 0f, 0.53f, 0.22f)
            reflectiveQuadToRelative(0.22f, 0.53f)
            reflectiveQuadToRelative(-0.22f, 0.53f)
            reflectiveQuadTo(15.09f, 22.5f)
            horizontalLineTo(2.47f)
            close()
            moveTo(8.78f, 13.69f)
            close()
          }
        }
        .build()
    return _fastfood!!
  }

private var _fastfood: ImageVector? = null
