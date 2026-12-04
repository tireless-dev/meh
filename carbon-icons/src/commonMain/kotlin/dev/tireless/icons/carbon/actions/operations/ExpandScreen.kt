// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.operations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ExpandScreen: ImageVector
  get() {
    val current = _expandScreen
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ExpandScreen",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 28.0f, y = 28.0f)
          horizontalLineToRelative(dx = -11.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8975f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1025f,
            dx2 = 0.897f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 11.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.8975f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = -0.8975f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 17.0f, y = 20.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = 11.002f)
          lineToRelative(dx = -0.002f, dy = -6.0f)
          horizontalLineToRelative(dx = -11.0f)
          close()
          moveTo(x = 13.0f, y = 20.0f)
          horizontalLineTo(x = 4.0f)
          verticalLineTo(y = 7.0f)
          horizontalLineToRelative(dx = 22.0f)
          verticalLineToRelative(dy = 9.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineTo(y = 7.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = -0.8975f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          horizontalLineTo(x = 4.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.897f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 13.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = 0.897f,
            dy2 = 2.0f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 9.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 7.9999f, y = 15.9999f)
          verticalLineToRelative(dy = -3.586f)
          lineToRelative(dx = 4.293f, dy = 4.293f)
          lineToRelative(dx = 1.414f, dy = -1.414f)
          lineToRelative(dx = -4.293f, dy = -4.293f)
          horizontalLineToRelative(dx = 3.586f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -7.0f)
          verticalLineToRelative(dy = 7.0f)
          horizontalLineToRelative(dx = 2.0f)
          close()
        }
      }.build()
      .also { _expandScreen = it }
  }

@Suppress("ObjectPropertyName")
private var _expandScreen: ImageVector? = null
