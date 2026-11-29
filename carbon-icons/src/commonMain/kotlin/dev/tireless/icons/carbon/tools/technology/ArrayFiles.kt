// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.tools.technology

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ArrayFiles: ImageVector
  get() {
    val current = _arrayFiles
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ArrayFiles",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 4.0f, y = 24.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.105f,
            dx2 = 0.895f,
            dy2 = 2.0f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -4.0f)
          close()
          moveTo(x = 2.0f, y = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -4.0f)
          curveToRelative(
            dx1 = -1.105f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.895f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 28.0f, y = 2.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.105f,
            dx2 = -0.895f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 28.0f, y = 28.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 4.0f)
          curveToRelative(
            dx1 = 1.105f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = -0.895f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 4.0f)
          close()
          moveTo(x = 17.707f, y = 6.293f)
          curveToRelative(
            dx1 = -0.187f,
            dy1 = -0.188f,
            dx2 = -0.442f,
            dy2 = -0.293f,
            dx3 = -0.707f,
            dy3 = -0.293f,
          )
          horizontalLineToRelative(dx = -6.0f)
          curveToRelative(
            dx1 = -1.104f,
            dy1 = 0.001f,
            dx2 = -1.999f,
            dy2 = 0.896f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 16.0f)
          curveToRelative(
            dx1 = 0.001f,
            dy1 = 1.104f,
            dx2 = 0.896f,
            dy2 = 1.999f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 10.0f)
          curveToRelative(
            dx1 = 1.104f,
            dy1 = -0.001f,
            dx2 = 1.999f,
            dy2 = -0.896f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -12.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.265f,
            dx2 = -0.105f,
            dy2 = -0.52f,
            dx3 = -0.293f,
            dy3 = -0.707f,
          )
          lineToRelative(dx = -5.0f, dy = -5.0f)
          close()
          moveTo(x = 17.0f, y = 8.414f)
          lineToRelative(dx = 3.586f, dy = 3.586f)
          horizontalLineToRelative(dx = -3.586f)
          verticalLineToRelative(dy = -3.586f)
          close()
          moveTo(x = 21.0f, y = 24.0f)
          horizontalLineToRelative(dx = -10.0f)
          verticalLineTo(y = 8.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          curveToRelative(
            dx1 = 0.001f,
            dy1 = 1.104f,
            dx2 = 0.896f,
            dy2 = 1.999f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 10.0f)
          close()
        }
      }.build()
      .also { _arrayFiles = it }
  }

@Suppress("ObjectPropertyName")
private var _arrayFiles: ImageVector? = null
