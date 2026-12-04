// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.operations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val BpmnCompensationOutline: ImageVector
  get() {
    val current = _bpmnCompensationOutline
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.BpmnCompensationOutline",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 29.0f, y = 25.0f)
          curveToRelative(
            dx1 = -0.1943f,
            dy1 = 0.0f,
            dx2 = -0.3877f,
            dy2 = -0.0566f,
            dx3 = -0.5547f,
            dy3 = -0.168f,
          )
          lineToRelative(dx = -12.0f, dy = -8.0f)
          curveToRelative(
            dx1 = -0.2783f,
            dy1 = -0.1855f,
            dx2 = -0.4453f,
            dy2 = -0.498f,
            dx3 = -0.4453f,
            dy3 = -0.832f,
          )
          verticalLineToRelative(dy = 8.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.3691f,
            dx2 = -0.2031f,
            dy2 = 0.708f,
            dx3 = -0.5283f,
            dy3 = 0.8818f,
          )
          curveToRelative(
            dx1 = -0.3247f,
            dy1 = 0.1729f,
            dx2 = -0.7197f,
            dy2 = 0.1543f,
            dx3 = -1.0264f,
            dy3 = -0.0498f,
          )
          lineTo(x = 2.4453f, y = 16.832f)
          curveToRelative(
            dx1 = -0.2783f,
            dy1 = -0.1855f,
            dx2 = -0.4453f,
            dy2 = -0.498f,
            dx3 = -0.4453f,
            dy3 = -0.832f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.3345f,
            dx2 = 0.167f,
            dy2 = -0.6465f,
            dx3 = 0.4453f,
            dy3 = -0.832f,
          )
          lineTo(x = 14.4453f, y = 7.168f)
          curveToRelative(
            dx1 = 0.3066f,
            dy1 = -0.2041f,
            dx2 = 0.7017f,
            dy2 = -0.2236f,
            dx3 = 1.0264f,
            dy3 = -0.0498f,
          )
          curveToRelative(
            dx1 = 0.3252f,
            dy1 = 0.1743f,
            dx2 = 0.5283f,
            dy2 = 0.5132f,
            dx3 = 0.5283f,
            dy3 = 0.8818f,
          )
          verticalLineToRelative(dy = 8.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.3345f,
            dx2 = 0.167f,
            dy2 = -0.6465f,
            dx3 = 0.4453f,
            dy3 = -0.832f,
          )
          lineToRelative(dx = 12.0f, dy = -8.0f)
          curveToRelative(
            dx1 = 0.3057f,
            dy1 = -0.2046f,
            dx2 = 0.7021f,
            dy2 = -0.2241f,
            dx3 = 1.0264f,
            dy3 = -0.0498f,
          )
          curveToRelative(
            dx1 = 0.3252f,
            dy1 = 0.1743f,
            dx2 = 0.5283f,
            dy2 = 0.5132f,
            dx3 = 0.5283f,
            dy3 = 0.8818f,
          )
          verticalLineToRelative(dy = 16.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.3691f,
            dx2 = -0.2031f,
            dy2 = 0.708f,
            dx3 = -0.5283f,
            dy3 = 0.8818f,
          )
          curveToRelative(
            dx1 = -0.1475f,
            dy1 = 0.0791f,
            dx2 = -0.3096f,
            dy2 = 0.1182f,
            dx3 = -0.4717f,
            dy3 = 0.1182f,
          )
          close()
          moveTo(x = 18.8027f, y = 16.0f)
          lineToRelative(dx = 9.1973f, dy = 6.1318f)
          verticalLineToRelative(dy = -12.2632f)
          lineToRelative(dx = -9.1973f, dy = 6.1313f)
          close()
          moveTo(x = 4.8027f, y = 16.0f)
          lineToRelative(dx = 9.1973f, dy = 6.1318f)
          verticalLineToRelative(dy = -12.2632f)
          lineToRelative(dx = -9.1973f, dy = 6.1313f)
          close()
        }
      }.build()
      .also { _bpmnCompensationOutline = it }
  }

@Suppress("ObjectPropertyName")
private var _bpmnCompensationOutline: ImageVector? = null
