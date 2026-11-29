// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Swot: ImageVector
  get() {
    val current = _swot
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.Swot",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 17.0f, y = 30.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -13.0f)
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 13.0f)
          verticalLineTo(y = 2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 13.0f)
          horizontalLineToRelative(dx = 13.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -13.0f)
          verticalLineToRelative(dy = 13.0f)
          close()
          moveTo(x = 28.0f, y = 28.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 6.0f)
          close()
          moveTo(x = 24.0f, y = 26.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 10.0f, y = 27.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 6.0f)
          close()
          moveTo(x = 6.0f, y = 25.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 25.0f, y = 13.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 6.0f)
          close()
          moveTo(x = 21.0f, y = 11.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 11.0f, y = 12.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 6.0f)
          close()
          moveTo(x = 7.0f, y = 10.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
        }
      }.build()
      .also { _swot = it }
  }

@Suppress("ObjectPropertyName")
private var _swot: ImageVector? = null
