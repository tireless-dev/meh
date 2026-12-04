// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.tools.technology

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Socket: ImageVector
  get() {
    val current = _socket
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.Socket",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 29.0f, y = 30.0f)
          horizontalLineTo(x = 3.0f)
          curveToRelative(
            dx1 = -0.5522f,
            dy1 = 0.0f,
            dx2 = -1.0f,
            dy2 = -0.4473f,
            dx3 = -1.0f,
            dy3 = -1.0f,
          )
          verticalLineTo(y = 3.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.5522f,
            dx2 = 0.4478f,
            dy2 = -1.0f,
            dx3 = 1.0f,
            dy3 = -1.0f,
          )
          horizontalLineToRelative(dx = 26.0f)
          curveToRelative(
            dx1 = 0.5527f,
            dy1 = 0.0f,
            dx2 = 1.0f,
            dy2 = 0.4478f,
            dx3 = 1.0f,
            dy3 = 1.0f,
          )
          verticalLineToRelative(dy = 26.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.5527f,
            dx2 = -0.4473f,
            dy2 = 1.0f,
            dx3 = -1.0f,
            dy3 = 1.0f,
          )
          close()
          moveTo(x = 4.0f, y = 28.0f)
          horizontalLineToRelative(dx = 24.0f)
          verticalLineTo(y = 4.0f)
          horizontalLineTo(x = 4.0f)
          verticalLineToRelative(dy = 24.0f)
          close()
          moveTo(x = 16.0f, y = 26.0f)
          curveToRelative(
            dx1 = -5.5142f,
            dy1 = 0.0f,
            dx2 = -10.0f,
            dy2 = -4.4863f,
            dx3 = -10.0f,
            dy3 = -10.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 4.4858f,
            dy1 = -10.0f,
            dx2 = 10.0f,
            dy2 = -10.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 10.0f,
            dy1 = 4.4858f,
            dx2 = 10.0f,
            dy2 = 10.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -4.4863f,
            dy1 = 10.0f,
            dx2 = -10.0f,
            dy2 = 10.0f,
          )
          close()
          moveTo(x = 16.0f, y = 8.0f)
          curveToRelative(
            dx1 = -4.4111f,
            dy1 = 0.0f,
            dx2 = -8.0f,
            dy2 = 3.5889f,
            dx3 = -8.0f,
            dy3 = 8.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 3.5889f,
            dy1 = 8.0f,
            dx2 = 8.0f,
            dy2 = 8.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 8.0f,
            dy1 = -3.5889f,
            dx2 = 8.0f,
            dy2 = -8.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -3.5889f,
            dy1 = -8.0f,
            dx2 = -8.0f,
            dy2 = -8.0f,
          )
          close()
          moveTo(x = 13.5f, y = 16.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.8284f,
            dx2 = -0.6716f,
            dy2 = -1.5f,
            dx3 = -1.5f,
            dy3 = -1.5f,
          )
          reflectiveCurveToRelative(
            dx1 = -1.5f,
            dy1 = 0.6716f,
            dx2 = -1.5f,
            dy2 = 1.5f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.6716f,
            dy1 = 1.5f,
            dx2 = 1.5f,
            dy2 = 1.5f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.5f,
            dy1 = -0.6716f,
            dx2 = 1.5f,
            dy2 = -1.5f,
          )
          close()
          moveTo(x = 21.5f, y = 16.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.8284f,
            dx2 = -0.6716f,
            dy2 = -1.5f,
            dx3 = -1.5f,
            dy3 = -1.5f,
          )
          reflectiveCurveToRelative(
            dx1 = -1.5f,
            dy1 = 0.6716f,
            dx2 = -1.5f,
            dy2 = 1.5f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.6716f,
            dy1 = 1.5f,
            dx2 = 1.5f,
            dy2 = 1.5f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.5f,
            dy1 = -0.6716f,
            dx2 = 1.5f,
            dy2 = -1.5f,
          )
          close()
        }
      }.build()
      .also { _socket = it }
  }

@Suppress("ObjectPropertyName")
private var _socket: ImageVector? = null
