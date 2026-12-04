// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.file

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val EnergyReport: ImageVector
  get() {
    val current = _energyReport
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.EnergyReport",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 25.0f, y = 30.0f)
          horizontalLineTo(x = 7.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8975f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineTo(y = 7.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = 0.897f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = -1.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = 0.897f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 8.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.897f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 1.0f)
          horizontalLineToRelative(dx = 3.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.897f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 21.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = -0.8975f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 7.0f, y = 7.0f)
          verticalLineToRelative(dy = 21.0f)
          horizontalLineToRelative(dx = 18.0f)
          verticalLineTo(y = 7.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = -12.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = -3.0f)
          close()
          moveTo(x = 12.0f, y = 8.0f)
          horizontalLineToRelative(dx = 8.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = -8.0f)
          verticalLineToRelative(dy = 4.0f)
          close()
          moveTo(x = 16.3574f, y = 23.5146f)
          lineToRelative(dx = -1.7148f, dy = -1.0293f)
          lineToRelative(dx = 2.0913f, dy = -3.4854f)
          horizontalLineToRelative(dx = -5.0f)
          lineToRelative(dx = 3.9087f, dy = -6.5146f)
          lineToRelative(dx = 1.7148f, dy = 1.0293f)
          lineToRelative(dx = -2.0913f, dy = 3.4854f)
          horizontalLineToRelative(dx = 5.0005f)
          lineToRelative(dx = -3.9092f, dy = 6.5146f)
          close()
        }
      }.build()
      .also { _energyReport = it }
  }

@Suppress("ObjectPropertyName")
private var _energyReport: ImageVector? = null
