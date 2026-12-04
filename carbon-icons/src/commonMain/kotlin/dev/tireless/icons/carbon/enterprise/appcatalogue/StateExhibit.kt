// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.enterprise.appcatalogue

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val StateExhibit: ImageVector
  get() {
    val current = _stateExhibit
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.StateExhibit",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 22.0f, y = 30.0f)
          horizontalLineToRelative(dx = -12.0f)
          curveToRelative(
            dx1 = -4.4111f,
            dy1 = 0.0f,
            dx2 = -8.0f,
            dy2 = -3.5889f,
            dx3 = -8.0f,
            dy3 = -8.0f,
          )
          verticalLineToRelative(dy = -12.0f)
          curveTo(
            x1 = 2.0f,
            y1 = 5.5889f,
            x2 = 5.5889f,
            y2 = 2.0f,
            x3 = 10.0f,
            y3 = 2.0f,
          )
          horizontalLineToRelative(dx = 12.0f)
          curveToRelative(
            dx1 = 4.4111f,
            dy1 = 0.0f,
            dx2 = 8.0f,
            dy2 = 3.5889f,
            dx3 = 8.0f,
            dy3 = 8.0f,
          )
          verticalLineToRelative(dy = 12.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 4.4111f,
            dx2 = -3.5889f,
            dy2 = 8.0f,
            dx3 = -8.0f,
            dy3 = 8.0f,
          )
          close()
          moveTo(x = 10.0f, y = 4.0f)
          curveToRelative(
            dx1 = -3.3086f,
            dy1 = 0.0f,
            dx2 = -6.0f,
            dy2 = 2.6914f,
            dx3 = -6.0f,
            dy3 = 6.0f,
          )
          verticalLineToRelative(dy = 12.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 3.3086f,
            dx2 = 2.6914f,
            dy2 = 6.0f,
            dx3 = 6.0f,
            dy3 = 6.0f,
          )
          horizontalLineToRelative(dx = 12.0f)
          curveToRelative(
            dx1 = 3.3086f,
            dy1 = 0.0f,
            dx2 = 6.0f,
            dy2 = -2.6914f,
            dx3 = 6.0f,
            dy3 = -6.0f,
          )
          verticalLineToRelative(dy = -12.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -3.3086f,
            dx2 = -2.6914f,
            dy2 = -6.0f,
            dx3 = -6.0f,
            dy3 = -6.0f,
          )
          horizontalLineToRelative(dx = -12.0f)
          close()
          moveTo(x = 24.0f, y = 21.0f)
          horizontalLineToRelative(dx = -8.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8076f,
            dx3 = -2.0f,
            dy3 = -1.7998f,
          )
          verticalLineToRelative(dy = -3.1875f)
          lineToRelative(dx = -3.9805f, dy = 3.9902f)
          lineToRelative(dx = -1.416f, dy = -1.4121f)
          lineToRelative(dx = 1.5864f, dy = -1.5908f)
          horizontalLineToRelative(dx = -4.1719f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 4.1719f)
          lineToRelative(dx = -1.5913f, dy = -1.5957f)
          lineToRelative(dx = 1.416f, dy = -1.4121f)
          lineToRelative(dx = 3.9854f, dy = 3.9951f)
          verticalLineToRelative(dy = -3.1875f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.9922f,
            dx2 = 0.897f,
            dy2 = -1.7998f,
            dx3 = 2.0f,
            dy3 = -1.7998f,
          )
          horizontalLineToRelative(dx = 8.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.8076f,
            dx3 = 2.0f,
            dy3 = 1.7998f,
          )
          verticalLineToRelative(dy = 6.4004f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.9922f,
            dx2 = -0.8975f,
            dy2 = 1.7998f,
            dx3 = -2.0f,
            dy3 = 1.7998f,
          )
          close()
          moveTo(x = 16.0f, y = 18.9834f)
          lineToRelative(dx = 8.0f, dy = 0.0166f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = -8.0f)
          verticalLineToRelative(dy = 5.9834f)
          close()
          moveTo(x = 23.0f, y = 17.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
        }
      }.build()
      .also { _stateExhibit = it }
  }

@Suppress("ObjectPropertyName")
private var _stateExhibit: ImageVector? = null
