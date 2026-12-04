// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Switch: ImageVector
  get() {
    val current = _switch
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.Switch",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 29.6f, y = 23.6f)
          lineToRelative(dx = 1.4f, dy = 1.4f)
          lineToRelative(dx = -5.0f, dy = 5.0f)
          lineToRelative(dx = -5.0f, dy = -5.0f)
          lineToRelative(dx = 1.4f, dy = -1.4f)
          lineToRelative(dx = 2.6f, dy = 2.6f)
          verticalLineToRelative(dy = -4.2f)
          horizontalLineTo(x = 6.0f)
          verticalLineToRelative(dy = 5.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineTo(y = 10.8f)
          curveToRelative(
            dx1 = -1.2f,
            dy1 = -0.4f,
            dx2 = -2.0f,
            dy2 = -1.5f,
            dx3 = -2.0f,
            dy3 = -2.8f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.8f,
            dy1 = -2.4f,
            dx2 = 2.0f,
            dy2 = -2.8f,
          )
          verticalLineToRelative(dy = -3.2f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 3.2f)
          curveToRelative(
            dx1 = 0.8f,
            dy1 = 0.3f,
            dx2 = 1.5f,
            dy2 = 1.0f,
            dx3 = 1.8f,
            dy3 = 1.8f,
          )
          horizontalLineToRelative(dx = 19.2f)
          verticalLineToRelative(dy = 6.2f)
          lineToRelative(dx = 2.6f, dy = -2.6f)
          lineToRelative(dx = 1.4f, dy = 1.4f)
          lineToRelative(dx = -5.0f, dy = 5.0f)
          lineToRelative(dx = -5.0f, dy = -5.0f)
          lineToRelative(dx = 1.4f, dy = -1.4f)
          lineToRelative(dx = 2.6f, dy = 2.6f)
          verticalLineToRelative(dy = -4.2f)
          horizontalLineTo(x = 7.8f)
          curveToRelative(
            dx1 = -0.3f,
            dy1 = 0.8f,
            dx2 = -1.0f,
            dy2 = 1.5f,
            dx3 = -1.8f,
            dy3 = 1.8f,
          )
          verticalLineToRelative(dy = 9.2f)
          horizontalLineToRelative(dx = 21.0f)
          verticalLineToRelative(dy = 6.2f)
          lineToRelative(dx = 2.6f, dy = -2.6f)
          horizontalLineToRelative(dx = 0.0f)
          close()
        }
      }.build()
      .also { _switch = it }
  }

@Suppress("ObjectPropertyName")
private var _switch: ImageVector? = null
