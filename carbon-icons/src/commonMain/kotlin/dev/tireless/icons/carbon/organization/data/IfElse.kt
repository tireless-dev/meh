// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val IfElse: ImageVector
  get() {
    val current = _ifElse
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.IfElse",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 26.0f, y = 26.0f)
          lineToRelative(dx = -5.0f, dy = -5.0f)
          lineToRelative(dx = 1.4f, dy = -1.4f)
          lineToRelative(dx = 2.6f, dy = 2.6f)
          verticalLineToRelative(dy = -12.2f)
          horizontalLineToRelative(dx = -14.8f)
          lineToRelative(dx = -2.2f, dy = 2.2f)
          verticalLineToRelative(dy = 13.9f)
          lineToRelative(dx = 2.6f, dy = -2.6f)
          lineToRelative(dx = 1.4f, dy = 1.4f)
          lineToRelative(dx = -5.0f, dy = 5.0f)
          lineToRelative(dx = -5.0f, dy = -5.0f)
          lineToRelative(dx = 1.4f, dy = -1.4f)
          lineToRelative(dx = 2.6f, dy = 2.6f)
          verticalLineToRelative(dy = -13.9f)
          lineToRelative(dx = -3.2f, dy = -3.2f)
          lineToRelative(dx = 3.2f, dy = -3.2f)
          verticalLineToRelative(dy = -3.8f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 3.8f)
          lineToRelative(dx = 2.2f, dy = 2.2f)
          horizontalLineToRelative(dx = 16.8f)
          verticalLineToRelative(dy = 14.2f)
          lineToRelative(dx = 2.6f, dy = -2.6f)
          lineToRelative(dx = 1.4f, dy = 1.4f)
          lineToRelative(dx = -5.0f, dy = 5.0f)
          close()
        }
      }.build()
      .also { _ifElse = it }
  }

@Suppress("ObjectPropertyName")
private var _ifElse: ImageVector? = null
