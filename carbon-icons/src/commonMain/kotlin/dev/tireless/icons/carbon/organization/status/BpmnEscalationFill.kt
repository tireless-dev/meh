// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.status

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val BpmnEscalationFill: ImageVector
  get() {
    val current = _bpmnEscalationFill
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.BpmnEscalationFill",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 27.6961f, y = 27.6173f)
          curveToRelative(
            dx1 = -0.1999f,
            dy1 = 0.1999f,
            dx2 = -0.4998f,
            dy2 = 0.2999f,
            dx3 = -0.6998f,
            dy3 = 0.2999f,
          )
          horizontalLineToRelative(dx = -0.3999f)
          lineToRelative(dx = -10.5964f, dy = -4.8984f)
          lineToRelative(dx = -10.5964f, dy = 4.8984f)
          curveToRelative(
            dx1 = -0.3999f,
            dy1 = 0.1999f,
            dx2 = -0.7997f,
            dy2 = 0.0f,
            dx3 = -1.0996f,
            dy3 = -0.1999f,
          )
          curveToRelative(
            dx1 = -0.2999f,
            dy1 = -0.2999f,
            dx2 = -0.3999f,
            dy2 = -0.7997f,
            dx3 = -0.1999f,
            dy3 = -1.0996f,
          )
          lineTo(x = 15.1003f, y = 4.5248f)
          curveToRelative(
            dx1 = 0.2999f,
            dy1 = -0.6998f,
            dx2 = 1.4995f,
            dy2 = -0.6998f,
            dx3 = 1.7994f,
            dy3 = 0.0f,
          )
          lineToRelative(dx = 10.9963f, dy = 21.9928f)
          curveToRelative(
            dx1 = 0.1999f,
            dy1 = 0.3999f,
            dx2 = 0.1f,
            dy2 = 0.7997f,
            dx3 = -0.1999f,
            dy3 = 1.0996f,
          )
          close()
        }
      }.build()
      .also { _bpmnEscalationFill = it }
  }

@Suppress("ObjectPropertyName")
private var _bpmnEscalationFill: ImageVector? = null
