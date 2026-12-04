// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.navigation

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AdapterNotification: ImageVector
  get() {
    val current = _adapterNotification
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.AdapterNotification",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 23.0f, y = 30.0f)
          lineToRelative(dx = -1.8f, dy = -1.0f)
          lineToRelative(dx = 2.8f, dy = -4.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = -7.0f)
          horizontalLineToRelative(dx = -12.0f)
          verticalLineToRelative(dy = 7.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -4.8f)
          curveToRelative(
            dx1 = -0.6f,
            dy1 = 0.0f,
            dx2 = -1.2f,
            dy2 = -0.5f,
            dx3 = -1.2f,
            dy3 = -1.2f,
          )
          verticalLineToRelative(dy = -8.7f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.6f,
            dx2 = 0.5f,
            dy2 = -1.2f,
            dx3 = 1.2f,
            dy3 = -1.2f,
          )
          horizontalLineToRelative(dx = 13.7f)
          curveToRelative(
            dx1 = 0.6f,
            dy1 = 0.0f,
            dx2 = 1.2f,
            dy2 = 0.5f,
            dx3 = 1.2f,
            dy3 = 1.2f,
          )
          verticalLineToRelative(dy = 8.7f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.6f,
            dx2 = -0.5f,
            dy2 = 1.2f,
            dx3 = -1.2f,
            dy3 = 1.2f,
          )
          horizontalLineToRelative(dx = -3.8f)
          lineToRelative(dx = -2.0f, dy = 3.0f)
          close()
          moveTo(x = 16.0f, y = 8.0f)
          horizontalLineToRelative(dx = -1.0f)
          verticalLineTo(y = 2.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineTo(y = 2.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = -1.0f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.9f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 4.1f,
            dx2 = 3.1f,
            dy2 = 7.4f,
            dx3 = 7.0f,
            dy3 = 7.9f,
          )
          verticalLineToRelative(dy = 6.1f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -8.0f)
          curveToRelative(
            dx1 = -0.2f,
            dy1 = 0.0f,
            dx2 = -0.7f,
            dy2 = 0.0f,
            dx3 = -1.0f,
            dy3 = 0.0f,
          )
          curveToRelative(
            dx1 = -3.3f,
            dy1 = 0.0f,
            dx2 = -6.0f,
            dy2 = -2.7f,
            dx3 = -6.0f,
            dy3 = -6.0f,
          )
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = 12.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -3.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1f,
            dx2 = -0.9f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          close()
        }
      }.build()
      .also { _adapterNotification = it }
  }

@Suppress("ObjectPropertyName")
private var _adapterNotification: ImageVector? = null
