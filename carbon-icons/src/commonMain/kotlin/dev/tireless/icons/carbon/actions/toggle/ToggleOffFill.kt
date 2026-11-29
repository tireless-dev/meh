// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.toggle

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ToggleOffFill: ImageVector
  get() {
    val current = _toggleOffFill
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ToggleOffFill",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 22.0f, y = 8.0f)
          horizontalLineToRelative(dx = -12.0f)
          curveToRelative(
            dx1 = -4.4f,
            dy1 = 0.0f,
            dx2 = -8.0f,
            dy2 = 3.6f,
            dx3 = -8.0f,
            dy3 = 8.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 3.6f,
            dy1 = 8.0f,
            dx2 = 8.0f,
            dy2 = 8.0f,
          )
          horizontalLineToRelative(dx = 12.0f)
          curveToRelative(
            dx1 = 4.4f,
            dy1 = 0.0f,
            dx2 = 8.0f,
            dy2 = -3.6f,
            dx3 = 8.0f,
            dy3 = -8.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -3.6f,
            dy1 = -8.0f,
            dx2 = -8.0f,
            dy2 = -8.0f,
          )
          close()
          moveTo(x = 10.0f, y = 20.0f)
          curveToRelative(
            dx1 = -2.2f,
            dy1 = 0.0f,
            dx2 = -4.0f,
            dy2 = -1.8f,
            dx3 = -4.0f,
            dy3 = -4.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.8f,
            dy1 = -4.0f,
            dx2 = 4.0f,
            dy2 = -4.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 4.0f,
            dy1 = 1.8f,
            dx2 = 4.0f,
            dy2 = 4.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -1.8f,
            dy1 = 4.0f,
            dx2 = -4.0f,
            dy2 = 4.0f,
          )
          close()
        }
      }.build()
      .also { _toggleOffFill = it }
  }

@Suppress("ObjectPropertyName")
private var _toggleOffFill: ImageVector? = null
