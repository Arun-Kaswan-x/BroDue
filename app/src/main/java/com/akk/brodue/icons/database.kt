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
public val database: ImageVector
  get() {
    if (_database != null) {
      return _database!!
    }
    _database =
      ImageVector.Builder(
          name = "database",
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
            moveTo(12f, 20.5f)
            quadToRelative(-3.64f, 0f, -6.07f, -1.03f)
            reflectiveQuadTo(3.5f, 16.9f)
            verticalLineTo(7f)
            quadTo(3.5f, 5.55f, 5.99f, 4.53f)
            reflectiveQuadTo(12f, 3.5f)
            reflectiveQuadToRelative(6.01f, 1.03f)
            reflectiveQuadTo(20.5f, 7f)
            verticalLineToRelative(9.9f)
            quadToRelative(0f, 1.54f, -2.43f, 2.57f)
            reflectiveQuadTo(12f, 20.5f)
            close()
            moveTo(12f, 8.96f)
            quadToRelative(2.19f, 0f, 4.4f, -0.62f)
            reflectiveQuadTo(18.97f, 7.01f)
            quadTo(18.63f, 6.27f, 16.43f, 5.64f)
            reflectiveQuadTo(12f, 5f)
            reflectiveQuadTo(7.59f, 5.62f)
            reflectiveQuadTo(5.01f, 6.97f)
            quadTo(5.39f, 7.72f, 7.57f, 8.34f)
            reflectiveQuadTo(12f, 8.96f)
            close()
            moveToRelative(0f, 5f)
            quadToRelative(1.04f, 0f, 2.03f, -0.1f)
            reflectiveQuadToRelative(1.88f, -0.29f)
            reflectiveQuadToRelative(1.68f, -0.48f)
            reflectiveQuadTo(19f, 12.45f)
            verticalLineTo(8.9f)
            quadTo(18.37f, 9.26f, 17.59f, 9.54f)
            reflectiveQuadToRelative(-1.68f, 0.48f)
            reflectiveQuadToRelative(-1.88f, 0.29f)
            reflectiveQuadTo(12f, 10.41f)
            quadToRelative(-1.06f, 0f, -2.06f, -0.1f)
            reflectiveQuadToRelative(-1.9f, -0.3f)
            reflectiveQuadTo(6.38f, 9.54f)
            reflectiveQuadTo(5f, 8.9f)
            verticalLineToRelative(3.55f)
            quadToRelative(0.61f, 0.36f, 1.38f, 0.64f)
            reflectiveQuadToRelative(1.66f, 0.47f)
            reflectiveQuadToRelative(1.9f, 0.3f)
            reflectiveQuadTo(12f, 13.96f)
            close()
            moveTo(12f, 19f)
            quadToRelative(1.22f, 0f, 2.39f, -0.16f)
            reflectiveQuadTo(16.53f, 18.4f)
            reflectiveQuadToRelative(1.62f, -0.65f)
            reflectiveQuadTo(19f, 16.98f)
            verticalLineTo(13.95f)
            quadToRelative(-0.63f, 0.36f, -1.41f, 0.64f)
            reflectiveQuadToRelative(-1.68f, 0.48f)
            reflectiveQuadToRelative(-1.88f, 0.29f)
            reflectiveQuadTo(12f, 15.46f)
            quadToRelative(-1.06f, 0f, -2.06f, -0.1f)
            reflectiveQuadToRelative(-1.9f, -0.3f)
            reflectiveQuadTo(6.38f, 14.59f)
            reflectiveQuadTo(5f, 13.95f)
            verticalLineTo(17f)
            quadToRelative(0.19f, 0.41f, 0.85f, 0.77f)
            reflectiveQuadTo(7.46f, 18.4f)
            reflectiveQuadTo(9.6f, 18.84f)
            reflectiveQuadTo(12f, 19f)
            close()
          }
        }
        .build()
    return _database!!
  }

private var _database: ImageVector? = null
