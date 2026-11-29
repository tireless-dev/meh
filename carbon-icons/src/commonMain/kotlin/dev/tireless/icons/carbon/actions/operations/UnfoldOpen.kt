// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.operations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val UnfoldOpen: ImageVector
  get() {
    val current = _unfoldOpen
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.UnfoldOpen",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 16.0f, y = 29.9141f)
          lineToRelative(dx = -4.707f, dy = -4.707f)
          lineToRelative(dx = 1.4141f, dy = -1.4141f)
          lineToRelative(dx = 2.293f, dy = 2.293f)
          verticalLineToRelative(dy = -7.0859f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 7.0859f)
          lineToRelative(dx = 2.293f, dy = -2.293f)
          lineToRelative(dx = 1.4141f, dy = 1.4141f)
          lineToRelative(dx = -4.707f, dy = 4.707f)
          close()
          moveTo(x = 30.0f, y = 17.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 24.0f, y = 17.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 18.0f, y = 17.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 12.0f, y = 17.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 6.0f, y = 17.0f)
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 17.0f, y = 13.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -7.0859f)
          lineToRelative(dx = -2.293f, dy = 2.293f)
          lineToRelative(dx = -1.4141f, dy = -1.4141f)
          lineToRelative(dx = 4.707f, dy = -4.707f)
          lineToRelative(dx = 4.707f, dy = 4.707f)
          lineToRelative(dx = -1.4141f, dy = 1.4141f)
          lineToRelative(dx = -2.293f, dy = -2.293f)
          verticalLineToRelative(dy = 7.0859f)
          close()
        }
      }.build()
      .also { _unfoldOpen = it }
  }

@Suppress("ObjectPropertyName")
private var _unfoldOpen: ImageVector? = null
