// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val LineThin: ImageVector
  get() {
    val current = _lineThin
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.LineThin",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 5.293f, y = 25.2929f)
          lineTo(x = 25.293f, y = 5.2929f)
          lineToRelative(dx = 1.4141f, dy = 1.4141f)
          lineTo(x = 6.707f, y = 26.707f)
          lineToRelative(dx = -1.4141f, dy = -1.4141f)
          close()
        }
      }.build()
      .also { _lineThin = it }
  }

@Suppress("ObjectPropertyName")
private var _lineThin: ImageVector? = null
