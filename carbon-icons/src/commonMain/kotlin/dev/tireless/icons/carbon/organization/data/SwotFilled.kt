// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val SwotFilled: ImageVector
  get() {
    val current = _swotFilled
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.SwotFilled",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 30.0f, y = 15.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -13.0f)
          verticalLineToRelative(dy = 13.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -13.0f)
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 13.0f)
          verticalLineTo(y = 2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 13.0f)
          horizontalLineToRelative(dx = 13.0f)
          close()
          moveTo(x = 25.0f, y = 7.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = -6.0f)
          close()
          moveTo(x = 28.0f, y = 22.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = -6.0f)
          close()
          moveTo(x = 11.0f, y = 6.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = -6.0f)
          close()
          moveTo(x = 10.0f, y = 21.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = -6.0f)
          close()
        }
      }.build()
      .also { _swotFilled = it }
  }

@Suppress("ObjectPropertyName")
private var _swotFilled: ImageVector? = null
