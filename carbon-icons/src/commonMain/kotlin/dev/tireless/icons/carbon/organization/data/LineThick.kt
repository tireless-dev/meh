// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val LineThick: ImageVector
  get() {
    val current = _lineThick
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.LineThick",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 4.5f, y = 24.6506f)
          lineTo(x = 24.6506f, y = 4.5f)
          lineToRelative(dx = 2.8494f, dy = 2.8494f)
          lineTo(x = 7.3494f, y = 27.5f)
          lineToRelative(dx = -2.8494f, dy = -2.8494f)
          close()
        }
      }.build()
      .also { _lineThick = it }
  }

@Suppress("ObjectPropertyName")
private var _lineThick: ImageVector? = null
