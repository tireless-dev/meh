// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.navigation

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val BpmnLinkOutline: ImageVector
  get() {
    val current = _bpmnLinkOutline
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.BpmnLinkOutline",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 6.0f, y = 8.9999f)
          horizontalLineToRelative(dx = 10.0f)
          verticalLineTo(y = 3.9998f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.5523f,
            dx2 = 0.4479f,
            dy2 = -0.9999f,
            dx3 = 1.0002f,
            dy3 = -0.9998f,
          )
          curveToRelative(
            dx1 = 0.2651f,
            dy1 = 0.0f,
            dx2 = 0.5193f,
            dy2 = 0.1054f,
            dx3 = 0.7068f,
            dy3 = 0.2928f,
          )
          lineToRelative(dx = 12.0f, dy = 12.0002f)
          curveToRelative(
            dx1 = 0.3905f,
            dy1 = 0.3901f,
            dx2 = 0.3907f,
            dy2 = 1.0229f,
            dx3 = 0.0006f,
            dy3 = 1.4134f,
          )
          lineToRelative(dx = -0.0006f, dy = 0.0006f)
          lineToRelative(dx = -12.0f, dy = 12.0002f)
          curveToRelative(
            dx1 = -0.3906f,
            dy1 = 0.3905f,
            dx2 = -1.0237f,
            dy2 = 0.3904f,
            dx3 = -1.4142f,
            dy3 = -0.0002f,
          )
          curveToRelative(
            dx1 = -0.1874f,
            dy1 = -0.1875f,
            dx2 = -0.2927f,
            dy2 = -0.4417f,
            dx3 = -0.2928f,
            dy3 = -0.7068f,
          )
          verticalLineToRelative(dy = -5.0001f)
          horizontalLineTo(x = 6.0f)
          curveToRelative(
            dx1 = -1.104f,
            dy1 = -0.0013f,
            dx2 = -1.9987f,
            dy2 = -0.896f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -10.0001f)
          curveToRelative(
            dx1 = 0.0015f,
            dy1 = -1.104f,
            dx2 = 0.896f,
            dy2 = -1.9985f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 27.5859f, y = 16.0f)
          lineToRelative(dx = -9.5859f, dy = -9.586f)
          verticalLineToRelative(dy = 4.586f)
          horizontalLineTo(x = 6.0f)
          verticalLineToRelative(dy = 10.0001f)
          horizontalLineToRelative(dx = 12.0f)
          verticalLineToRelative(dy = 4.586f)
          reflectiveCurveToRelative(
            dx1 = 9.5859f,
            dy1 = -9.586f,
            dx2 = 9.5859f,
            dy2 = -9.586f,
          )
          close()
        }
      }.build()
      .also { _bpmnLinkOutline = it }
  }

@Suppress("ObjectPropertyName")
private var _bpmnLinkOutline: ImageVector? = null
