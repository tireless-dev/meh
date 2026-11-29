// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.enterprise.appcatalogue

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val StateDefinition: ImageVector
  get() {
    val current = _stateDefinition
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.StateDefinition",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 28.0f, y = 27.0f)
          horizontalLineTo(x = 4.0f)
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
          horizontalLineToRelative(dx = 24.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.897f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 18.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = -0.8975f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 4.0f, y = 7.0f)
          horizontalLineToRelative(dx = -0.0015f)
          lineToRelative(dx = 0.0015f, dy = 18.0f)
          horizontalLineToRelative(dx = 24.0f)
          verticalLineTo(y = 7.0f)
          horizontalLineTo(x = 4.0f)
          close()
          moveTo(x = 26.0f, y = 12.0f)
          horizontalLineTo(x = 6.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 20.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
        }
      }.build()
      .also { _stateDefinition = it }
  }

@Suppress("ObjectPropertyName")
private var _stateDefinition: ImageVector? = null
