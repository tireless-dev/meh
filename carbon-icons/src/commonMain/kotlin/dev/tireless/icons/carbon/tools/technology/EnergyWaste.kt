// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.tools.technology

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val EnergyWaste: ImageVector
  get() {
    val current = _energyWaste
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.EnergyWaste",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 26.0f, y = 30.0f)
          horizontalLineTo(x = 6.0f)
          verticalLineTo(y = 8.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 24.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 22.0f)
          close()
          moveTo(x = 8.0f, y = 28.0f)
          horizontalLineToRelative(dx = 16.0f)
          verticalLineTo(y = 8.0f)
          horizontalLineTo(x = 8.0f)
          verticalLineToRelative(dy = 20.0f)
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
          moveTo(x = 20.0f, y = 4.0f)
          horizontalLineToRelative(dx = -8.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 8.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
        }
      }.build()
      .also { _energyWaste = it }
  }

@Suppress("ObjectPropertyName")
private var _energyWaste: ImageVector? = null
