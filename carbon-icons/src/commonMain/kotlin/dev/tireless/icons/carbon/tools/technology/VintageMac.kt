// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.tools.technology

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val VintageMac: ImageVector
  get() {
    val current = _vintageMac
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.VintageMac",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 22.0f, y = 16.0f)
          horizontalLineToRelative(dx = -12.0f)
          verticalLineTo(y = 6.0f)
          horizontalLineToRelative(dx = 12.0f)
          verticalLineToRelative(dy = 10.0f)
          close()
          moveTo(x = 12.0f, y = 8.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = 8.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = -8.0f)
          close()
          moveTo(x = 24.0f, y = 4.0f)
          verticalLineToRelative(dy = 20.0f)
          horizontalLineTo(x = 8.0f)
          verticalLineTo(y = 4.0f)
          horizontalLineToRelative(dx = 16.0f)
          moveTo(x = 24.0f, y = 2.0f)
          horizontalLineTo(x = 8.0f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.9f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 20.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1f,
            dx2 = 0.9f,
            dy2 = 2.0f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 16.0f)
          curveToRelative(
            dx1 = 1.1f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = -0.9f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          verticalLineTo(y = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1f,
            dx2 = -0.9f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 10.0f, y = 18.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 16.0f, y = 18.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 9.0f, y = 28.0f)
          horizontalLineToRelative(dx = 14.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -14.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
        }
      }.build()
      .also { _vintageMac = it }
  }

@Suppress("ObjectPropertyName")
private var _vintageMac: ImageVector? = null
