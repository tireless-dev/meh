// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.operations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val TildeLarge: ImageVector
  get() {
    val current = _tildeLarge
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.TildeLarge",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 21.208f, y = 18.9814f)
          curveToRelative(
            dx1 = -2.127f,
            dy1 = 0.0f,
            dx2 = -4.0459f,
            dy2 = -0.998f,
            dx3 = -5.7681f,
            dy3 = -2.1636f,
          )
          curveToRelative(
            dx1 = -4.896f,
            dy1 = -3.3105f,
            dx2 = -7.396f,
            dy2 = -1.4707f,
            dx3 = -9.7295f,
            dy3 = 0.8862f,
          )
          lineToRelative(dx = -1.4209f, dy = -1.4077f)
          curveToRelative(
            dx1 = 2.7676f,
            dy1 = -2.7935f,
            dx2 = 6.3901f,
            dy2 = -5.1123f,
            dx3 = 12.2705f,
            dy3 = -1.1348f,
          )
          curveToRelative(
            dx1 = 3.3022f,
            dy1 = 2.2329f,
            dx2 = 6.0815f,
            dy2 = 2.8696f,
            dx3 = 9.7241f,
            dy3 = -0.8604f,
          )
          lineToRelative(dx = 1.4316f, dy = 1.3975f)
          curveToRelative(
            dx1 = -2.3574f,
            dy1 = 2.4136f,
            dx2 = -4.5234f,
            dy2 = 3.2827f,
            dx3 = -6.5078f,
            dy3 = 3.2827f,
          )
          close()
        }
      }.build()
      .also { _tildeLarge = it }
  }

@Suppress("ObjectPropertyName")
private var _tildeLarge: ImageVector? = null
