// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val CurvedLineSolid: ImageVector
  get() {
    val current = _curvedLineSolid
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.CurvedLineSolid",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 29.9883f, y = 30.0f)
          lineToRelative(dx = -1.992f, dy = -0.115f)
          curveToRelative(
            dx1 = 0.0088f,
            dy1 = -0.1501f,
            dx2 = 0.0078f,
            dy2 = -0.3007f,
            dx3 = 0.0078f,
            dy3 = -0.4512f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -14.0263f,
            dx2 = -11.4111f,
            dy2 = -25.4379f,
            dx3 = -25.4379f,
            dy3 = -25.4379f,
          )
          curveToRelative(
            dx1 = -0.154f,
            dy1 = -0.0034f,
            dx2 = -0.3011f,
            dy2 = -0.001f,
            dx3 = -0.4512f,
            dy3 = 0.0083f,
          )
          lineToRelative(dx = -0.115f, dy = -1.993f)
          curveToRelative(
            dx1 = 0.1891f,
            dy1 = -0.0107f,
            dx2 = 0.3772f,
            dy2 = -0.0112f,
            dx3 = 0.5662f,
            dy3 = -0.0112f,
          )
          curveToRelative(
            dx1 = 15.1271f,
            dy1 = 0.0f,
            dx2 = 27.4338f,
            dy2 = 12.3067f,
            dx3 = 27.4338f,
            dy3 = 27.4338f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.1886f,
            dx2 = -0.001f,
            dy2 = 0.3772f,
            dx3 = -0.0117f,
            dy3 = 0.5662f,
          )
          close()
        }
      }.build()
      .also { _curvedLineSolid = it }
  }

@Suppress("ObjectPropertyName")
private var _curvedLineSolid: ImageVector? = null
