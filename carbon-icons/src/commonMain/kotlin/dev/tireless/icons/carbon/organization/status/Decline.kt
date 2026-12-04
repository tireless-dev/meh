// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.status

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Decline: ImageVector
  get() {
    val current = _decline
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.Decline",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 30.0f, y = 14.0f)
          verticalLineToRelative(dy = 10.0f)
          horizontalLineToRelative(dx = -10.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 6.58f)
          lineToRelative(dx = -8.58f, dy = -8.59f)
          lineToRelative(dx = -4.29f, dy = 4.3f)
          curveToRelative(
            dx1 = -0.39f,
            dy1 = 0.39f,
            dx2 = -1.03f,
            dy2 = 0.39f,
            dx3 = -1.42f,
            dy3 = 0.0f,
          )
          lineTo(x = 2.29f, y = 7.71f)
          lineToRelative(dx = 1.42f, dy = -1.42f)
          lineToRelative(dx = 9.29f, dy = 9.3f)
          lineToRelative(dx = 4.29f, dy = -4.3f)
          curveToRelative(
            dx1 = 0.39f,
            dy1 = -0.39f,
            dx2 = 1.03f,
            dy2 = -0.39f,
            dx3 = 1.42f,
            dy3 = 0.0f,
          )
          lineToRelative(dx = 9.29f, dy = 9.29f)
          verticalLineToRelative(dy = -6.58f)
          horizontalLineToRelative(dx = 2.0f)
          close()
        }
      }.build()
      .also { _decline = it }
  }

@Suppress("ObjectPropertyName")
private var _decline: ImageVector? = null
