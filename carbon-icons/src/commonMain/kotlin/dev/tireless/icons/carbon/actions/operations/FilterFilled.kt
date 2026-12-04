// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.operations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val FilterFilled: ImageVector
  get() {
    val current = _filterFilled
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.FilterFilled",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 18.0f, y = 28.0f)
          horizontalLineToRelative(dx = -4.0f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.9f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -7.59f)
          lineToRelative(dx = -7.41f, dy = -7.41f)
          curveToRelative(
            dx1 = -0.38f,
            dy1 = -0.37f,
            dx2 = -0.59f,
            dy2 = -0.88f,
            dx3 = -0.59f,
            dy3 = -1.41f,
          )
          verticalLineToRelative(dy = -3.59f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1f,
            dx2 = 0.9f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 20.0f)
          curveToRelative(
            dx1 = 1.1f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.9f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 3.59f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.53f,
            dx2 = -0.21f,
            dy2 = 1.04f,
            dx3 = -0.59f,
            dy3 = 1.41f,
          )
          lineToRelative(dx = -7.41f, dy = 7.41f)
          verticalLineToRelative(dy = 7.59f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1f,
            dx2 = -0.9f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          close()
        }
      }.build()
      .also { _filterFilled = it }
  }

@Suppress("ObjectPropertyName")
private var _filterFilled: ImageVector? = null
