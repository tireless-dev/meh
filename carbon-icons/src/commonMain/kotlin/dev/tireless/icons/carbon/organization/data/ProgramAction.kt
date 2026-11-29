// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ProgramAction: ImageVector
  get() {
    val current = _programAction
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ProgramAction",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 3.4072f, y = 30.0068f)
          lineToRelative(dx = -1.4141f, dy = -1.4141f)
          lineToRelative(dx = 6.5928f, dy = -6.5928f)
          horizontalLineToRelative(dx = -4.5859f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 8.0f)
          verticalLineToRelative(dy = 8.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.5859f)
          lineToRelative(dx = -6.5928f, dy = 6.5928f)
          close()
          moveTo(x = 30.0f, y = 30.0f)
          horizontalLineToRelative(dx = -14.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 14.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 28.0f, y = 18.0f)
          horizontalLineToRelative(dx = -14.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 14.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 4.0f, y = 16.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineTo(y = 2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 14.0f)
          close()
          moveTo(x = 24.0f, y = 12.0f)
          horizontalLineTo(x = 8.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 16.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 19.0f, y = 6.0f)
          horizontalLineToRelative(dx = -9.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 9.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
        }
      }.build()
      .also { _programAction = it }
  }

@Suppress("ObjectPropertyName")
private var _programAction: ImageVector? = null
