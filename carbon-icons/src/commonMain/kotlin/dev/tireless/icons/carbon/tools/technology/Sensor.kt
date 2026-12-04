// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.tools.technology

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Sensor: ImageVector
  get() {
    val current = _sensor
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.Sensor",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 12.66f, y = 10.34f)
          lineToRelative(dx = -1.42f, dy = 1.42f)
          curveToRelative(
            dx1 = 1.14f,
            dy1 = 1.13f,
            dx2 = 1.76f,
            dy2 = 2.64f,
            dx3 = 1.76f,
            dy3 = 4.24f,
          )
          reflectiveCurveToRelative(
            dx1 = -0.62f,
            dy1 = 3.11f,
            dx2 = -1.76f,
            dy2 = 4.24f,
          )
          lineToRelative(dx = 1.42f, dy = 1.42f)
          curveToRelative(
            dx1 = 1.51f,
            dy1 = -1.51f,
            dx2 = 2.34f,
            dy2 = -3.52f,
            dx3 = 2.34f,
            dy3 = -5.66f,
          )
          reflectiveCurveToRelative(
            dx1 = -0.83f,
            dy1 = -4.15f,
            dx2 = -2.34f,
            dy2 = -5.66f,
          )
          close()
          moveTo(x = 16.9f, y = 6.1f)
          lineToRelative(dx = -1.42f, dy = 1.42f)
          curveToRelative(
            dx1 = 2.27f,
            dy1 = 2.27f,
            dx2 = 3.52f,
            dy2 = 5.28f,
            dx3 = 3.52f,
            dy3 = 8.48f,
          )
          reflectiveCurveToRelative(
            dx1 = -1.25f,
            dy1 = 6.21f,
            dx2 = -3.52f,
            dy2 = 8.48f,
          )
          lineToRelative(dx = 1.42f, dy = 1.42f)
          curveToRelative(
            dx1 = 2.64f,
            dy1 = -2.65f,
            dx2 = 4.1f,
            dy2 = -6.16f,
            dx3 = 4.1f,
            dy3 = -9.9f,
          )
          reflectiveCurveToRelative(
            dx1 = -1.46f,
            dy1 = -7.25f,
            dx2 = -4.1f,
            dy2 = -9.9f,
          )
          close()
          moveTo(x = 21.14f, y = 1.86f)
          lineToRelative(dx = -1.42f, dy = 1.42f)
          curveToRelative(
            dx1 = 3.41f,
            dy1 = 3.39f,
            dx2 = 5.28f,
            dy2 = 7.91f,
            dx3 = 5.28f,
            dy3 = 12.72f,
          )
          reflectiveCurveToRelative(
            dx1 = -1.87f,
            dy1 = 9.33f,
            dx2 = -5.28f,
            dy2 = 12.72f,
          )
          lineToRelative(dx = 1.42f, dy = 1.42f)
          curveToRelative(
            dx1 = 3.78f,
            dy1 = -3.77f,
            dx2 = 5.86f,
            dy2 = -8.79f,
            dx3 = 5.86f,
            dy3 = -14.14f,
          )
          reflectiveCurveToRelative(
            dx1 = -2.08f,
            dy1 = -10.37f,
            dx2 = -5.86f,
            dy2 = -14.14f,
          )
          close()
          moveTo(x = 9.0f, y = 16.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1f,
            dx2 = -0.9f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 12.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineTo(y = 2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 12.0f)
          curveToRelative(
            dx1 = 1.1f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.9f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          close()
        }
      }.build()
      .also { _sensor = it }
  }

@Suppress("ObjectPropertyName")
private var _sensor: ImageVector? = null
