// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.file

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Asm: ImageVector
  get() {
    val current = _asm
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.Asm",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 8.0f, y = 9.0f)
          horizontalLineToRelative(dx = -4.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.897f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 12.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -5.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 5.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -12.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = -0.897f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 4.0f, y = 16.0f)
          verticalLineToRelative(dy = -5.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 5.0f)
          horizontalLineToRelative(dx = -4.0f)
          close()
          moveTo(x = 20.0f, y = 21.0f)
          verticalLineToRelative(dy = -4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = -0.897f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -6.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.897f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.103f,
            dx2 = 0.897f,
            dy2 = 2.0f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 6.0f)
          curveToRelative(
            dx1 = 1.103f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = -0.8975f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 28.0f, y = 9.0f)
          lineToRelative(dx = -1.5151f, dy = 5.0f)
          lineToRelative(dx = -0.4849f, dy = 1.977f)
          lineToRelative(dx = -0.465f, dy = -1.977f)
          lineToRelative(dx = -1.535f, dy = -5.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 14.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -8.0f)
          lineToRelative(dx = -0.1585f, dy = -1.9961f)
          lineToRelative(dx = 0.5797f, dy = 1.9961f)
          lineToRelative(dx = 1.5788f, dy = 4.6262f)
          lineToRelative(dx = 1.5788f, dy = -4.6263f)
          lineToRelative(dx = 0.5801f, dy = -2.0f)
          lineToRelative(dx = -0.1588f, dy = 2.0f)
          verticalLineToRelative(dy = 8.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -14.0f)
          horizontalLineToRelative(dx = -2.0001f)
          close()
        }
      }.build()
      .also { _asm = it }
  }

@Suppress("ObjectPropertyName")
private var _asm: ImageVector? = null
