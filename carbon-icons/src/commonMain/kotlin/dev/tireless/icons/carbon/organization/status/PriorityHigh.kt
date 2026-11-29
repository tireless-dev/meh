// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.status

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val PriorityHigh: ImageVector
  get() {
    val current = _priorityHigh
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.PriorityHigh",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 24.0f, y = 26.0f)
          horizontalLineToRelative(dx = -5.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 5.0f)
          verticalLineTo(y = 5.7588f)
          lineToRelative(dx = -3.6035f, dy = 3.6035f)
          lineToRelative(dx = -1.4141f, dy = -1.4141f)
          lineToRelative(dx = 6.0176f, dy = -6.0176f)
          lineToRelative(dx = 6.0176f, dy = 6.0176f)
          lineToRelative(dx = -1.4141f, dy = 1.4141f)
          lineToRelative(dx = -3.6035f, dy = -3.6035f)
          verticalLineToRelative(dy = 18.2412f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = -0.8975f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 16.0f, y = 26.0f)
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 14.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 16.0f, y = 20.0f)
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 14.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 16.0f, y = 14.0f)
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 14.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 16.0f, y = 8.0f)
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 14.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
        }
      }.build()
      .also { _priorityHigh = it }
  }

@Suppress("ObjectPropertyName")
private var _priorityHigh: ImageVector? = null
