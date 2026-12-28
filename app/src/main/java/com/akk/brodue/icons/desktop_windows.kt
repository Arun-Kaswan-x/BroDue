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
public val desktop_windows: ImageVector
  get() {
    if (_desktop_windows != null) {
      return _desktop_windows!!
    }
    _desktop_windows =
      ImageVector.Builder(
          name = "desktop_windows",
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
            moveTo(10.5f, 19f)
            verticalLineTo(17f)
            horizontalLineTo(4.31f)
            quadTo(3.55f, 17f, 3.03f, 16.48f)
            reflectiveQuadTo(2.5f, 15.19f)
            verticalLineTo(5.31f)
            quadTo(2.5f, 4.55f, 3.03f, 4.03f)
            reflectiveQuadTo(4.31f, 3.5f)
            horizontalLineTo(19.69f)
            quadToRelative(0.76f, 0f, 1.28f, 0.52f)
            reflectiveQuadTo(21.5f, 5.31f)
            verticalLineToRelative(9.88f)
            quadToRelative(0f, 0.76f, -0.52f, 1.28f)
            reflectiveQuadTo(19.69f, 17f)
            horizontalLineTo(13.5f)
            verticalLineToRelative(2f)
            horizontalLineToRelative(1.25f)
            quadToRelative(0.32f, 0f, 0.53f, 0.22f)
            reflectiveQuadToRelative(0.22f, 0.53f)
            reflectiveQuadToRelative(-0.22f, 0.53f)
            reflectiveQuadTo(14.75f, 20.5f)
            horizontalLineTo(9.25f)
            quadToRelative(-0.32f, 0f, -0.53f, -0.22f)
            reflectiveQuadTo(8.5f, 19.75f)
            reflectiveQuadTo(8.72f, 19.22f)
            reflectiveQuadTo(9.25f, 19f)
            horizontalLineTo(10.5f)
            close()
            moveTo(4.31f, 15.5f)
            horizontalLineTo(19.69f)
            quadToRelative(0.12f, 0f, 0.21f, -0.1f)
            reflectiveQuadTo(20f, 15.19f)
            verticalLineTo(5.31f)
            quadTo(20f, 5.19f, 19.9f, 5.1f)
            reflectiveQuadTo(19.69f, 5f)
            horizontalLineTo(4.31f)
            quadTo(4.19f, 5f, 4.1f, 5.1f)
            reflectiveQuadTo(4f, 5.31f)
            verticalLineToRelative(9.88f)
            quadToRelative(0f, 0.12f, 0.1f, 0.21f)
            reflectiveQuadToRelative(0.21f, 0.1f)
            close()
            moveTo(4f, 15.5f)
            quadToRelative(0f, 0f, 0f, -0.1f)
            reflectiveQuadTo(4f, 15.19f)
            verticalLineTo(5.31f)
            quadTo(4f, 5.19f, 4f, 5.1f)
            reflectiveQuadTo(4f, 5f)
            quadTo(4f, 5f, 4f, 5.1f)
            reflectiveQuadTo(4f, 5.31f)
            verticalLineToRelative(9.88f)
            quadToRelative(0f, 0.12f, 0f, 0.21f)
            reflectiveQuadToRelative(0f, 0.1f)
            close()
          }
        }
        .build()
    return _desktop_windows!!
  }

private var _desktop_windows: ImageVector? = null
