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
public val ic_star_rate_half: ImageVector
  get() {
    if (_star_rate_half != null) {
      return _star_rate_half!!
    }
    _star_rate_half =
      ImageVector.Builder(
          name = "star_rate_half",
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
            moveTo(12f, 7.9f)
            verticalLineToRelative(5.9f)
            lineToRelative(2.4f, 1.85f)
            lineTo(13.5f, 12.6f)
            lineTo(15.75f, 11f)
            horizontalLineToRelative(-2.8f)
            lineTo(12f, 7.9f)
            close()
            moveToRelative(0f, 7.78f)
            lineTo(8.64f, 18.25f)
            quadTo(8.42f, 18.42f, 8.18f, 18.4f)
            reflectiveQuadTo(7.74f, 18.27f)
            reflectiveQuadTo(7.44f, 17.91f)
            reflectiveQuadTo(7.44f, 17.42f)
            lineTo(8.73f, 13.21f)
            lineTo(5.48f, 10.88f)
            quadTo(5.24f, 10.73f, 5.18f, 10.49f)
            reflectiveQuadTo(5.2f, 10.03f)
            reflectiveQuadTo(5.47f, 9.65f)
            reflectiveQuadTo(5.92f, 9.5f)
            horizontalLineTo(9.97f)
            lineTo(11.28f, 5.16f)
            quadTo(11.38f, 4.9f, 11.57f, 4.75f)
            reflectiveQuadTo(12f, 4.61f)
            reflectiveQuadToRelative(0.43f, 0.14f)
            reflectiveQuadToRelative(0.29f, 0.41f)
            lineTo(14.03f, 9.5f)
            horizontalLineToRelative(4.04f)
            quadToRelative(0.26f, 0f, 0.45f, 0.15f)
            reflectiveQuadToRelative(0.27f, 0.37f)
            reflectiveQuadToRelative(0.02f, 0.46f)
            reflectiveQuadToRelative(-0.29f, 0.4f)
            lineToRelative(-3.25f, 2.32f)
            lineToRelative(1.29f, 4.21f)
            quadToRelative(0.1f, 0.26f, -0.01f, 0.49f)
            reflectiveQuadToRelative(-0.3f, 0.35f)
            reflectiveQuadTo(15.82f, 18.4f)
            reflectiveQuadTo(15.36f, 18.25f)
            lineTo(12f, 15.68f)
            close()
          }
        }
        .build()
    return _star_rate_half!!
  }

private var _star_rate_half: ImageVector? = null
