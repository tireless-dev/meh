// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val CategoricalPalette: ImageVector
  get() {
    val current = _categoricalPalette
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.CategoricalPalette",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 10.0076f, y = 14.9988f)
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = -7.9988f)
          horizontalLineToRelative(dx = 8.0076f)
          verticalLineToRelative(dy = 7.9988f)
          close()
          moveTo(x = 20.0038f, y = 7.0f)
          horizontalLineToRelative(dx = -8.0075f)
          verticalLineToRelative(dy = 7.9988f)
          horizontalLineToRelative(dx = 8.0075f)
          verticalLineToRelative(dy = -7.9988f)
          close()
          moveTo(x = 30.0f, y = 7.0f)
          horizontalLineToRelative(dx = -8.0075f)
          verticalLineToRelative(dy = 7.9988f)
          horizontalLineToRelative(dx = 8.0075f)
          verticalLineToRelative(dy = -7.9988f)
          close()
          moveTo(x = 10.0076f, y = 17.0012f)
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = 7.9988f)
          horizontalLineToRelative(dx = 8.0076f)
          verticalLineToRelative(dy = -7.9988f)
          close()
          moveTo(x = 20.0038f, y = 17.0012f)
          horizontalLineToRelative(dx = -8.0075f)
          verticalLineToRelative(dy = 7.9988f)
          horizontalLineToRelative(dx = 8.0075f)
          verticalLineToRelative(dy = -7.9988f)
          close()
          moveTo(x = 30.0f, y = 17.0012f)
          horizontalLineToRelative(dx = -8.0075f)
          verticalLineToRelative(dy = 7.9988f)
          horizontalLineToRelative(dx = 8.0075f)
          verticalLineToRelative(dy = -7.9988f)
          close()
        }
      }.build()
      .also { _categoricalPalette = it }
  }

@Suppress("ObjectPropertyName")
private var _categoricalPalette: ImageVector? = null
