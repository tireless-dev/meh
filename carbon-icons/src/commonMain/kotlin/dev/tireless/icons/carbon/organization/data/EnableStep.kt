// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val EnableStep: ImageVector
  get() {
    val current = _enableStep
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.EnableStep",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 29.0f, y = 12.0f)
          horizontalLineTo(x = 3.0f)
          curveToRelative(
            dx1 = -0.6f,
            dy1 = 0.0f,
            dx2 = -1.0f,
            dy2 = -0.4f,
            dx3 = -1.0f,
            dy3 = -1.0f,
          )
          verticalLineTo(y = 3.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.6f,
            dx2 = 0.4f,
            dy2 = -1.0f,
            dx3 = 1.0f,
            dy3 = -1.0f,
          )
          horizontalLineToRelative(dx = 26.0f)
          curveToRelative(
            dx1 = 0.6f,
            dy1 = 0.0f,
            dx2 = 1.0f,
            dy2 = 0.4f,
            dx3 = 1.0f,
            dy3 = 1.0f,
          )
          verticalLineToRelative(dy = 8.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.6f,
            dx2 = -0.4f,
            dy2 = 1.0f,
            dx3 = -1.0f,
            dy3 = 1.0f,
          )
          close()
          moveTo(x = 4.0f, y = 4.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = 24.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineTo(x = 4.0f)
          close()
          moveTo(x = 23.0f, y = 27.2f)
          lineToRelative(dx = -2.6f, dy = -2.6f)
          lineToRelative(dx = -1.4f, dy = 1.4f)
          lineToRelative(dx = 4.0f, dy = 4.0f)
          lineToRelative(dx = 7.0f, dy = -7.0f)
          lineToRelative(dx = -1.4f, dy = -1.4f)
          lineToRelative(dx = -5.6f, dy = 5.6f)
          close()
          moveTo(x = 17.0f, y = 22.0f)
          horizontalLineTo(x = 4.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = 24.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.6f,
            dx2 = -0.4f,
            dy2 = -1.0f,
            dx3 = -1.0f,
            dy3 = -1.0f,
          )
          horizontalLineTo(x = 3.0f)
          curveToRelative(
            dx1 = -0.6f,
            dy1 = 0.0f,
            dx2 = -1.0f,
            dy2 = 0.5f,
            dx3 = -1.0f,
            dy3 = 1.0f,
          )
          verticalLineToRelative(dy = 8.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.5f,
            dx2 = 0.4f,
            dy2 = 1.0f,
            dx3 = 1.0f,
            dy3 = 1.0f,
          )
          horizontalLineToRelative(dx = 14.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
        }
      }.build()
      .also { _enableStep = it }
  }

@Suppress("ObjectPropertyName")
private var _enableStep: ImageVector? = null
