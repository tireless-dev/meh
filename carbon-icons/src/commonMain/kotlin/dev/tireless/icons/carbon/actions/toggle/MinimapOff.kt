// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.toggle

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val MinimapOff: ImageVector
  get() {
    val current = _minimapOff
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.MinimapOff",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 29.4f, y = 4.6f)
          curveToRelative(
            dx1 = -0.4f,
            dy1 = -0.4f,
            dx2 = -0.9f,
            dy2 = -0.6f,
            dx3 = -1.4f,
            dy3 = -0.6f,
          )
          horizontalLineTo(x = 4.0f)
          curveToRelative(
            dx1 = -0.5f,
            dy1 = 0.0f,
            dx2 = -1.0f,
            dy2 = 0.2f,
            dx3 = -1.4f,
            dy3 = 0.6f,
          )
          reflectiveCurveToRelative(
            dx1 = -0.6f,
            dy1 = 0.9f,
            dx2 = -0.6f,
            dy2 = 1.4f,
          )
          verticalLineToRelative(dy = 20.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.5f,
            dx2 = 0.2f,
            dy2 = 1.0f,
            dx3 = 0.6f,
            dy3 = 1.4f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.9f,
            dy1 = 0.6f,
            dx2 = 1.4f,
            dy2 = 0.6f,
          )
          horizontalLineToRelative(dx = 5.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -5.0f)
          verticalLineTo(y = 6.0f)
          horizontalLineToRelative(dx = 24.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.5f,
            dx2 = -0.2f,
            dy2 = -1.0f,
            dx3 = -0.6f,
            dy3 = -1.4f,
          )
          close()
          moveTo(x = 28.0f, y = 15.0f)
          horizontalLineToRelative(dx = -14.0f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.9f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 9.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1f,
            dx2 = 0.9f,
            dy2 = 2.0f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 14.0f)
          curveToRelative(
            dx1 = 1.1f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = -0.9f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -9.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1f,
            dx2 = -0.9f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 28.0f, y = 26.0f)
          horizontalLineToRelative(dx = -14.0f)
          verticalLineToRelative(dy = -9.0f)
          horizontalLineToRelative(dx = 14.0f)
          verticalLineToRelative(dy = 9.0f)
          close()
        }
      }.build()
      .also { _minimapOff = it }
  }

@Suppress("ObjectPropertyName")
private var _minimapOff: ImageVector? = null
