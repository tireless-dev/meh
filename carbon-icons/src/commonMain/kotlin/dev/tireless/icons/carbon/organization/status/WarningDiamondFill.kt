// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.status

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val WarningDiamondFill: ImageVector
  get() {
    val current = _warningDiamondFill
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.WarningDiamondFill",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 14.5858f, y = 2.6042f)
          lineTo(x = 2.6042f, y = 14.5858f)
          curveToRelative(
            dx1 = -0.781f,
            dy1 = 0.781f,
            dx2 = -0.781f,
            dy2 = 2.0474f,
            dx3 = 0.0f,
            dy3 = 2.8284f,
          )
          lineToRelative(dx = 11.9816f, dy = 11.9816f)
          curveToRelative(
            dx1 = 0.781f,
            dy1 = 0.781f,
            dx2 = 2.0474f,
            dy2 = 0.781f,
            dx3 = 2.8284f,
            dy3 = 0.0f,
          )
          lineToRelative(dx = 11.9816f, dy = -11.9816f)
          curveToRelative(
            dx1 = 0.781f,
            dy1 = -0.781f,
            dx2 = 0.781f,
            dy2 = -2.0474f,
            dx3 = 0.0f,
            dy3 = -2.8284f,
          )
          lineTo(x = 17.4142f, y = 2.6042f)
          curveToRelative(
            dx1 = -0.781f,
            dy1 = -0.781f,
            dx2 = -2.0474f,
            dy2 = -0.781f,
            dx3 = -2.8284f,
            dy3 = 0.0f,
          )
          close()
          moveTo(x = 15.0f, y = 9.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 9.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -9.0f)
          close()
          moveTo(x = 16.0f, y = 23.0f)
          curveToRelative(
            dx1 = -0.83f,
            dy1 = 0.0f,
            dx2 = -1.5f,
            dy2 = -0.67f,
            dx3 = -1.5f,
            dy3 = -1.5f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.67f,
            dy1 = -1.5f,
            dx2 = 1.5f,
            dy2 = -1.5f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.5f,
            dy1 = 0.67f,
            dx2 = 1.5f,
            dy2 = 1.5f,
          )
          reflectiveCurveToRelative(
            dx1 = -0.67f,
            dy1 = 1.5f,
            dx2 = -1.5f,
            dy2 = 1.5f,
          )
          close()
        }
      }.build()
      .also { _warningDiamondFill = it }
  }

@Suppress("ObjectPropertyName")
private var _warningDiamondFill: ImageVector? = null
