// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.operations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val RenewAlt: ImageVector
  get() {
    val current = _renewAlt
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.RenewAlt",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 19.707f, y = 29.707f)
          lineToRelative(dx = -1.4141f, dy = -1.4141f)
          lineToRelative(dx = 3.293f, dy = -3.293f)
          horizontalLineTo(x = 2.0f)
          verticalLineTo(y = 8.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 15.0f)
          horizontalLineToRelative(dx = 17.5859f)
          lineToRelative(dx = -3.293f, dy = -3.293f)
          lineToRelative(dx = 1.4141f, dy = -1.4141f)
          lineToRelative(dx = 5.707f, dy = 5.707f)
          lineToRelative(dx = -5.707f, dy = 5.707f)
          close()
          moveTo(x = 30.0f, y = 24.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -15.0f)
          horizontalLineTo(x = 10.4141f)
          lineToRelative(dx = 3.293f, dy = 3.293f)
          lineToRelative(dx = -1.4141f, dy = 1.4141f)
          lineToRelative(dx = -5.707f, dy = -5.707f)
          lineToRelative(dx = 5.707f, dy = -5.707f)
          lineToRelative(dx = 1.4141f, dy = 1.4141f)
          lineToRelative(dx = -3.293f, dy = 3.293f)
          horizontalLineToRelative(dx = 19.5859f)
          verticalLineToRelative(dy = 17.0f)
          close()
        }
      }.build()
      .also { _renewAlt = it }
  }

@Suppress("ObjectPropertyName")
private var _renewAlt: ImageVector? = null
