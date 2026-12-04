// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.operations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val MinusPlus: ImageVector
  get() {
    val current = _minusPlus
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.MinusPlus",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 24.0f, y = 28.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = 4.0f)
          close()
          moveTo(x = 6.707f, y = 26.707f)
          lineToRelative(dx = -1.4141f, dy = -1.4141f)
          lineTo(x = 25.293f, y = 5.293f)
          lineToRelative(dx = 1.4141f, dy = 1.4141f)
          lineTo(x = 6.707f, y = 26.707f)
          close()
          moveTo(x = 14.0f, y = 10.0f)
          horizontalLineTo(x = 4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 10.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
        }
      }.build()
      .also { _minusPlus = it }
  }

@Suppress("ObjectPropertyName")
private var _minusPlus: ImageVector? = null
