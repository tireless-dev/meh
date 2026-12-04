// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.tools.technology

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val BuildingElectrical: ImageVector
  get() {
    val current = _buildingElectrical
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.BuildingElectrical",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 26.6074f, y = 30.5146f)
          lineToRelative(dx = -1.7148f, dy = -1.0293f)
          lineToRelative(dx = 2.0908f, dy = -3.4854f)
          horizontalLineToRelative(dx = -5.0f)
          lineToRelative(dx = 3.9092f, dy = -6.5146f)
          lineToRelative(dx = 1.7148f, dy = 1.0293f)
          lineToRelative(dx = -2.0908f, dy = 3.4854f)
          horizontalLineToRelative(dx = 5.0f)
          lineToRelative(dx = -3.9092f, dy = 6.5146f)
          close()
          moveTo(x = 20.0f, y = 30.0f)
          horizontalLineTo(x = 6.0f)
          verticalLineTo(y = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = 0.897f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 16.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.897f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 12.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineTo(y = 4.0f)
          horizontalLineTo(x = 8.0f)
          verticalLineToRelative(dy = 24.0f)
          horizontalLineToRelative(dx = 12.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 20.0f, y = 24.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 4.0f)
          close()
          moveTo(x = 14.0f, y = 24.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 4.0f)
          close()
          moveTo(x = 20.0f, y = 18.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 4.0f)
          close()
          moveTo(x = 14.0f, y = 18.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 4.0f)
          close()
          moveTo(x = 20.0f, y = 12.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 4.0f)
          close()
          moveTo(x = 14.0f, y = 12.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 4.0f)
          close()
        }
      }.build()
      .also { _buildingElectrical = it }
  }

@Suppress("ObjectPropertyName")
private var _buildingElectrical: ImageVector? = null
