// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.systems

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AddServer: ImageVector
  get() {
    val current = _addServer
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.AddServer",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 23.0f, y = 30.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = 6.0f)
          close()
          moveTo(x = 13.0f, y = 28.0f)
          horizontalLineTo(x = 5.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8975f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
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
          verticalLineToRelative(dy = 8.0f)
          horizontalLineTo(x = 5.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = 8.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineTo(x = 5.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = 8.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 5.0f, y = 10.0f)
          horizontalLineToRelative(dx = 16.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineTo(x = 5.0f)
          verticalLineToRelative(dy = 6.0f)
          close()
          moveTo(x = 8.0f, y = 6.0f)
          curveToRelative(
            dx1 = -0.5523f,
            dy1 = 0.0f,
            dx2 = -1.0f,
            dy2 = 0.4477f,
            dx3 = -1.0f,
            dy3 = 1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.4477f,
            dy1 = 1.0f,
            dx2 = 1.0f,
            dy2 = 1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.0f,
            dy1 = -0.4477f,
            dx2 = 1.0f,
            dy2 = -1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -0.4477f,
            dy1 = -1.0f,
            dx2 = -1.0f,
            dy2 = -1.0f,
          )
          close()
          moveTo(x = 8.0f, y = 14.0f)
          curveToRelative(
            dx1 = -0.5523f,
            dy1 = 0.0f,
            dx2 = -1.0f,
            dy2 = 0.4477f,
            dx3 = -1.0f,
            dy3 = 1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.4477f,
            dy1 = 1.0f,
            dx2 = 1.0f,
            dy2 = 1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.0f,
            dy1 = -0.4477f,
            dx2 = 1.0f,
            dy2 = -1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -0.4477f,
            dy1 = -1.0f,
            dx2 = -1.0f,
            dy2 = -1.0f,
          )
          close()
          moveTo(x = 8.0f, y = 22.0f)
          curveToRelative(
            dx1 = -0.5523f,
            dy1 = 0.0f,
            dx2 = -1.0f,
            dy2 = 0.4477f,
            dx3 = -1.0f,
            dy3 = 1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.4477f,
            dy1 = 1.0f,
            dx2 = 1.0f,
            dy2 = 1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.0f,
            dy1 = -0.4477f,
            dx2 = 1.0f,
            dy2 = -1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -0.4477f,
            dy1 = -1.0f,
            dx2 = -1.0f,
            dy2 = -1.0f,
          )
          close()
        }
      }.build()
      .also { _addServer = it }
  }

@Suppress("ObjectPropertyName")
private var _addServer: ImageVector? = null
