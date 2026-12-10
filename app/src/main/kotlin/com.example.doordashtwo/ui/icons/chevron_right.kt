package com.example.test

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

@Suppress("CheckReturnValue")
public val ic_chevron_right: ImageVector
  get() {
    if (_chevron_right != null) {
      return _chevron_right!!
    }
    _chevron_right =
      ImageVector.Builder(
          name = "chevron_right",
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
            moveTo(12.95f, 12f)
            lineTo(8.87f, 7.93f)
            quadTo(8.67f, 7.72f, 8.66f, 7.4f)
            reflectiveQuadTo(8.87f, 6.87f)
            reflectiveQuadTo(9.4f, 6.66f)
            reflectiveQuadTo(9.93f, 6.87f)
            lineToRelative(4.49f, 4.49f)
            quadToRelative(0.14f, 0.14f, 0.2f, 0.3f)
            reflectiveQuadTo(14.68f, 12f)
            reflectiveQuadToRelative(-0.06f, 0.34f)
            reflectiveQuadToRelative(-0.2f, 0.3f)
            lineTo(9.93f, 17.13f)
            quadTo(9.72f, 17.33f, 9.4f, 17.34f)
            reflectiveQuadTo(8.87f, 17.13f)
            reflectiveQuadTo(8.66f, 16.6f)
            reflectiveQuadTo(8.87f, 16.07f)
            lineTo(12.95f, 12f)
            close()
          }
        }
        .build()
    return _chevron_right!!
  }

private var _chevron_right: ImageVector? = null
