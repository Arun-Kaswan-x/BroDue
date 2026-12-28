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
public val account_balance_wallet: ImageVector
  get() {
    if (_account_balance_wallet != null) {
      return _account_balance_wallet!!
    }
    _account_balance_wallet =
      ImageVector.Builder(
          name = "account_balance_wallet",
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
            moveTo(5f, 18f)
            verticalLineToRelative(0.69f)
            quadToRelative(0f, 0.13f, 0f, 0.22f)
            reflectiveQuadTo(5f, 19f)
            quadToRelative(0f, 0f, 0f, -0.09f)
            reflectiveQuadTo(5f, 18.69f)
            verticalLineTo(5.31f)
            quadTo(5f, 5.17f, 5f, 5.09f)
            reflectiveQuadTo(5f, 5f)
            quadTo(5f, 5f, 5f, 5.09f)
            reflectiveQuadTo(5f, 5.31f)
            verticalLineTo(6f)
            quadTo(5f, 6f, 5f, 6.91f)
            reflectiveQuadToRelative(0f, 2.4f)
            verticalLineToRelative(5.38f)
            quadToRelative(0f, 1.49f, 0f, 2.4f)
            reflectiveQuadTo(5f, 18f)
            close()
            moveToRelative(0.31f, 2.5f)
            quadToRelative(-0.75f, 0f, -1.28f, -0.53f)
            reflectiveQuadTo(3.5f, 18.69f)
            verticalLineTo(5.31f)
            quadTo(3.5f, 4.56f, 4.03f, 4.03f)
            reflectiveQuadTo(5.31f, 3.5f)
            horizontalLineTo(18.69f)
            quadToRelative(0.75f, 0f, 1.28f, 0.53f)
            reflectiveQuadTo(20.5f, 5.31f)
            verticalLineTo(8.03f)
            horizontalLineTo(19f)
            verticalLineTo(5.31f)
            quadTo(19f, 5.17f, 18.91f, 5.09f)
            reflectiveQuadTo(18.69f, 5f)
            horizontalLineTo(5.31f)
            quadTo(5.17f, 5f, 5.09f, 5.09f)
            reflectiveQuadTo(5f, 5.31f)
            verticalLineTo(18.69f)
            quadToRelative(0f, 0.13f, 0.09f, 0.22f)
            reflectiveQuadTo(5.31f, 19f)
            horizontalLineTo(18.69f)
            quadToRelative(0.13f, 0f, 0.22f, -0.09f)
            reflectiveQuadTo(19f, 18.69f)
            verticalLineTo(15.97f)
            horizontalLineToRelative(1.5f)
            verticalLineToRelative(2.72f)
            quadToRelative(0f, 0.75f, -0.53f, 1.28f)
            reflectiveQuadTo(18.69f, 20.5f)
            horizontalLineTo(5.31f)
            close()
            moveToRelative(8f, -4f)
            quadToRelative(-0.75f, 0f, -1.28f, -0.53f)
            reflectiveQuadTo(11.5f, 14.69f)
            verticalLineTo(9.31f)
            quadToRelative(0f, -0.75f, 0.53f, -1.28f)
            reflectiveQuadTo(13.31f, 7.5f)
            horizontalLineToRelative(6.38f)
            quadToRelative(0.75f, 0f, 1.28f, 0.53f)
            reflectiveQuadTo(21.5f, 9.31f)
            verticalLineToRelative(5.38f)
            quadToRelative(0f, 0.75f, -0.53f, 1.28f)
            reflectiveQuadTo(19.69f, 16.5f)
            horizontalLineTo(13.31f)
            close()
            moveTo(19.69f, 15f)
            quadToRelative(0.13f, 0f, 0.22f, -0.09f)
            reflectiveQuadTo(20f, 14.69f)
            verticalLineTo(9.31f)
            quadTo(20f, 9.17f, 19.91f, 9.09f)
            reflectiveQuadTo(19.69f, 9f)
            horizontalLineTo(13.31f)
            quadTo(13.17f, 9f, 13.09f, 9.09f)
            reflectiveQuadTo(13f, 9.31f)
            verticalLineToRelative(5.38f)
            quadToRelative(0f, 0.13f, 0.09f, 0.22f)
            reflectiveQuadTo(13.31f, 15f)
            horizontalLineToRelative(6.38f)
            close()
            moveTo(17.06f, 13.06f)
            quadTo(17.5f, 12.63f, 17.5f, 12f)
            reflectiveQuadTo(17.06f, 10.94f)
            reflectiveQuadTo(16f, 10.5f)
            reflectiveQuadToRelative(-1.06f, 0.44f)
            reflectiveQuadTo(14.5f, 12f)
            reflectiveQuadToRelative(0.44f, 1.06f)
            reflectiveQuadTo(16f, 13.5f)
            reflectiveQuadToRelative(1.06f, -0.44f)
            close()
          }
        }
        .build()
    return _account_balance_wallet!!
  }

private var _account_balance_wallet: ImageVector? = null
