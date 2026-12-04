// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.file

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val CPlusPlus: ImageVector
  get() {
    val current = _cPlusPlus
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.CPlusPlus",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 10.0f, y = 23.0f)
          horizontalLineToRelative(dx = -6.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8975f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -10.0f)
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
          verticalLineToRelative(dy = 10.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 20.0f, y = 15.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 30.0f, y = 15.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
        }
      }.build()
      .also { _cPlusPlus = it }
  }

@Suppress("ObjectPropertyName")
private var _cPlusPlus: ImageVector? = null
