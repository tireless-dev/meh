// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.file

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Rexx: ImageVector
  get() {
    val current = _rexx
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.Rexx",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 20.5f, y = 16.0f)
          lineToRelative(dx = 2.5f, dy = 5.0f)
          horizontalLineToRelative(dx = -2.0f)
          lineToRelative(dx = -1.5f, dy = -3.0f)
          lineToRelative(dx = -1.5f, dy = 3.0f)
          horizontalLineToRelative(dx = -2.0f)
          lineToRelative(dx = 2.5f, dy = -5.0f)
          lineToRelative(dx = -2.5f, dy = -5.0f)
          horizontalLineToRelative(dx = 2.0f)
          lineToRelative(dx = 1.5f, dy = 3.0f)
          lineToRelative(dx = 1.5f, dy = -3.0f)
          horizontalLineToRelative(dx = 2.0f)
          lineToRelative(dx = -2.5f, dy = 5.0f)
          close()
          moveTo(x = 32.0f, y = 11.0f)
          horizontalLineToRelative(dx = -2.0f)
          lineToRelative(dx = -1.5f, dy = 3.0f)
          lineToRelative(dx = -1.5f, dy = -3.0f)
          horizontalLineToRelative(dx = -2.0f)
          lineToRelative(dx = 2.5f, dy = 5.0f)
          lineToRelative(dx = -2.5f, dy = 5.0f)
          horizontalLineToRelative(dx = 2.0f)
          lineToRelative(dx = 1.5f, dy = -3.0f)
          lineToRelative(dx = 1.5f, dy = 3.0f)
          horizontalLineToRelative(dx = 2.0f)
          lineToRelative(dx = -2.5f, dy = -5.0f)
          lineToRelative(dx = 2.5f, dy = -5.0f)
          close()
          moveTo(x = 14.0f, y = 12.9761f)
          verticalLineToRelative(dy = -1.9761f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = 9.9761f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -2.0f)
          reflectiveCurveToRelative(
            dx1 = 4.0f,
            dy1 = 0.0f,
            dx2 = 4.0f,
            dy2 = 0.0f,
          )
          close()
          moveTo(x = 6.0f, y = 13.0f)
          verticalLineToRelative(dy = 2.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.0f,
            dx2 = -0.7f,
            dy2 = 1.8f,
            dx3 = -1.6f,
            dy3 = 2.0f,
          )
          lineToRelative(dx = 1.6f, dy = 4.0f)
          horizontalLineToRelative(dx = -2.0f)
          lineToRelative(dx = -1.6f, dy = -4.0f)
          horizontalLineToRelative(dx = -0.4f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineTo(x = 0.0f)
          verticalLineToRelative(dy = -10.0f)
          horizontalLineToRelative(dx = 4.0f)
          curveToRelative(
            dx1 = 1.1f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.9f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 4.0f, y = 13.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
        }
      }.build()
      .also { _rexx = it }
  }

@Suppress("ObjectPropertyName")
private var _rexx: ImageVector? = null
