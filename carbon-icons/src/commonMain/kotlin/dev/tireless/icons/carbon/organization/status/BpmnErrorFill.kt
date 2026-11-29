// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.status

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val BpmnErrorFill: ImageVector
  get() {
    val current = _bpmnErrorFill
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.BpmnErrorFill",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 29.9576f, y = 9.2868f)
          lineToRelative(dx = -5.9999f, dy = 20.0003f)
          curveToRelative(
            dx1 = -0.1016f,
            dy1 = 0.3369f,
            dx2 = -0.3721f,
            dy2 = 0.5967f,
            dx3 = -0.7139f,
            dy3 = 0.6826f,
          )
          curveToRelative(
            dx1 = -0.0811f,
            dy1 = 0.0205f,
            dx2 = -0.1631f,
            dy2 = 0.0303f,
            dx3 = -0.2441f,
            dy3 = 0.0303f,
          )
          curveToRelative(
            dx1 = -0.2617f,
            dy1 = 0.0f,
            dx2 = -0.5176f,
            dy2 = -0.1025f,
            dx3 = -0.707f,
            dy3 = -0.293f,
          )
          lineToRelative(dx = -12.2927f, dy = -12.2932f)
          lineToRelative(dx = -6.2929f, dy = 6.2931f)
          curveToRelative(
            dx1 = -0.3242f,
            dy1 = 0.3223f,
            dx2 = -0.8267f,
            dy2 = 0.3877f,
            dx3 = -1.2197f,
            dy3 = 0.1514f,
          )
          curveToRelative(
            dx1 = -0.3936f,
            dy1 = -0.2344f,
            dx2 = -0.5767f,
            dy2 = -0.707f,
            dx3 = -0.4453f,
            dy3 = -1.1455f,
          )
          lineTo(x = 8.042f, y = 2.7125f)
          curveToRelative(
            dx1 = 0.1011f,
            dy1 = -0.3374f,
            dx2 = 0.3721f,
            dy2 = -0.5967f,
            dx3 = 0.7134f,
            dy3 = -0.6826f,
          )
          curveToRelative(
            dx1 = 0.3408f,
            dy1 = -0.085f,
            dx2 = 0.7026f,
            dy2 = 0.0137f,
            dx3 = 0.9517f,
            dy3 = 0.2627f,
          )
          lineToRelative(dx = 12.2927f, dy = 12.2932f)
          lineToRelative(dx = 6.2929f, dy = -6.2931f)
          curveToRelative(
            dx1 = 0.3242f,
            dy1 = -0.3252f,
            dx2 = 0.8281f,
            dy2 = -0.3853f,
            dx3 = 1.2197f,
            dy3 = -0.1514f,
          )
          curveToRelative(
            dx1 = 0.3936f,
            dy1 = 0.2349f,
            dx2 = 0.5771f,
            dy2 = 0.707f,
            dx3 = 0.4453f,
            dy3 = 1.1455f,
          )
          horizontalLineToRelative(dx = 0.0f)
          close()
        }
      }.build()
      .also { _bpmnErrorFill = it }
  }

@Suppress("ObjectPropertyName")
private var _bpmnErrorFill: ImageVector? = null
