// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val TableAdd: ImageVector
  get() {
    val current = _tableAdd
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.TableAdd",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 27.0f, y = 3.0f)
          horizontalLineTo(x = 5.0f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.9f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 12.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = 10.0f)
          verticalLineToRelative(dy = 18.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineTo(y = 11.0f)
          horizontalLineToRelative(dx = 10.0f)
          verticalLineToRelative(dy = 7.0f)
          horizontalLineToRelative(dx = -10.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 10.0f)
          verticalLineToRelative(dy = 7.0f)
          horizontalLineToRelative(dx = -10.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 10.0f)
          curveToRelative(
            dx1 = 1.1f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = -0.9f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          verticalLineTo(y = 5.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1f,
            dx2 = -0.9f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 27.0f, y = 9.0f)
          horizontalLineTo(x = 5.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 22.0f)
          verticalLineToRelative(dy = 4.0f)
          close()
          moveTo(x = 12.0f, y = 26.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
        }
      }.build()
      .also { _tableAdd = it }
  }

@Suppress("ObjectPropertyName")
private var _tableAdd: ImageVector? = null
