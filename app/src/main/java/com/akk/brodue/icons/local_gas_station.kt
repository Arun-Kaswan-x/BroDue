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
public val local_gas_station: ImageVector
  get() {
    if (_local_gas_station != null) {
      return _local_gas_station!!
    }
    _local_gas_station =
      ImageVector.Builder(
          name = "local_gas_station",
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
            moveTo(4.5f, 19.6f)
            verticalLineTo(5.31f)
            quadTo(4.5f, 4.55f, 5.03f, 4.03f)
            reflectiveQuadTo(6.31f, 3.5f)
            horizontalLineToRelative(5.38f)
            quadToRelative(0.76f, 0f, 1.28f, 0.52f)
            reflectiveQuadTo(13.5f, 5.31f)
            verticalLineToRelative(6.5f)
            horizontalLineToRelative(0.96f)
            quadToRelative(0.75f, 0f, 1.28f, 0.53f)
            reflectiveQuadToRelative(0.53f, 1.28f)
            verticalLineToRelative(4.54f)
            quadToRelative(0f, 0.48f, 0.34f, 0.82f)
            reflectiveQuadToRelative(0.82f, 0.34f)
            reflectiveQuadToRelative(0.82f, -0.34f)
            reflectiveQuadToRelative(0.34f, -0.82f)
            verticalLineTo(11.15f)
            quadToRelative(-0.22f, 0.13f, -0.47f, 0.19f)
            reflectiveQuadToRelative(-0.53f, 0.05f)
            quadToRelative(-0.92f, 0f, -1.56f, -0.64f)
            reflectiveQuadTo(15.38f, 9.19f)
            quadToRelative(0f, -0.74f, 0.42f, -1.32f)
            reflectiveQuadTo(16.93f, 7.09f)
            lineTo(15.09f, 5.26f)
            quadTo(14.92f, 5.08f, 14.91f, 4.84f)
            reflectiveQuadTo(15.1f, 4.42f)
            quadTo(15.26f, 4.25f, 15.5f, 4.24f)
            reflectiveQuadTo(15.93f, 4.4f)
            lineToRelative(3.15f, 3.1f)
            quadToRelative(0.34f, 0.34f, 0.51f, 0.78f)
            reflectiveQuadToRelative(0.18f, 0.91f)
            verticalLineToRelative(8.96f)
            quadToRelative(0f, 0.99f, -0.68f, 1.67f)
            reflectiveQuadTo(17.42f, 20.5f)
            reflectiveQuadTo(15.76f, 19.82f)
            reflectiveQuadTo(15.08f, 18.15f)
            verticalLineTo(13.31f)
            quadToRelative(0f, -0.13f, -0.09f, -0.22f)
            reflectiveQuadTo(14.77f, 13f)
            horizontalLineTo(13.5f)
            verticalLineToRelative(6.6f)
            quadToRelative(0f, 0.38f, -0.26f, 0.64f)
            reflectiveQuadTo(12.6f, 20.5f)
            horizontalLineTo(5.4f)
            quadToRelative(-0.38f, 0f, -0.64f, -0.26f)
            reflectiveQuadTo(4.5f, 19.6f)
            close()
            moveTo(6f, 10.25f)
            horizontalLineToRelative(6f)
            verticalLineTo(5.31f)
            quadTo(12f, 5.19f, 11.9f, 5.1f)
            reflectiveQuadTo(11.69f, 5f)
            horizontalLineTo(6.31f)
            quadTo(6.19f, 5f, 6.1f, 5.1f)
            reflectiveQuadTo(6f, 5.31f)
            verticalLineToRelative(4.94f)
            close()
            moveTo(17.58f, 10.19f)
            quadToRelative(0.43f, 0f, 0.71f, -0.29f)
            reflectiveQuadTo(18.58f, 9.19f)
            reflectiveQuadTo(18.29f, 8.48f)
            reflectiveQuadTo(17.58f, 8.19f)
            reflectiveQuadTo(16.86f, 8.48f)
            reflectiveQuadTo(16.58f, 9.19f)
            reflectiveQuadTo(16.86f, 9.9f)
            reflectiveQuadToRelative(0.71f, 0.29f)
            close()
            moveTo(6f, 19f)
            horizontalLineToRelative(6f)
            verticalLineTo(11.75f)
            horizontalLineTo(6f)
            verticalLineTo(19f)
            close()
            moveToRelative(6f, 0f)
            horizontalLineTo(6f)
            horizontalLineToRelative(6f)
            close()
          }
        }
        .build()
    return _local_gas_station!!
  }

private var _local_gas_station: ImageVector? = null
