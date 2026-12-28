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
public val cable: ImageVector
  get() {
    if (_cable != null) {
      return _cable!!
    }
    _cable =
      ImageVector.Builder(
          name = "cable",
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
            moveTo(5f, 20.75f)
            quadToRelative(-0.32f, 0f, -0.53f, -0.22f)
            reflectiveQuadTo(4.25f, 20f)
            verticalLineTo(18.94f)
            horizontalLineTo(4.15f)
            quadTo(3.86f, 18.77f, 3.55f, 18.59f)
            reflectiveQuadTo(3.25f, 18.04f)
            verticalLineTo(15.19f)
            quadToRelative(0f, -0.32f, 0.22f, -0.53f)
            reflectiveQuadTo(4f, 14.44f)
            horizontalLineTo(5.25f)
            verticalLineTo(7f)
            quadToRelative(0f, -1.55f, 1.1f, -2.65f)
            reflectiveQuadTo(9f, 3.25f)
            reflectiveQuadToRelative(2.65f, 1.1f)
            reflectiveQuadTo(12.75f, 7f)
            verticalLineTo(17f)
            quadToRelative(0f, 0.94f, 0.65f, 1.6f)
            reflectiveQuadTo(15f, 19.25f)
            reflectiveQuadTo(16.6f, 18.6f)
            reflectiveQuadTo(17.25f, 17f)
            verticalLineTo(9.56f)
            horizontalLineTo(16f)
            quadToRelative(-0.32f, 0f, -0.53f, -0.22f)
            reflectiveQuadTo(15.25f, 8.81f)
            verticalLineTo(5.96f)
            quadToRelative(0f, -0.37f, 0.3f, -0.55f)
            reflectiveQuadToRelative(0.6f, -0.35f)
            horizontalLineToRelative(0.1f)
            verticalLineTo(4f)
            quadToRelative(0f, -0.32f, 0.22f, -0.53f)
            reflectiveQuadTo(17f, 3.25f)
            horizontalLineToRelative(2f)
            quadToRelative(0.32f, 0f, 0.53f, 0.22f)
            reflectiveQuadTo(19.75f, 4f)
            verticalLineTo(5.06f)
            horizontalLineToRelative(0.1f)
            quadToRelative(0.29f, 0.17f, 0.6f, 0.35f)
            reflectiveQuadToRelative(0.3f, 0.55f)
            verticalLineTo(8.81f)
            quadToRelative(0f, 0.32f, -0.22f, 0.53f)
            reflectiveQuadTo(20f, 9.56f)
            horizontalLineTo(18.75f)
            verticalLineTo(17f)
            quadToRelative(0f, 1.55f, -1.1f, 2.65f)
            reflectiveQuadTo(15f, 20.75f)
            reflectiveQuadToRelative(-2.65f, -1.1f)
            reflectiveQuadTo(11.25f, 17f)
            verticalLineTo(7f)
            quadToRelative(0f, -0.94f, -0.65f, -1.6f)
            reflectiveQuadTo(9f, 4.75f)
            reflectiveQuadTo(7.4f, 5.4f)
            reflectiveQuadTo(6.75f, 7f)
            verticalLineToRelative(7.44f)
            horizontalLineTo(8f)
            quadToRelative(0.32f, 0f, 0.53f, 0.22f)
            reflectiveQuadToRelative(0.22f, 0.53f)
            verticalLineToRelative(2.85f)
            quadToRelative(0f, 0.37f, -0.3f, 0.55f)
            reflectiveQuadToRelative(-0.6f, 0.35f)
            horizontalLineTo(7.75f)
            verticalLineTo(20f)
            quadToRelative(0f, 0.32f, -0.22f, 0.53f)
            reflectiveQuadTo(7f, 20.75f)
            horizontalLineTo(5f)
            close()
          }
        }
        .build()
    return _cable!!
  }

private var _cable: ImageVector? = null
