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
public val ic_location_on: ImageVector
  get() {
    if (_location_on != null) {
      return _location_on!!
    }
    _location_on =
      ImageVector.Builder(
          name = "location_on",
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
            moveTo(12f, 19.51f)
            quadToRelative(2.93f, -2.63f, 4.49f, -5.04f)
            reflectiveQuadToRelative(1.56f, -4.23f)
            quadToRelative(0f, -2.73f, -1.74f, -4.5f)
            reflectiveQuadTo(12f, 3.99f)
            reflectiveQuadTo(7.69f, 5.75f)
            reflectiveQuadToRelative(-1.74f, 4.5f)
            quadToRelative(0f, 1.81f, 1.56f, 4.23f)
            reflectiveQuadTo(12f, 19.51f)
            close()
            moveToRelative(-0.58f, 1.33f)
            quadToRelative(-0.29f, -0.1f, -0.53f, -0.31f)
            quadTo(9.54f, 19.29f, 8.37f, 17.97f)
            reflectiveQuadTo(6.33f, 15.34f)
            reflectiveQuadTo(4.96f, 12.74f)
            reflectiveQuadTo(4.45f, 10.25f)
            quadToRelative(0f, -3.46f, 2.24f, -5.6f)
            reflectiveQuadTo(12f, 2.5f)
            reflectiveQuadToRelative(5.31f, 2.14f)
            reflectiveQuadToRelative(2.24f, 5.6f)
            quadToRelative(0f, 1.2f, -0.5f, 2.49f)
            reflectiveQuadToRelative(-1.37f, 2.6f)
            reflectiveQuadToRelative(-2.03f, 2.63f)
            reflectiveQuadToRelative(-2.52f, 2.55f)
            quadToRelative(-0.24f, 0.21f, -0.53f, 0.32f)
            reflectiveQuadTo(12f, 20.94f)
            reflectiveQuadToRelative(-0.58f, -0.1f)
            close()
            moveTo(12f, 10.06f)
            close()
            moveToRelative(1.28f, 1.28f)
            quadToRelative(0.53f, -0.53f, 0.53f, -1.28f)
            reflectiveQuadTo(13.28f, 8.78f)
            reflectiveQuadTo(12f, 8.25f)
            reflectiveQuadTo(10.72f, 8.78f)
            reflectiveQuadToRelative(-0.53f, 1.28f)
            reflectiveQuadToRelative(0.53f, 1.28f)
            reflectiveQuadTo(12f, 11.87f)
            reflectiveQuadToRelative(1.28f, -0.53f)
            close()
          }
        }
        .build()
    return _location_on!!
  }

private var _location_on: ImageVector? = null
