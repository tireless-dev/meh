// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.systems

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ServerTimeUsage: ImageVector
  get() {
    val current = _serverTimeUsage
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ServerTimeUsage",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 8.0f, y = 25.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.5523f,
            dx2 = -0.4477f,
            dy2 = 1.0f,
            dx3 = -1.0f,
            dy3 = 1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -1.0f,
            dy1 = -0.4477f,
            dx2 = -1.0f,
            dy2 = -1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.4477f,
            dy1 = -1.0f,
            dx2 = 1.0f,
            dy2 = -1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.0f,
            dy1 = 0.4477f,
            dx2 = 1.0f,
            dy2 = 1.0f,
          )
          close()
          moveTo(x = 30.0f, y = 28.0f)
          verticalLineToRelative(dy = -6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1025f,
            dx2 = -0.8975f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          horizontalLineTo(x = 4.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.8975f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = 0.897f,
            dy2 = 2.0f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 24.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = -0.8975f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 28.0f, y = 22.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineTo(x = 4.0f)
          lineToRelative(dx = -0.0015f, dy = -6.0f)
          horizontalLineToRelative(dx = 24.0015f)
          close()
          moveTo(x = 24.0f, y = 10.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -4.4111f,
            dx2 = -3.5889f,
            dy2 = -8.0f,
            dx3 = -8.0f,
            dy3 = -8.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -8.0f,
            dy1 = 3.5889f,
            dx2 = -8.0f,
            dy2 = 8.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 3.5889f,
            dy1 = 8.0f,
            dx2 = 8.0f,
            dy2 = 8.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 8.0f,
            dy1 = -3.5889f,
            dx2 = 8.0f,
            dy2 = -8.0f,
          )
          close()
          moveTo(x = 22.0f, y = 10.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 3.3086f,
            dx2 = -2.6914f,
            dy2 = 6.0f,
            dx3 = -6.0f,
            dy3 = 6.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -6.0f,
            dy1 = -2.6914f,
            dx2 = -6.0f,
            dy2 = -6.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 2.6914f,
            dy1 = -6.0f,
            dx2 = 6.0f,
            dy2 = -6.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 6.0f,
            dy1 = 2.6914f,
            dx2 = 6.0f,
            dy2 = 6.0f,
          )
          close()
          moveTo(x = 16.0f, y = 10.0f)
          horizontalLineToRelative(dx = 6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.5907f,
            dx2 = -0.6326f,
            dy2 = -3.1179f,
            dx3 = -1.7574f,
            dy3 = -4.2426f,
          )
          reflectiveCurveToRelative(
            dx1 = -2.652f,
            dy1 = -1.7574f,
            dx2 = -4.2426f,
            dy2 = -1.7574f,
          )
          verticalLineToRelative(dy = 6.0f)
          close()
        }
      }.build()
      .also { _serverTimeUsage = it }
  }

@Suppress("ObjectPropertyName")
private var _serverTimeUsage: ImageVector? = null
