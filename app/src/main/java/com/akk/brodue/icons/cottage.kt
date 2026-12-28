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
public val cottage: ImageVector
  get() {
    if (_cottage != null) {
      return _cottage!!
    }
    _cottage =
      ImageVector.Builder(
          name = "cottage",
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
            moveTo(4.5f, 18.69f)
            verticalLineTo(11.24f)
            lineTo(3.23f, 12.23f)
            quadTo(2.97f, 12.42f, 2.67f, 12.38f)
            reflectiveQuadTo(2.19f, 12.07f)
            reflectiveQuadTo(2.03f, 11.52f)
            reflectiveQuadTo(2.31f, 11.03f)
            lineTo(4.5f, 9.35f)
            verticalLineTo(7.23f)
            quadTo(4.5f, 6.91f, 4.72f, 6.7f)
            reflectiveQuadTo(5.25f, 6.48f)
            reflectiveQuadTo(5.78f, 6.7f)
            reflectiveQuadTo(6f, 7.23f)
            verticalLineTo(8.2f)
            lineTo(10.9f, 4.46f)
            quadTo(11.4f, 4.09f, 12f, 4.09f)
            reflectiveQuadToRelative(1.1f, 0.38f)
            lineToRelative(8.59f, 6.57f)
            quadToRelative(0.25f, 0.19f, 0.28f, 0.49f)
            reflectiveQuadToRelative(-0.16f, 0.56f)
            quadToRelative(-0.19f, 0.25f, -0.49f, 0.29f)
            reflectiveQuadTo(20.78f, 12.21f)
            lineTo(19.5f, 11.24f)
            verticalLineToRelative(7.45f)
            quadToRelative(0f, 0.75f, -0.53f, 1.28f)
            reflectiveQuadTo(17.69f, 20.5f)
            horizontalLineTo(6.31f)
            quadToRelative(-0.75f, 0f, -1.28f, -0.53f)
            reflectiveQuadTo(4.5f, 18.69f)
            close()
            moveTo(6.31f, 19f)
            horizontalLineToRelative(4.5f)
            verticalLineTo(15.81f)
            quadToRelative(0f, -0.5f, 0.35f, -0.85f)
            reflectiveQuadTo(12f, 14.62f)
            reflectiveQuadToRelative(0.85f, 0.35f)
            reflectiveQuadToRelative(0.35f, 0.85f)
            verticalLineTo(19f)
            horizontalLineToRelative(4.5f)
            quadToRelative(0.13f, 0f, 0.22f, -0.09f)
            reflectiveQuadTo(18f, 18.69f)
            verticalLineTo(10.1f)
            lineTo(12.18f, 5.67f)
            quadTo(12.11f, 5.6f, 12f, 5.6f)
            reflectiveQuadTo(11.82f, 5.67f)
            lineTo(6f, 10.1f)
            verticalLineToRelative(8.59f)
            quadToRelative(0f, 0.13f, 0.09f, 0.22f)
            reflectiveQuadTo(6.31f, 19f)
            close()
            moveToRelative(0f, 0f)
            horizontalLineToRelative(4.5f)
            horizontalLineToRelative(2.38f)
            horizontalLineToRelative(4.5f)
            quadToRelative(0.13f, 0f, 0.22f, 0f)
            reflectiveQuadTo(18f, 19f)
            horizontalLineTo(12.18f)
            quadTo(12.11f, 19f, 12f, 19f)
            reflectiveQuadToRelative(-0.18f, 0f)
            horizontalLineTo(6f)
            quadToRelative(0f, 0f, 0.09f, 0f)
            reflectiveQuadToRelative(0.22f, 0f)
            close()
            moveTo(5.43f, 5.38f)
            quadToRelative(-0.4f, 0f, -0.63f, -0.33f)
            reflectiveQuadTo(4.74f, 4.37f)
            quadTo(5.04f, 3.64f, 5.68f, 3.22f)
            reflectiveQuadTo(7.12f, 2.79f)
            quadToRelative(0.34f, 0f, 0.64f, -0.19f)
            reflectiveQuadTo(8.16f, 2.1f)
            quadTo(8.25f, 1.91f, 8.42f, 1.8f)
            reflectiveQuadTo(8.8f, 1.69f)
            quadToRelative(0.41f, 0f, 0.64f, 0.34f)
            reflectiveQuadToRelative(0.05f, 0.7f)
            quadTo(9.18f, 3.44f, 8.54f, 3.87f)
            reflectiveQuadTo(7.12f, 4.29f)
            quadToRelative(-0.34f, 0f, -0.64f, 0.16f)
            reflectiveQuadToRelative(-0.4f, 0.5f)
            quadTo(5.98f, 5.14f, 5.81f, 5.26f)
            reflectiveQuadTo(5.43f, 5.38f)
            close()
          }
        }
        .build()
    return _cottage!!
  }

private var _cottage: ImageVector? = null
