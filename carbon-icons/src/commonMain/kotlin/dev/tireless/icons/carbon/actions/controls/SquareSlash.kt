// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.controls

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val SquareSlash: ImageVector
  get() {
    val current = _squareSlash
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.SquareSlash",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 26.0f, y = 28.0f)
          horizontalLineTo(x = 6.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8975f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineTo(y = 6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = 0.897f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 20.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.897f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 20.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = -0.8975f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 6.0f, y = 6.0f)
          verticalLineToRelative(dy = 20.0f)
          horizontalLineToRelative(dx = 20.002f)
          lineToRelative(dx = -0.002f, dy = -20.0f)
          horizontalLineTo(x = 6.0f)
          close()
          moveTo(x = 12.8682f, y = 23.4961f)
          lineToRelative(dx = -1.7363f, dy = -0.9922f)
          lineToRelative(dx = 8.0f, dy = -14.0f)
          lineToRelative(dx = 1.7363f, dy = 0.9922f)
          lineToRelative(dx = -8.0f, dy = 14.0f)
          close()
        }
      }.build()
      .also { _squareSlash = it }
  }

@Suppress("ObjectPropertyName")
private var _squareSlash: ImageVector? = null
