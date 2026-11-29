// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val TryCatch: ImageVector
  get() {
    val current = _tryCatch
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.TryCatch",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 25.2f, y = 13.0f)
          lineToRelative(dx = -2.2f, dy = -2.2f)
          verticalLineToRelative(dy = -3.8f)
          horizontalLineToRelative(dx = -12.8f)
          lineToRelative(dx = -2.2f, dy = -2.2f)
          verticalLineTo(y = 2.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 2.8f)
          lineToRelative(dx = -3.2f, dy = 3.2f)
          lineToRelative(dx = 3.2f, dy = 3.2f)
          verticalLineToRelative(dy = 14.9f)
          lineToRelative(dx = -1.8f, dy = -1.8f)
          lineToRelative(dx = -1.4f, dy = 1.4f)
          lineToRelative(dx = 4.2f, dy = 4.2f)
          lineToRelative(dx = 1.1f, dy = -1.1f)
          lineToRelative(dx = 3.1f, dy = -3.1f)
          lineToRelative(dx = -1.4f, dy = -1.4f)
          lineToRelative(dx = -1.8f, dy = 1.8f)
          verticalLineToRelative(dy = -4.1f)
          horizontalLineToRelative(dx = 21.0f)
          verticalLineToRelative(dy = -9.0f)
          horizontalLineToRelative(dx = -3.8f)
          close()
          moveTo(x = 14.0f, y = 13.5f)
          verticalLineToRelative(dy = 6.5f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -8.8f)
          lineToRelative(dx = 2.2f, dy = -2.2f)
          horizontalLineToRelative(dx = 10.8f)
          verticalLineToRelative(dy = 1.8f)
          lineToRelative(dx = -2.2f, dy = 2.2f)
          horizontalLineToRelative(dx = -4.8f)
          verticalLineToRelative(dy = 0.5f)
          close()
          moveTo(x = 27.0f, y = 20.0f)
          horizontalLineToRelative(dx = -11.0f)
          verticalLineToRelative(dy = -5.0f)
          horizontalLineToRelative(dx = 2.8f)
          lineToRelative(dx = 3.2f, dy = 3.2f)
          lineToRelative(dx = 3.2f, dy = -3.2f)
          horizontalLineToRelative(dx = 1.8f)
          verticalLineToRelative(dy = 5.0f)
          close()
        }
      }.build()
      .also { _tryCatch = it }
  }

@Suppress("ObjectPropertyName")
private var _tryCatch: ImageVector? = null
