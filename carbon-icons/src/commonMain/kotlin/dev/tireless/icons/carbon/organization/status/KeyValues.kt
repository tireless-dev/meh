// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.status

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val KeyValues: ImageVector
  get() {
    val current = _keyValues
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.KeyValues",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 8.0f, y = 7.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 25.0f, y = 5.0f)
          horizontalLineToRelative(dx = -15.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 15.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 10.0f, y = 10.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 24.0f, y = 10.0f)
          horizontalLineToRelative(dx = -12.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 12.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 7.0f, y = 15.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 27.0f, y = 15.0f)
          horizontalLineTo(x = 9.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 18.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 11.0f, y = 20.0f)
          horizontalLineToRelative(dx = -7.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 7.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 25.0f, y = 20.0f)
          horizontalLineToRelative(dx = -12.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 12.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 8.0f, y = 25.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 28.0f, y = 25.0f)
          horizontalLineTo(x = 10.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 18.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
        }
      }.build()
      .also { _keyValues = it }
  }

@Suppress("ObjectPropertyName")
private var _keyValues: ImageVector? = null
