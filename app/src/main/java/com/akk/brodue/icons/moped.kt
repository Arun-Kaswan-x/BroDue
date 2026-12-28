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
public val moped: ImageVector
  get() {
    if (_moped != null) {
      return _moped!!
    }
    _moped =
      ImageVector.Builder(
          name = "moped",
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
            moveTo(5.15f, 17.7f)
            quadTo(4.35f, 16.9f, 4.35f, 15.75f)
            horizontalLineTo(3.25f)
            quadToRelative(-0.38f, 0f, -0.64f, -0.26f)
            reflectiveQuadTo(2.35f, 14.85f)
            verticalLineTo(13f)
            quadToRelative(0f, -1.55f, 1.1f, -2.65f)
            reflectiveQuadTo(6.1f, 9.25f)
            horizontalLineTo(8.04f)
            quadToRelative(0.75f, 0f, 1.28f, 0.53f)
            reflectiveQuadToRelative(0.53f, 1.28f)
            verticalLineToRelative(3.19f)
            horizontalLineToRelative(3.87f)
            lineToRelative(3.63f, -4.5f)
            verticalLineTo(7.15f)
            quadToRelative(0f, -0.13f, -0.09f, -0.22f)
            reflectiveQuadTo(17.04f, 6.85f)
            horizontalLineTo(15.1f)
            quadToRelative(-0.32f, 0f, -0.53f, -0.22f)
            reflectiveQuadTo(14.35f, 6.1f)
            reflectiveQuadTo(14.56f, 5.56f)
            reflectiveQuadTo(15.1f, 5.35f)
            horizontalLineToRelative(1.94f)
            quadToRelative(0.75f, 0f, 1.28f, 0.53f)
            reflectiveQuadToRelative(0.53f, 1.28f)
            verticalLineTo(9.62f)
            quadToRelative(0f, 0.33f, -0.1f, 0.6f)
            reflectiveQuadToRelative(-0.28f, 0.52f)
            lineToRelative(-3.44f, 4.32f)
            quadToRelative(-0.25f, 0.32f, -0.63f, 0.5f)
            reflectiveQuadTo(13.6f, 15.75f)
            horizontalLineTo(9.85f)
            quadToRelative(0f, 1.14f, -0.8f, 1.95f)
            reflectiveQuadTo(7.1f, 18.5f)
            reflectiveQuadTo(5.15f, 17.7f)
            close()
            moveToRelative(3.2f, -3.45f)
            close()
            moveTo(7.98f, 16.64f)
            quadTo(8.35f, 16.27f, 8.35f, 15.75f)
            horizontalLineTo(5.85f)
            quadToRelative(0f, 0.52f, 0.36f, 0.89f)
            quadTo(6.58f, 17f, 7.1f, 17f)
            reflectiveQuadTo(7.98f, 16.64f)
            close()
            moveTo(9.1f, 7.85f)
            horizontalLineToRelative(-3f)
            quadTo(5.78f, 7.85f, 5.56f, 7.63f)
            reflectiveQuadTo(5.35f, 7.1f)
            reflectiveQuadTo(5.56f, 6.56f)
            reflectiveQuadTo(6.1f, 6.35f)
            horizontalLineToRelative(3f)
            quadToRelative(0.32f, 0f, 0.53f, 0.22f)
            reflectiveQuadTo(9.85f, 7.1f)
            reflectiveQuadTo(9.63f, 7.63f)
            reflectiveQuadTo(9.1f, 7.85f)
            close()
            moveToRelative(7.86f, 9.85f)
            quadToRelative(-0.8f, -0.8f, -0.8f, -1.95f)
            reflectiveQuadToRelative(0.8f, -1.95f)
            reflectiveQuadTo(18.9f, 13f)
            reflectiveQuadToRelative(1.95f, 0.8f)
            reflectiveQuadToRelative(0.8f, 1.95f)
            reflectiveQuadToRelative(-0.8f, 1.95f)
            reflectiveQuadTo(18.9f, 18.5f)
            reflectiveQuadTo(16.96f, 17.7f)
            close()
            moveToRelative(2.83f, -1.06f)
            quadToRelative(0.36f, -0.36f, 0.36f, -0.89f)
            reflectiveQuadTo(19.79f, 14.86f)
            quadTo(19.43f, 14.5f, 18.9f, 14.5f)
            reflectiveQuadToRelative(-0.89f, 0.36f)
            reflectiveQuadToRelative(-0.36f, 0.89f)
            reflectiveQuadToRelative(0.36f, 0.89f)
            reflectiveQuadTo(18.9f, 17f)
            reflectiveQuadToRelative(0.89f, -0.36f)
            close()
            moveTo(3.85f, 14.25f)
            horizontalLineToRelative(4.5f)
            verticalLineTo(11.06f)
            quadToRelative(0f, -0.13f, -0.09f, -0.22f)
            reflectiveQuadTo(8.04f, 10.75f)
            horizontalLineTo(6.1f)
            quadToRelative(-0.93f, 0f, -1.59f, 0.66f)
            reflectiveQuadTo(3.85f, 13f)
            verticalLineToRelative(1.25f)
            close()
          }
        }
        .build()
    return _moped!!
  }

private var _moped: ImageVector? = null
