// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ViewMatrix: ImageVector
  get() {
    val current = _viewMatrix
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ViewMatrix",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 27.0f, y = 30.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineTo(y = 4.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 6.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.897f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 24.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = -0.8975f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 11.0f, y = 30.0f)
          horizontalLineToRelative(dx = -6.0f)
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
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = 24.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 21.0f, y = 22.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -4.0f)
          close()
          moveTo(x = 14.0f, y = 22.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -4.0f)
          close()
          moveTo(x = 7.0f, y = 22.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -4.0f)
          close()
          moveTo(x = 21.0f, y = 14.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -4.0f)
          close()
          moveTo(x = 14.0f, y = 14.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -4.0f)
          close()
          moveTo(x = 7.0f, y = 14.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -4.0f)
          close()
          moveTo(x = 21.0f, y = 6.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -4.0f)
          close()
          moveTo(x = 14.0f, y = 6.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -4.0f)
          close()
          moveTo(x = 7.0f, y = 6.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -4.0f)
          close()
        }
      }.build()
      .also { _viewMatrix = it }
  }

@Suppress("ObjectPropertyName")
private var _viewMatrix: ImageVector? = null
