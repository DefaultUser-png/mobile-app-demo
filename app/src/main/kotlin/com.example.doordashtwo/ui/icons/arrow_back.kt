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
public val ic_arrow_back: ImageVector
  get() {
    if (_arrow_back != null) {
      return _arrow_back!!
    }
    _arrow_back =
      ImageVector.Builder(
          name = "arrow_back",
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
            moveTo(7.37f, 12.75f)
            lineToRelative(5.17f, 5.17f)
            quadToRelative(0.22f, 0.22f, 0.22f, 0.52f)
            reflectiveQuadToRelative(-0.24f, 0.53f)
            quadTo(12.29f, 19.19f, 12f, 19.2f)
            reflectiveQuadTo(11.47f, 18.97f)
            lineTo(5.13f, 12.63f)
            quadTo(4.99f, 12.49f, 4.93f, 12.34f)
            reflectiveQuadTo(4.88f, 12f)
            reflectiveQuadTo(4.93f, 11.66f)
            reflectiveQuadToRelative(0.2f, -0.3f)
            lineTo(11.47f, 5.03f)
            quadTo(11.68f, 4.82f, 11.99f, 4.81f)
            reflectiveQuadToRelative(0.54f, 0.21f)
            quadToRelative(0.23f, 0.23f, 0.23f, 0.53f)
            reflectiveQuadTo(12.53f, 6.1f)
            lineTo(7.37f, 11.25f)
            horizontalLineTo(18.75f)
            quadToRelative(0.32f, 0f, 0.53f, 0.22f)
            reflectiveQuadTo(19.5f, 12f)
            reflectiveQuadToRelative(-0.22f, 0.53f)
            reflectiveQuadToRelative(-0.53f, 0.22f)
            horizontalLineTo(7.37f)
            close()
          }
        }
        .build()
    return _arrow_back!!
  }

private var _arrow_back: ImageVector? = null
