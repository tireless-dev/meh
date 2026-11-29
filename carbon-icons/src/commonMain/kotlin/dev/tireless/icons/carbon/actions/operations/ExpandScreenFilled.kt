// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.operations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ExpandScreenFilled: ImageVector
  get() {
    val current = _expandScreenFilled
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ExpandScreenFilled",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 17.0f, y = 18.0f)
          horizontalLineToRelative(dx = 11.0f)
          curveToRelative(
            dx1 = 1.1046f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.8954f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1046f,
            dx2 = -0.8954f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = -11.0f)
          curveToRelative(
            dx1 = -1.1046f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8954f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1046f,
            dx2 = 0.8954f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 8.0f, y = 16.0f)
          verticalLineToRelative(dy = -3.586f)
          reflectiveCurveToRelative(
            dx1 = 4.2931f,
            dy1 = 4.293f,
            dx2 = 4.2931f,
            dy2 = 4.293f,
          )
          lineToRelative(dx = 1.414f, dy = -1.414f)
          lineToRelative(dx = -4.293f, dy = -4.293f)
          horizontalLineToRelative(dx = 3.5859f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -7.0f)
          verticalLineToRelative(dy = 7.0f)
          horizontalLineToRelative(dx = 2.0f)
          close()
          moveTo(x = 13.0f, y = 22.0f)
          horizontalLineTo(x = 4.0f)
          curveToRelative(
            dx1 = -1.104f,
            dy1 = -0.0013f,
            dx2 = -1.9987f,
            dy2 = -0.896f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineTo(y = 7.0f)
          curveToRelative(
            dx1 = 0.0011f,
            dy1 = -1.1041f,
            dx2 = 0.8959f,
            dy2 = -1.9989f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 22.0f)
          curveToRelative(
            dx1 = 1.104f,
            dy1 = 0.0013f,
            dx2 = 1.9987f,
            dy2 = 0.896f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 9.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineTo(y = 7.0f)
          horizontalLineTo(x = 4.0f)
          verticalLineToRelative(dy = 13.0f)
          horizontalLineToRelative(dx = 9.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
        }
      }.build()
      .also { _expandScreenFilled = it }
  }

@Suppress("ObjectPropertyName")
private var _expandScreenFilled: ImageVector? = null
