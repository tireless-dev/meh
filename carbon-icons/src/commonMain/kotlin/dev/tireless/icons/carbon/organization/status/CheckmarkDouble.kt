// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.status

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val CheckmarkDouble: ImageVector
  get() {
    val current = _checkmarkDouble
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.CheckmarkDouble",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 18.0f, y = 21.4141f)
          lineToRelative(dx = -3.5356f, dy = -3.5352f)
          lineToRelative(dx = 1.4141f, dy = -1.4141f)
          lineToRelative(dx = 2.1216f, dy = 2.1211f)
          lineToRelative(dx = 9.8994f, dy = -9.8994f)
          lineToRelative(dx = 1.4141f, dy = 1.4141f)
          lineToRelative(dx = -11.3135f, dy = 11.3135f)
          close()
          moveTo(x = 10.0f, y = 20.4141f)
          lineToRelative(dx = -6.3638f, dy = -6.3638f)
          lineToRelative(dx = 1.4141f, dy = -1.4141f)
          lineToRelative(dx = 4.9497f, dy = 4.9497f)
          lineToRelative(dx = 9.8994f, dy = -9.8994f)
          lineToRelative(dx = 1.4141f, dy = 1.4141f)
          lineToRelative(dx = -11.3135f, dy = 11.3135f)
          close()
        }
      }.build()
      .also { _checkmarkDouble = it }
  }

@Suppress("ObjectPropertyName")
private var _checkmarkDouble: ImageVector? = null
