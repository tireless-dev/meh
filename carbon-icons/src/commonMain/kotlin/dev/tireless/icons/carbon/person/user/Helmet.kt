// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.person.user

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Helmet: ImageVector
  get() {
    val current = _helmet
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.Helmet",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 30.0f, y = 24.0f)
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 2.041f)
          curveToRelative(
            dx1 = -0.0273f,
            dy1 = -0.332f,
            dx2 = -0.041f,
            dy2 = -0.666f,
            dx3 = -0.041f,
            dy3 = -1.0f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -5.0898f,
            dx2 = 3.2534f,
            dy2 = -9.6387f,
            dx3 = 8.0f,
            dy3 = -11.3169f,
          )
          verticalLineToRelative(dy = -0.6831f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = 0.897f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 4.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.897f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 0.6831f)
          curveToRelative(
            dx1 = 4.7471f,
            dy1 = 1.6782f,
            dx2 = 8.0f,
            dy2 = 6.2271f,
            dx3 = 8.0f,
            dy3 = 11.3169f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.334f,
            dx2 = -0.0137f,
            dy2 = 0.668f,
            dx3 = -0.041f,
            dy3 = 1.0f,
          )
          horizontalLineToRelative(dx = 2.041f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 6.0493f, y = 22.0f)
          horizontalLineToRelative(dx = 19.9009f)
          curveToRelative(
            dx1 = 0.0332f,
            dy1 = -0.332f,
            dx2 = 0.0498f,
            dy2 = -0.666f,
            dx3 = 0.0498f,
            dy3 = -1.0f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -3.999f,
            dx2 = -2.4102f,
            dy2 = -7.5977f,
            dx3 = -6.0f,
            dy3 = -9.168f,
          )
          verticalLineToRelative(dy = 7.168f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -10.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = 10.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -7.168f)
          curveToRelative(
            dx1 = -3.5903f,
            dy1 = 1.5703f,
            dx2 = -6.0f,
            dy2 = 5.1689f,
            dx3 = -6.0f,
            dy3 = 9.168f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.334f,
            dx2 = 0.0166f,
            dy2 = 0.6689f,
            dx3 = 0.0493f,
            dy3 = 1.0f,
          )
          close()
        }
      }.build()
      .also { _helmet = it }
  }

@Suppress("ObjectPropertyName")
private var _helmet: ImageVector? = null
