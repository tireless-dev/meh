// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.systems

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val GatewayInclusive: ImageVector
  get() {
    val current = _gatewayInclusive
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.GatewayInclusive",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 16.0f, y = 31.0f)
          curveToRelative(
            dx1 = -0.2559f,
            dy1 = 0.0f,
            dx2 = -0.5117f,
            dy2 = -0.0977f,
            dx3 = -0.707f,
            dy3 = -0.293f,
          )
          lineTo(x = 1.293f, y = 16.707f)
          curveToRelative(
            dx1 = -0.3906f,
            dy1 = -0.3906f,
            dx2 = -0.3906f,
            dy2 = -1.0234f,
            dx3 = 0.0f,
            dy3 = -1.4141f,
          )
          lineTo(x = 15.293f, y = 1.293f)
          curveToRelative(
            dx1 = 0.3906f,
            dy1 = -0.3906f,
            dx2 = 1.0234f,
            dy2 = -0.3906f,
            dx3 = 1.4141f,
            dy3 = 0.0f,
          )
          lineToRelative(dx = 14.0f, dy = 14.0f)
          curveToRelative(
            dx1 = 0.3906f,
            dy1 = 0.3906f,
            dx2 = 0.3906f,
            dy2 = 1.0234f,
            dx3 = 0.0f,
            dy3 = 1.4141f,
          )
          lineToRelative(dx = -14.0f, dy = 14.0f)
          curveToRelative(
            dx1 = -0.1953f,
            dy1 = 0.1953f,
            dx2 = -0.4512f,
            dy2 = 0.293f,
            dx3 = -0.707f,
            dy3 = 0.293f,
          )
          close()
          moveTo(x = 3.4141f, y = 16.0f)
          lineToRelative(dx = 12.5859f, dy = 12.5859f)
          lineToRelative(dx = 12.5859f, dy = -12.5859f)
          lineTo(x = 16.0f, y = 3.4141f)
          lineTo(x = 3.4141f, y = 16.0f)
          close()
          moveTo(x = 16.0f, y = 21.0f)
          curveToRelative(
            dx1 = -2.7568f,
            dy1 = 0.0f,
            dx2 = -5.0f,
            dy2 = -2.2432f,
            dx3 = -5.0f,
            dy3 = -5.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 2.2432f,
            dy1 = -5.0f,
            dx2 = 5.0f,
            dy2 = -5.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 5.0f,
            dy1 = 2.2432f,
            dx2 = 5.0f,
            dy2 = 5.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -2.2432f,
            dy1 = 5.0f,
            dx2 = -5.0f,
            dy2 = 5.0f,
          )
          close()
          moveTo(x = 16.0f, y = 13.0f)
          curveToRelative(
            dx1 = -1.6543f,
            dy1 = 0.0f,
            dx2 = -3.0f,
            dy2 = 1.3457f,
            dx3 = -3.0f,
            dy3 = 3.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.3457f,
            dy1 = 3.0f,
            dx2 = 3.0f,
            dy2 = 3.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 3.0f,
            dy1 = -1.3457f,
            dx2 = 3.0f,
            dy2 = -3.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -1.3457f,
            dy1 = -3.0f,
            dx2 = -3.0f,
            dy2 = -3.0f,
          )
          close()
        }
      }.build()
      .also { _gatewayInclusive = it }
  }

@Suppress("ObjectPropertyName")
private var _gatewayInclusive: ImageVector? = null
