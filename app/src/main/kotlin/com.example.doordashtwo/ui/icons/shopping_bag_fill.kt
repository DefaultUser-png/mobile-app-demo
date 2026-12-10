package com.example.doordashtwo.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

@Suppress("CheckReturnValue")
public val ic_shopping_bag_fill: ImageVector
  get() {
    if (_shopping_bag != null) {
      return _shopping_bag!!
    }
    _shopping_bag =
      ImageVector.Builder(
          name = "shopping_bag",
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
            moveTo(6.31f, 21.5f)
            quadToRelative(-0.76f, 0f, -1.28f, -0.52f)
            reflectiveQuadTo(4.5f, 19.69f)
            verticalLineTo(8.31f)
            quadTo(4.5f, 7.55f, 5.03f, 7.03f)
            reflectiveQuadTo(6.31f, 6.5f)
            horizontalLineTo(8.25f)
            verticalLineTo(6.25f)
            quadTo(8.25f, 4.7f, 9.35f, 3.6f)
            reflectiveQuadTo(12f, 2.5f)
            reflectiveQuadToRelative(2.65f, 1.1f)
            reflectiveQuadToRelative(1.1f, 2.65f)
            verticalLineTo(6.5f)
            horizontalLineToRelative(1.94f)
            quadToRelative(0.76f, 0f, 1.28f, 0.52f)
            reflectiveQuadTo(19.5f, 8.31f)
            verticalLineTo(19.69f)
            quadToRelative(0f, 0.76f, -0.52f, 1.28f)
            reflectiveQuadTo(17.69f, 21.5f)
            horizontalLineTo(6.31f)
            close()
            moveTo(9.75f, 6.5f)
            horizontalLineToRelative(4.5f)
            verticalLineTo(6.25f)
            quadToRelative(0f, -0.94f, -0.65f, -1.6f)
            reflectiveQuadTo(12f, 4f)
            reflectiveQuadTo(10.4f, 4.65f)
            reflectiveQuadTo(9.75f, 6.25f)
            verticalLineTo(6.5f)
            close()
            moveToRelative(5.78f, 4.28f)
            quadToRelative(0.22f, -0.22f, 0.22f, -0.53f)
            verticalLineTo(8f)
            horizontalLineToRelative(-1.5f)
            verticalLineToRelative(2.25f)
            quadToRelative(0f, 0.32f, 0.22f, 0.53f)
            reflectiveQuadTo(15f, 11f)
            reflectiveQuadToRelative(0.53f, -0.22f)
            close()
            moveToRelative(-6f, 0f)
            quadTo(9.75f, 10.57f, 9.75f, 10.25f)
            verticalLineTo(8f)
            horizontalLineTo(8.25f)
            verticalLineToRelative(2.25f)
            quadToRelative(0f, 0.32f, 0.22f, 0.53f)
            reflectiveQuadTo(9f, 11f)
            reflectiveQuadTo(9.53f, 10.78f)
            close()
          }
        }
        .build()
    return _shopping_bag!!
  }

private var _shopping_bag: ImageVector? = null
