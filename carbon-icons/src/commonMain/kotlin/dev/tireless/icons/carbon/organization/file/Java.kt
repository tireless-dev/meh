// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.file

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Java: ImageVector
  get() {
    val current = _java
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.Java",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 6.3335f, y = 21.0f)
          horizontalLineToRelative(dx = -2.667f)
          curveToRelative(
            dx1 = -0.9189f,
            dy1 = 0.0f,
            dx2 = -1.6665f,
            dy2 = -0.7476f,
            dx3 = -1.6665f,
            dy3 = -1.6665f,
          )
          verticalLineToRelative(dy = -2.3335f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -8.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 8.3335f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.9189f,
            dx2 = -0.7476f,
            dy2 = 1.6665f,
            dx3 = -1.6665f,
            dy3 = 1.6665f,
          )
          close()
          moveTo(x = 16.0f, y = 13.0f)
          verticalLineToRelative(dy = 8.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -8.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1001f,
            dx2 = 0.8999f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 2.0f)
          curveToRelative(
            dx1 = 1.1001f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.8999f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 14.0f, y = 13.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 30.0f, y = 13.0f)
          verticalLineToRelative(dy = 8.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -8.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1001f,
            dx2 = 0.8999f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 2.0f)
          curveToRelative(
            dx1 = 1.1001f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.8999f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 28.0f, y = 13.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 21.0f, y = 11.0f)
          horizontalLineToRelative(dx = 2.0f)
          lineToRelative(dx = -2.0f, dy = 10.0f)
          horizontalLineToRelative(dx = -2.0f)
          lineToRelative(dx = -2.0f, dy = -10.0f)
          horizontalLineToRelative(dx = 2.0f)
          lineToRelative(dx = 1.0f, dy = 7.0f)
          lineToRelative(dx = 1.0f, dy = -7.0f)
          close()
        }
      }.build()
      .also { _java = it }
  }

@Suppress("ObjectPropertyName")
private var _java: ImageVector? = null
