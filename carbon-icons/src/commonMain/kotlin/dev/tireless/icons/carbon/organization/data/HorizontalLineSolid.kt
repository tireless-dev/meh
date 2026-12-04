// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HorizontalLineSolid: ImageVector
  get() {
    val current = _horizontalLineSolid
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.HorizontalLineSolid",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 2.0f, y = 15.0f)
          horizontalLineToRelative(dx = 28.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
        }
      }.build()
      .also { _horizontalLineSolid = it }
  }

@Suppress("ObjectPropertyName")
private var _horizontalLineSolid: ImageVector? = null
