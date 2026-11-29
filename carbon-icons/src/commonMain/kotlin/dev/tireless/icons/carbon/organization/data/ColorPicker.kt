// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ColorPicker: ImageVector
  get() {
    val current = _colorPicker
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ColorPicker",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 2.0f, y = 27.0f)
          horizontalLineTo(x = 5.0f)
          verticalLineTo(y = 30.0f)
          horizontalLineTo(x = 2.0f)
          close()
        }
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 29.7092f, y = 7.3007f)
          verticalLineToRelative(dy = -0.01f)
          lineToRelative(dx = -4.9999f, dy = -4.9999f)
          curveToRelative(
            dx1 = -0.3901f,
            dy1 = -0.3877f,
            dx2 = -1.0199f,
            dy2 = -0.3877f,
            dx3 = -1.41f,
            dy3 = 0.0f,
          )
          lineToRelative(dx = -3.2999f, dy = 3.2999f)
          lineToRelative(dx = -1.2899f, dy = -1.3f)
          lineToRelative(dx = -1.42f, dy = 1.4199f)
          lineToRelative(dx = 1.3f, dy = 1.2899f)
          lineToRelative(dx = -10.2998f, dy = 10.2898f)
          curveToRelative(
            dx1 = -0.1871f,
            dy1 = 0.1887f,
            dx2 = -0.2915f,
            dy2 = 0.4442f,
            dx3 = -0.29f,
            dy3 = 0.7099f,
          )
          verticalLineToRelative(dy = 1.59f)
          lineToRelative(dx = -2.7099f, dy = 2.6999f)
          curveToRelative(
            dx1 = -0.3877f,
            dy1 = 0.39f,
            dx2 = -0.3877f,
            dy2 = 1.0199f,
            dx3 = 0.0f,
            dy3 = 1.4099f,
          )
          lineToRelative(dx = 2.9999f, dy = 2.9999f)
          curveToRelative(
            dx1 = 0.3901f,
            dy1 = 0.3877f,
            dx2 = 1.0199f,
            dy2 = 0.3877f,
            dx3 = 1.41f,
            dy3 = 0.0f,
          )
          lineToRelative(dx = 2.7099f, dy = -2.6999f)
          horizontalLineToRelative(dx = 1.59f)
          curveToRelative(
            dx1 = 0.2658f,
            dy1 = 0.0016f,
            dx2 = 0.5213f,
            dy2 = -0.1028f,
            dx3 = 0.71f,
            dy3 = -0.29f,
          )
          lineToRelative(dx = 10.2897f, dy = -10.2997f)
          lineToRelative(dx = 1.2899f, dy = 1.3f)
          lineToRelative(dx = 1.42f, dy = -1.4199f)
          lineToRelative(dx = -1.3f, dy = -1.29f)
          lineToRelative(dx = 3.3f, dy = -3.2899f)
          curveToRelative(
            dx1 = 0.3877f,
            dy1 = -0.39f,
            dx2 = 0.3877f,
            dy2 = -1.0199f,
            dx3 = 0.0f,
            dy3 = -1.4099f,
          )
          horizontalLineToRelative(dx = 0.0f)
          close()
          moveTo(x = 19.5933f, y = 15.9966f)
          horizontalLineToRelative(dx = -7.1798f)
          lineToRelative(dx = 7.586f, dy = -7.586f)
          lineToRelative(dx = 3.5899f, dy = 3.5899f)
          lineToRelative(dx = -3.9962f, dy = 3.9962f)
          horizontalLineToRelative(dx = 0.0f)
          close()
          moveTo(x = 24.9993f, y = 10.5905f)
          lineToRelative(dx = -3.5899f, dy = -3.5899f)
          lineToRelative(dx = 2.59f, dy = -2.5899f)
          lineToRelative(dx = 3.5899f, dy = 3.5899f)
          lineToRelative(dx = -2.59f, dy = 2.59f)
          horizontalLineToRelative(dx = 0.0f)
          close()
        }
      }.build()
      .also { _colorPicker = it }
  }

@Suppress("ObjectPropertyName")
private var _colorPicker: ImageVector? = null
