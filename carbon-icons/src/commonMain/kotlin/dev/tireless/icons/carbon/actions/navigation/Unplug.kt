// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.navigation

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Unplug: ImageVector
  get() {
    val current = _unplug
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.Unplug",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 28.9f, y = 4.4f)
          lineToRelative(dx = -1.4f, dy = -1.4f)
          lineToRelative(dx = -3.0f, dy = 3.0f)
          curveToRelative(
            dx1 = -1.9f,
            dy1 = -1.3f,
            dx2 = -4.6f,
            dy2 = -1.1f,
            dx3 = -6.3f,
            dy3 = 0.6f,
          )
          lineToRelative(dx = -3.5f, dy = 3.5f)
          lineToRelative(dx = 7.1f, dy = 7.1f)
          lineToRelative(dx = 3.5f, dy = -3.5f)
          curveToRelative(
            dx1 = 1.7f,
            dy1 = -1.7f,
            dx2 = 1.9f,
            dy2 = -4.4f,
            dx3 = 0.6f,
            dy3 = -6.3f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.0f,
            dx2 = 3.0f,
            dy2 = -3.0f,
            dx3 = 3.0f,
            dy3 = -3.0f,
          )
          close()
          moveTo(x = 23.8f, y = 12.3f)
          lineToRelative(dx = -2.1f, dy = 2.1f)
          lineToRelative(dx = -4.2f, dy = -4.2f)
          lineToRelative(dx = 2.1f, dy = -2.1f)
          curveToRelative(
            dx1 = 1.2f,
            dy1 = -1.2f,
            dx2 = 3.1f,
            dy2 = -1.2f,
            dx3 = 4.2f,
            dy3 = 0.0f,
          )
          curveToRelative(
            dx1 = 1.2f,
            dy1 = 1.2f,
            dx2 = 1.2f,
            dy2 = 3.1f,
            dx3 = 0.0f,
            dy3 = 4.2f,
          )
          close()
          moveTo(x = 17.7f, y = 18.5f)
          lineToRelative(dx = -1.4f, dy = -1.4f)
          lineToRelative(dx = -1.9f, dy = 1.9f)
          lineToRelative(dx = -1.4f, dy = -1.4f)
          lineToRelative(dx = 1.9f, dy = -1.9f)
          lineToRelative(dx = -1.4f, dy = -1.4f)
          lineToRelative(dx = -1.9f, dy = 1.9f)
          lineToRelative(dx = -1.4f, dy = -1.4f)
          lineToRelative(dx = -3.5f, dy = 3.5f)
          curveToRelative(
            dx1 = -1.7f,
            dy1 = 1.7f,
            dx2 = -1.9f,
            dy2 = 4.4f,
            dx3 = -0.6f,
            dy3 = 6.3f,
          )
          lineToRelative(dx = -3.0f, dy = 3.0f)
          lineToRelative(dx = 1.4f, dy = 1.4f)
          lineToRelative(dx = 3.0f, dy = -3.0f)
          curveToRelative(
            dx1 = 0.8f,
            dy1 = 0.5f,
            dx2 = 1.8f,
            dy2 = 0.8f,
            dx3 = 2.8f,
            dy3 = 0.8f,
          )
          reflectiveCurveToRelative(
            dx1 = 2.6f,
            dy1 = -0.5f,
            dx2 = 3.5f,
            dy2 = -1.5f,
          )
          lineToRelative(dx = 3.5f, dy = -3.5f)
          lineToRelative(dx = -1.4f, dy = -1.4f)
          lineToRelative(dx = 1.9f, dy = -1.9f)
          horizontalLineToRelative(dx = -0.1f)
          close()
          moveTo(x = 12.2f, y = 23.9f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 1.1f,
            dx2 = -3.1f,
            dy2 = 1.1f,
            dx3 = -4.2f,
            dy3 = 0.0f,
          )
          curveToRelative(
            dx1 = -1.2f,
            dy1 = -1.2f,
            dx2 = -1.2f,
            dy2 = -3.1f,
            dx3 = 0.0f,
            dy3 = -4.2f,
          )
          lineToRelative(dx = 2.1f, dy = -2.1f)
          lineToRelative(dx = 4.2f, dy = 4.2f)
          reflectiveCurveToRelative(
            dx1 = -2.1f,
            dy1 = 2.1f,
            dx2 = -2.1f,
            dy2 = 2.1f,
          )
          close()
          moveTo(x = 8.0f, y = 14.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 14.0f, y = 8.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 4.0f)
          close()
          moveTo(x = 28.0f, y = 20.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 24.6858f, y = 25.9f)
          lineToRelative(dx = -2.8284f, dy = -2.8284f)
          lineToRelative(dx = 1.4142f, dy = -1.4142f)
          lineToRelative(dx = 2.8284f, dy = 2.8284f)
          lineToRelative(dx = -1.4142f, dy = 1.4142f)
          close()
          moveTo(x = 8.8071f, y = 10.0213f)
          lineToRelative(dx = -2.8284f, dy = -2.8284f)
          lineToRelative(dx = 1.4142f, dy = -1.4142f)
          lineToRelative(dx = 2.8284f, dy = 2.8284f)
          lineToRelative(dx = -1.4142f, dy = 1.4142f)
          close()
          moveTo(x = 20.0f, y = 28.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 4.0f)
          close()
        }
      }.build()
      .also { _unplug = it }
  }

@Suppress("ObjectPropertyName")
private var _unplug: ImageVector? = null
