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
public val apartment: ImageVector
  get() {
    if (_apartment != null) {
      return _apartment!!
    }
    _apartment =
      ImageVector.Builder(
          name = "apartment",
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
            moveTo(4.77f, 20.58f)
            quadToRelative(-0.63f, 0f, -1.08f, -0.44f)
            reflectiveQuadTo(3.25f, 19.06f)
            verticalLineTo(8.6f)
            quadToRelative(0f, -0.63f, 0.44f, -1.08f)
            reflectiveQuadTo(4.77f, 7.08f)
            horizontalLineTo(7.25f)
            verticalLineTo(4.6f)
            quadToRelative(0f, -0.63f, 0.44f, -1.08f)
            reflectiveQuadTo(8.77f, 3.08f)
            horizontalLineToRelative(6.46f)
            quadToRelative(0.63f, 0f, 1.08f, 0.44f)
            reflectiveQuadTo(16.75f, 4.6f)
            verticalLineToRelative(6.48f)
            horizontalLineToRelative(2.48f)
            quadToRelative(0.63f, 0f, 1.08f, 0.44f)
            reflectiveQuadToRelative(0.44f, 1.08f)
            verticalLineToRelative(6.46f)
            quadToRelative(0f, 0.63f, -0.44f, 1.08f)
            reflectiveQuadToRelative(-1.08f, 0.44f)
            horizontalLineTo(13.25f)
            verticalLineToRelative(-4f)
            horizontalLineToRelative(-2.5f)
            verticalLineToRelative(4f)
            horizontalLineTo(4.77f)
            close()
            moveTo(4.75f, 19.08f)
            horizontalLineToRelative(2.5f)
            verticalLineToRelative(-2.5f)
            horizontalLineTo(4.75f)
            verticalLineToRelative(2.5f)
            close()
            moveToRelative(0f, -4f)
            horizontalLineToRelative(2.5f)
            verticalLineToRelative(-2.5f)
            horizontalLineTo(4.75f)
            verticalLineToRelative(2.5f)
            close()
            moveToRelative(0f, -4f)
            horizontalLineToRelative(2.5f)
            verticalLineTo(8.58f)
            horizontalLineTo(4.75f)
            verticalLineToRelative(2.5f)
            close()
            moveToRelative(4f, 4f)
            horizontalLineToRelative(2.5f)
            verticalLineToRelative(-2.5f)
            horizontalLineTo(8.75f)
            verticalLineToRelative(2.5f)
            close()
            moveToRelative(0f, -4f)
            horizontalLineToRelative(2.5f)
            verticalLineTo(8.58f)
            horizontalLineTo(8.75f)
            verticalLineToRelative(2.5f)
            close()
            moveToRelative(0f, -4f)
            horizontalLineToRelative(2.5f)
            verticalLineTo(4.58f)
            horizontalLineTo(8.75f)
            verticalLineToRelative(2.5f)
            close()
            moveToRelative(4f, 8f)
            horizontalLineToRelative(2.5f)
            verticalLineToRelative(-2.5f)
            horizontalLineToRelative(-2.5f)
            verticalLineToRelative(2.5f)
            close()
            moveToRelative(0f, -4f)
            horizontalLineToRelative(2.5f)
            verticalLineTo(8.58f)
            horizontalLineToRelative(-2.5f)
            verticalLineToRelative(2.5f)
            close()
            moveToRelative(0f, -4f)
            horizontalLineToRelative(2.5f)
            verticalLineTo(4.58f)
            horizontalLineToRelative(-2.5f)
            verticalLineToRelative(2.5f)
            close()
            moveToRelative(4f, 12f)
            horizontalLineToRelative(2.5f)
            verticalLineToRelative(-2.5f)
            horizontalLineToRelative(-2.5f)
            verticalLineToRelative(2.5f)
            close()
            moveToRelative(0f, -4f)
            horizontalLineToRelative(2.5f)
            verticalLineToRelative(-2.5f)
            horizontalLineToRelative(-2.5f)
            verticalLineToRelative(2.5f)
            close()
          }
        }
        .build()
    return _apartment!!
  }

private var _apartment: ImageVector? = null
