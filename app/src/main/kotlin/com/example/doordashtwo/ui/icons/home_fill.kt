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
public val ic_home_fill: ImageVector
  get() {
    if (_home != null) {
      return _home!!
    }
    _home =
      ImageVector.Builder(
          name = "home",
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
            moveTo(4.5f, 19f)
            verticalLineTo(10.15f)
            quadTo(4.5f, 9.72f, 4.69f, 9.34f)
            reflectiveQuadTo(5.22f, 8.71f)
            lineTo(10.92f, 4.42f)
            quadTo(11.39f, 4.06f, 12f, 4.06f)
            reflectiveQuadToRelative(1.09f, 0.36f)
            lineToRelative(5.69f, 4.29f)
            quadToRelative(0.34f, 0.25f, 0.53f, 0.63f)
            reflectiveQuadToRelative(0.19f, 0.81f)
            verticalLineTo(19f)
            quadToRelative(0f, 0.61f, -0.44f, 1.06f)
            reflectiveQuadTo(18f, 20.5f)
            horizontalLineTo(14.81f)
            quadToRelative(-0.38f, 0f, -0.64f, -0.26f)
            reflectiveQuadTo(13.9f, 19.6f)
            verticalLineTo(14.71f)
            quadToRelative(0f, -0.38f, -0.26f, -0.64f)
            reflectiveQuadTo(13f, 13.81f)
            horizontalLineTo(11f)
            quadToRelative(-0.38f, 0f, -0.64f, 0.26f)
            reflectiveQuadTo(10.1f, 14.71f)
            verticalLineTo(19.6f)
            quadToRelative(0f, 0.38f, -0.26f, 0.64f)
            reflectiveQuadTo(9.19f, 20.5f)
            horizontalLineTo(6f)
            quadToRelative(-0.61f, 0f, -1.06f, -0.44f)
            reflectiveQuadTo(4.5f, 19f)
            close()
          }
        }
        .build()
    return _home!!
  }

private var _home: ImageVector? = null
