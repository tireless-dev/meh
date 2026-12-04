// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.controls

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val DoubleChevronLeft: ImageVector
  get() {
    val current = _doubleChevronLeft
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.DoubleChevronLeft",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 24.4854f, y = 25.8994f)
          lineToRelative(dx = -9.8994f, dy = -9.8994f)
          lineToRelative(dx = 9.8994f, dy = -9.8994f)
          lineToRelative(dx = 1.4141f, dy = 1.4141f)
          lineToRelative(dx = -8.4854f, dy = 8.4854f)
          lineToRelative(dx = 8.4854f, dy = 8.4854f)
          lineToRelative(dx = -1.4141f, dy = 1.4141f)
          close()
          moveTo(x = 15.9854f, y = 25.8994f)
          lineToRelative(dx = -9.8994f, dy = -9.8994f)
          lineTo(x = 15.9854f, y = 6.1006f)
          lineToRelative(dx = 1.4141f, dy = 1.4141f)
          lineToRelative(dx = -8.4854f, dy = 8.4854f)
          lineToRelative(dx = 8.4854f, dy = 8.4854f)
          lineToRelative(dx = -1.4141f, dy = 1.4141f)
          close()
        }
      }.build()
      .also { _doubleChevronLeft = it }
  }

@Suppress("ObjectPropertyName")
private var _doubleChevronLeft: ImageVector? = null
