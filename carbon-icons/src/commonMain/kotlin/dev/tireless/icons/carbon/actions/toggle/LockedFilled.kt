// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.toggle

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val LockedFilled: ImageVector
  get() {
    val current = _lockedFilled
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.LockedFilled",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
          pathFillType = PathFillType.EvenOdd,
        ) {
          moveTo(x = 25.41f, y = 14.59f)
          curveTo(
            x1 = 25.04f,
            y1 = 14.21f,
            x2 = 24.53f,
            y2 = 14.0f,
            x3 = 24.0f,
            y3 = 14.0f,
          )
          horizontalLineToRelative(dx = -2.0f)
          verticalLineTo(y = 8.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.59f,
            dx2 = -0.63f,
            dy2 = -3.12f,
            dx3 = -1.76f,
            dy3 = -4.24f,
          )
          curveTo(
            x1 = 19.12f,
            y1 = 2.63f,
            x2 = 17.59f,
            y2 = 2.0f,
            x3 = 16.0f,
            y3 = 2.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -3.12f,
            dy1 = 0.63f,
            dx2 = -4.24f,
            dy2 = 1.76f,
          )
          curveTo(
            x1 = 10.63f,
            y1 = 4.88f,
            x2 = 10.0f,
            y2 = 6.41f,
            x3 = 10.0f,
            y3 = 8.0f,
          )
          verticalLineToRelative(dy = 6.0f)
          horizontalLineTo(x = 8.0f)
          curveToRelative(
            dx1 = -0.53f,
            dy1 = 0.0f,
            dx2 = -1.04f,
            dy2 = 0.21f,
            dx3 = -1.41f,
            dy3 = 0.59f,
          )
          curveTo(
            x1 = 6.21f,
            y1 = 14.96f,
            x2 = 6.0f,
            y2 = 15.47f,
            x3 = 6.0f,
            y3 = 16.0f,
          )
          verticalLineToRelative(dy = 12.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.53f,
            dx2 = 0.21f,
            dy2 = 1.04f,
            dx3 = 0.59f,
            dy3 = 1.41f,
          )
          curveTo(
            x1 = 6.96f,
            y1 = 29.79f,
            x2 = 7.47f,
            y2 = 30.0f,
            x3 = 8.0f,
            y3 = 30.0f,
          )
          horizontalLineToRelative(dx = 16.0f)
          curveToRelative(
            dx1 = 0.53f,
            dy1 = 0.0f,
            dx2 = 1.04f,
            dy2 = -0.21f,
            dx3 = 1.41f,
            dy3 = -0.59f,
          )
          curveTo(
            x1 = 25.79f,
            y1 = 29.04f,
            x2 = 26.0f,
            y2 = 28.53f,
            x3 = 26.0f,
            y3 = 28.0f,
          )
          verticalLineTo(y = 16.0f)
          curveTo(
            x1 = 26.0f,
            y1 = 15.47f,
            x2 = 25.79f,
            y2 = 14.96f,
            x3 = 25.41f,
            y3 = 14.59f,
          )
          close()
          moveTo(x = 20.0f, y = 14.0f)
          horizontalLineToRelative(dx = -8.0f)
          verticalLineTo(y = 8.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.06f,
            dx2 = 0.42f,
            dy2 = -2.08f,
            dx3 = 1.17f,
            dy3 = -2.83f,
          )
          reflectiveCurveTo(
            x1 = 14.94f,
            y1 = 4.0f,
            x2 = 16.0f,
            y2 = 4.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 2.08f,
            dy1 = 0.42f,
            dx2 = 2.83f,
            dy2 = 1.17f,
          )
          reflectiveCurveTo(
            x1 = 20.0f,
            y1 = 6.94f,
            x2 = 20.0f,
            y2 = 8.0f,
          )
          verticalLineTo(y = 14.0f)
          close()
        }
      }.build()
      .also { _lockedFilled = it }
  }

@Suppress("ObjectPropertyName")
private var _lockedFilled: ImageVector? = null
