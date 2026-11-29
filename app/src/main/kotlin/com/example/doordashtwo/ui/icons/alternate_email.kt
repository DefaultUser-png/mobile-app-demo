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
public val ic_alternate_email: ImageVector
  get() {
    if (_alternate_email != null) {
      return _alternate_email!!
    }
    _alternate_email =
      ImageVector.Builder(
          name = "alternate_email",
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
            moveTo(12f, 21.5f)
            quadToRelative(-1.97f, 0f, -3.7f, -0.75f)
            reflectiveQuadTo(5.28f, 18.72f)
            reflectiveQuadTo(3.25f, 15.71f)
            reflectiveQuadTo(2.5f, 12f)
            reflectiveQuadTo(3.25f, 8.3f)
            reflectiveQuadTo(5.28f, 5.28f)
            reflectiveQuadTo(8.29f, 3.25f)
            reflectiveQuadTo(12f, 2.5f)
            reflectiveQuadTo(15.7f, 3.25f)
            reflectiveQuadToRelative(3.02f, 2.03f)
            reflectiveQuadTo(20.75f, 8.3f)
            reflectiveQuadTo(21.5f, 12f)
            verticalLineToRelative(1.22f)
            quadToRelative(0f, 1.37f, -0.94f, 2.32f)
            reflectiveQuadTo(18.25f, 16.5f)
            quadToRelative(-0.88f, 0f, -1.64f, -0.43f)
            reflectiveQuadTo(15.42f, 14.88f)
            quadToRelative(-0.65f, 0.77f, -1.53f, 1.2f)
            reflectiveQuadTo(12f, 16.5f)
            quadToRelative(-1.87f, 0f, -3.19f, -1.31f)
            reflectiveQuadTo(7.5f, 12f)
            reflectiveQuadTo(8.81f, 8.81f)
            reflectiveQuadTo(12f, 7.5f)
            reflectiveQuadToRelative(3.19f, 1.31f)
            reflectiveQuadTo(16.5f, 12f)
            verticalLineToRelative(1.22f)
            quadToRelative(0f, 0.74f, 0.51f, 1.26f)
            reflectiveQuadTo(18.25f, 15f)
            reflectiveQuadToRelative(1.24f, -0.52f)
            reflectiveQuadTo(20f, 13.22f)
            verticalLineTo(12f)
            quadTo(20f, 8.65f, 17.68f, 6.32f)
            reflectiveQuadTo(12f, 4f)
            reflectiveQuadTo(6.33f, 6.32f)
            reflectiveQuadTo(4f, 12f)
            reflectiveQuadToRelative(2.33f, 5.68f)
            reflectiveQuadTo(12f, 20f)
            horizontalLineToRelative(4.25f)
            quadToRelative(0.32f, 0f, 0.53f, 0.22f)
            reflectiveQuadTo(17f, 20.75f)
            reflectiveQuadToRelative(-0.22f, 0.53f)
            reflectiveQuadTo(16.25f, 21.5f)
            horizontalLineTo(12f)
            close()
            moveToRelative(2.13f, -7.37f)
            quadTo(15f, 13.25f, 15f, 12f)
            reflectiveQuadTo(14.13f, 9.88f)
            reflectiveQuadTo(12f, 9f)
            reflectiveQuadTo(9.88f, 9.88f)
            reflectiveQuadTo(9f, 12f)
            reflectiveQuadToRelative(0.88f, 2.13f)
            reflectiveQuadTo(12f, 15f)
            reflectiveQuadToRelative(2.13f, -0.88f)
            close()
          }
        }
        .build()
    return _alternate_email!!
  }

private var _alternate_email: ImageVector? = null
