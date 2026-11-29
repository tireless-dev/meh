// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.operations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val LocationSwitch: ImageVector
  get() {
    val current = _locationSwitch
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.LocationSwitch",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 16.0f, y = 30.0f)
          lineToRelative(dx = -8.4355f, dy = -9.9487f)
          curveToRelative(
            dx1 = -0.0479f,
            dy1 = -0.0571f,
            dx2 = -0.3481f,
            dy2 = -0.4516f,
            dx3 = -0.3481f,
            dy3 = -0.4516f,
          )
          curveToRelative(
            dx1 = -1.4507f,
            dy1 = -1.9268f,
            dx2 = -2.2163f,
            dy2 = -4.2065f,
            dx3 = -2.2163f,
            dy3 = -6.5998f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -6.0641f,
            dx2 = 4.9346f,
            dy2 = -11.0f,
            dx3 = 11.0f,
            dy3 = -11.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 11.0f,
            dy1 = 4.9359f,
            dx2 = 11.0f,
            dy2 = 11.0f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 2.3933f,
            dx2 = -0.7656f,
            dy2 = 4.673f,
            dx3 = -2.2148f,
            dy3 = 6.5973f,
          )
          lineToRelative(dx = -0.0015f, dy = 0.0024f)
          reflectiveCurveToRelative(
            dx1 = -0.3003f,
            dy1 = 0.3944f,
            dx2 = -0.3447f,
            dy2 = 0.4474f,
          )
          lineToRelative(dx = -8.439f, dy = 9.9528f)
          close()
          moveTo(x = 8.8125f, y = 18.395f)
          curveToRelative(
            dx1 = 0.001f,
            dy1 = 0.0007f,
            dx2 = 0.2334f,
            dy2 = 0.3083f,
            dx3 = 0.2866f,
            dy3 = 0.3744f,
          )
          lineToRelative(dx = 6.9009f, dy = 8.1385f)
          lineToRelative(dx = 6.9102f, dy = -8.1498f)
          curveToRelative(
            dx1 = 0.0439f,
            dy1 = -0.0552f,
            dx2 = 0.2783f,
            dy2 = -0.3649f,
            dx3 = 0.2788f,
            dy3 = -0.3656f,
          )
          curveToRelative(
            dx1 = 1.1851f,
            dy1 = -1.5746f,
            dx2 = 1.811f,
            dy2 = -3.4376f,
            dx3 = 1.811f,
            dy3 = -5.3925f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -4.9615f,
            dx2 = -4.0376f,
            dy2 = -9.0f,
            dx3 = -9.0f,
            dy3 = -9.0f,
          )
          reflectiveCurveTo(
            x1 = 7.0f,
            y1 = 8.0385f,
            x2 = 7.0f,
            y2 = 13.0f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.9559f,
            dx2 = 0.627f,
            dy2 = 3.8199f,
            dx3 = 1.8125f,
            dy3 = 5.395f,
          )
          horizontalLineToRelative(dx = 0.0f)
          close()
          moveTo(x = 17.9918f, y = 21.0f)
          lineToRelative(dx = 4.0f, dy = -4.0f)
          lineToRelative(dx = -4.0f, dy = -4.0f)
          lineToRelative(dx = -1.4199f, dy = 1.41f)
          lineToRelative(dx = 1.5898f, dy = 1.59f)
          horizontalLineToRelative(dx = -8.1617f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 8.1617f)
          lineToRelative(dx = -1.5801f, dy = 1.5801f)
          lineToRelative(dx = 1.4102f, dy = 1.4199f)
          close()
          moveTo(x = 15.42f, y = 12.59f)
          lineToRelative(dx = -1.5898f, dy = -1.5901f)
          horizontalLineToRelative(dx = 8.1699f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -8.1699f)
          lineToRelative(dx = 1.5801f, dy = -1.58f)
          lineToRelative(dx = -1.4102f, dy = -1.42f)
          lineToRelative(dx = -4.0f, dy = 4.0f)
          lineToRelative(dx = 4.0f, dy = 4.0f)
          lineToRelative(dx = 1.4199f, dy = -1.4099f)
          close()
        }
      }.build()
      .also { _locationSwitch = it }
  }

@Suppress("ObjectPropertyName")
private var _locationSwitch: ImageVector? = null
