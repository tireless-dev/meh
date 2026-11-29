// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.file

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Pli: ImageVector
  get() {
    val current = _pli
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.Pli",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 22.0f, y = 9.0f)
          horizontalLineToRelative(dx = 8.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = 10.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -8.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = -10.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 14.0f, y = 21.0f)
          verticalLineToRelative(dy = -12.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 14.0f)
          horizontalLineToRelative(dx = 8.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -6.0f)
          close()
          moveTo(x = 4.0f, y = 18.0f)
          horizontalLineToRelative(dx = 4.0f)
          curveToRelative(
            dx1 = 1.103f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = -0.897f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -5.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = -0.897f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = 14.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -5.0f)
          close()
          moveTo(x = 4.0f, y = 10.9985f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 5.0015f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -5.0015f)
          close()
        }
      }.build()
      .also { _pli = it }
  }

@Suppress("ObjectPropertyName")
private var _pli: ImageVector? = null
