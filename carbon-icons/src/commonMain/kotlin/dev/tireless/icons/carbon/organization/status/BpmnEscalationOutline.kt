// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.status

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val BpmnEscalationOutline: ImageVector
  get() {
    val current = _bpmnEscalationOutline
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.BpmnEscalationOutline",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 26.9999f, y = 27.9998f)
          curveToRelative(
            dx1 = -0.1396f,
            dy1 = 0.0f,
            dx2 = -0.2812f,
            dy2 = -0.0294f,
            dx3 = -0.4141f,
            dy3 = -0.09f,
          )
          lineToRelative(dx = -10.5858f, dy = -4.8204f)
          lineToRelative(dx = -10.5863f, dy = 4.8204f)
          curveToRelative(
            dx1 = -0.3862f,
            dy1 = 0.1761f,
            dx2 = -0.8398f,
            dy2 = 0.0891f,
            dx3 = -1.1338f,
            dy3 = -0.2162f,
          )
          curveToRelative(
            dx1 = -0.2939f,
            dy1 = -0.3063f,
            dx2 = -0.3638f,
            dy2 = -0.7641f,
            dx3 = -0.1743f,
            dy3 = -1.1437f,
          )
          lineTo(x = 15.1055f, y = 4.5092f)
          curveToRelative(
            dx1 = 0.3389f,
            dy1 = -0.679f,
            dx2 = 1.4492f,
            dy2 = -0.679f,
            dx3 = 1.7891f,
            dy3 = 0.0f,
          )
          lineToRelative(dx = 10.9999f, dy = 22.0406f)
          curveToRelative(
            dx1 = 0.1895f,
            dy1 = 0.3796f,
            dx2 = 0.1191f,
            dy2 = 0.8374f,
            dx3 = -0.1748f,
            dy3 = 1.1437f,
          )
          curveToRelative(
            dx1 = -0.1924f,
            dy1 = 0.1996f,
            dx2 = -0.4541f,
            dy2 = 0.3063f,
            dx3 = -0.7197f,
            dy3 = 0.3063f,
          )
          horizontalLineToRelative(dx = 0.0f)
          close()
          moveTo(x = 16.0f, y = 20.9869f)
          curveToRelative(
            dx1 = 0.1416f,
            dy1 = 0.0f,
            dx2 = 0.2822f,
            dy2 = 0.0304f,
            dx3 = 0.4141f,
            dy3 = 0.09f,
          )
          lineToRelative(dx = 8.4286f, dy = 3.8382f)
          lineTo(x = 16.0f, y = 7.1973f)
          lineTo(x = 7.1578f, y = 24.915f)
          lineToRelative(dx = 8.4286f, dy = -3.8382f)
          curveToRelative(
            dx1 = 0.1313f,
            dy1 = -0.0597f,
            dx2 = 0.2725f,
            dy2 = -0.09f,
            dx3 = 0.4136f,
            dy3 = -0.09f,
          )
          close()
        }
      }.build()
      .also { _bpmnEscalationOutline = it }
  }

@Suppress("ObjectPropertyName")
private var _bpmnEscalationOutline: ImageVector? = null
