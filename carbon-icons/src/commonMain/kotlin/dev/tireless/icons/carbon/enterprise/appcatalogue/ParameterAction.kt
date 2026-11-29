// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.enterprise.appcatalogue

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ParameterAction: ImageVector
  get() {
    val current = _parameterAction
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ParameterAction",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 16.0f, y = 29.0f)
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 13.0f)
          verticalLineTo(y = 5.0f)
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 14.0f)
          curveToRelative(
            dx1 = 0.5522f,
            dy1 = 0.0f,
            dx2 = 1.0f,
            dy2 = 0.4478f,
            dx3 = 1.0f,
            dy3 = 1.0f,
          )
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = 9.0f)
          curveToRelative(
            dx1 = 0.5527f,
            dy1 = 0.0f,
            dx2 = 1.0f,
            dy2 = 0.4478f,
            dx3 = 1.0f,
            dy3 = 1.0f,
          )
          verticalLineToRelative(dy = 10.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.5527f,
            dx2 = -0.4473f,
            dy2 = 1.0f,
            dx3 = -1.0f,
            dy3 = 1.0f,
          )
          horizontalLineToRelative(dx = -9.0f)
          verticalLineToRelative(dy = 6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.5527f,
            dx2 = -0.4478f,
            dy2 = 1.0f,
            dx3 = -1.0f,
            dy3 = 1.0f,
          )
          close()
          moveTo(x = 17.0f, y = 20.0f)
          horizontalLineToRelative(dx = 8.0f)
          verticalLineToRelative(dy = -8.0f)
          horizontalLineToRelative(dx = -8.0f)
          verticalLineToRelative(dy = 8.0f)
          close()
        }
      }.build()
      .also { _parameterAction = it }
  }

@Suppress("ObjectPropertyName")
private var _parameterAction: ImageVector? = null
