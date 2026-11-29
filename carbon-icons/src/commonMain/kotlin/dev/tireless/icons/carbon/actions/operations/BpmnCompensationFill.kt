// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.operations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val BpmnCompensationFill: ImageVector
  get() {
    val current = _bpmnCompensationFill
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.BpmnCompensationFill",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 16.0f, y = 8.0f)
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
          close()
          moveTo(x = 29.4717f, y = 7.1182f)
          curveToRelative(
            dx1 = -0.3242f,
            dy1 = -0.1743f,
            dx2 = -0.7207f,
            dy2 = -0.1548f,
            dx3 = -1.0264f,
            dy3 = 0.0498f,
          )
          lineToRelative(dx = -12.0f, dy = 8.0f)
          curveToRelative(
            dx1 = -0.2783f,
            dy1 = 0.1855f,
            dx2 = -0.4453f,
            dy2 = 0.4976f,
            dx3 = -0.4453f,
            dy3 = 0.832f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.334f,
            dx2 = 0.167f,
            dy2 = 0.6465f,
            dx3 = 0.4453f,
            dy3 = 0.832f,
          )
          lineToRelative(dx = 12.0f, dy = 8.0f)
          curveToRelative(
            dx1 = 0.167f,
            dy1 = 0.1113f,
            dx2 = 0.3604f,
            dy2 = 0.168f,
            dx3 = 0.5547f,
            dy3 = 0.168f,
          )
          curveToRelative(
            dx1 = 0.1621f,
            dy1 = 0.0f,
            dx2 = 0.3242f,
            dy2 = -0.0391f,
            dx3 = 0.4717f,
            dy3 = -0.1182f,
          )
          curveToRelative(
            dx1 = 0.3252f,
            dy1 = -0.1738f,
            dx2 = 0.5283f,
            dy2 = -0.5127f,
            dx3 = 0.5283f,
            dy3 = -0.8818f,
          )
          verticalLineTo(y = 8.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.3687f,
            dx2 = -0.2031f,
            dy2 = -0.7075f,
            dx3 = -0.5283f,
            dy3 = -0.8818f,
          )
          close()
        }
      }.build()
      .also { _bpmnCompensationFill = it }
  }

@Suppress("ObjectPropertyName")
private var _bpmnCompensationFill: ImageVector? = null
