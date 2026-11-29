// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Program: ImageVector
  get() {
    val current = _program
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.Program",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 30.0f, y = 30.0f)
          horizontalLineTo(x = 4.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8975f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineTo(y = 2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 26.0f)
          horizontalLineToRelative(dx = 26.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 18.0f, y = 24.0f)
          horizontalLineToRelative(dx = -10.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 10.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 28.0f, y = 18.0f)
          horizontalLineToRelative(dx = -14.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 14.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 24.0f, y = 12.0f)
          horizontalLineTo(x = 8.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 16.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 19.0f, y = 6.0f)
          horizontalLineToRelative(dx = -9.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 9.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
        }
      }.build()
      .also { _program = it }
  }

@Suppress("ObjectPropertyName")
private var _program: ImageVector? = null
