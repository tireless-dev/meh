// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.toggle

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ToggleOff: ImageVector
  get() {
    val current = _toggleOff
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ToggleOff",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 22.0f, y = 23.991f)
          horizontalLineToRelative(dx = -12.0f)
          curveToRelative(
            dx1 = -4.4111f,
            dy1 = 0.0f,
            dx2 = -8.0f,
            dy2 = -3.5887f,
            dx3 = -8.0f,
            dy3 = -8.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 3.5889f,
            dy1 = -8.0f,
            dx2 = 8.0f,
            dy2 = -8.0f,
          )
          horizontalLineToRelative(dx = 12.0f)
          curveToRelative(
            dx1 = 4.4111f,
            dy1 = 0.0f,
            dx2 = 8.0f,
            dy2 = 3.5887f,
            dx3 = 8.0f,
            dy3 = 8.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -3.5889f,
            dy1 = 8.0f,
            dx2 = -8.0f,
            dy2 = 8.0f,
          )
          close()
          moveTo(x = 10.0f, y = 9.991f)
          curveToRelative(
            dx1 = -3.3086f,
            dy1 = 0.0f,
            dx2 = -6.0f,
            dy2 = 2.6917f,
            dx3 = -6.0f,
            dy3 = 6.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 2.6914f,
            dy1 = 6.0f,
            dx2 = 6.0f,
            dy2 = 6.0f,
          )
          horizontalLineToRelative(dx = 12.0f)
          curveToRelative(
            dx1 = 3.3086f,
            dy1 = 0.0f,
            dx2 = 6.0f,
            dy2 = -2.6917f,
            dx3 = 6.0f,
            dy3 = -6.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -2.6914f,
            dy1 = -6.0f,
            dx2 = -6.0f,
            dy2 = -6.0f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.0f,
            dx2 = -12.0f,
            dy2 = 0.0f,
            dx3 = -12.0f,
            dy3 = 0.0f,
          )
          close()
          moveTo(x = 13.0f, y = 15.991f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.6569f,
            dx2 = -1.3431f,
            dy2 = -3.0f,
            dx3 = -3.0f,
            dy3 = -3.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -3.0f,
            dy1 = 1.3431f,
            dx2 = -3.0f,
            dy2 = 3.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.3431f,
            dy1 = 3.0f,
            dx2 = 3.0f,
            dy2 = 3.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 3.0f,
            dy1 = -1.3431f,
            dx2 = 3.0f,
            dy2 = -3.0f,
          )
          close()
        }
      }.build()
      .also { _toggleOff = it }
  }

@Suppress("ObjectPropertyName")
private var _toggleOff: ImageVector? = null
