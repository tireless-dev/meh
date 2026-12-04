// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ViewTable: ImageVector
  get() {
    val current = _viewTable
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ViewTable",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 27.0f, y = 2.0f)
          horizontalLineTo(x = 5.0f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.9f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 24.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1f,
            dx2 = 0.9f,
            dy2 = 2.0f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 22.0f)
          curveToRelative(
            dx1 = 1.1f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = -0.9f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          verticalLineTo(y = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1f,
            dx2 = -0.9f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 27.0f, y = 12.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 6.0f)
          close()
          moveTo(x = 27.0f, y = 20.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 6.0f)
          close()
          moveTo(x = 5.0f, y = 6.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -6.0f)
          close()
          moveTo(x = 19.0f, y = 6.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = 6.0f)
          close()
          moveTo(x = 5.0f, y = 14.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -6.0f)
          close()
          moveTo(x = 13.0f, y = 14.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -6.0f)
          close()
          moveTo(x = 5.0f, y = 22.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -6.0f)
          close()
          moveTo(x = 13.0f, y = 22.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -6.0f)
          close()
          moveTo(x = 27.0f, y = 28.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 6.0f)
          close()
        }
      }.build()
      .also { _viewTable = it }
  }

@Suppress("ObjectPropertyName")
private var _viewTable: ImageVector? = null
