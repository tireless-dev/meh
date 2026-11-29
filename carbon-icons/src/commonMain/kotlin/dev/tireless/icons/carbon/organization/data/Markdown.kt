// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Markdown: ImageVector
  get() {
    val current = _markdown
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.Markdown",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 28.0f, y = 5.0f)
          horizontalLineTo(x = 4.0f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.9f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 18.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1f,
            dx2 = 0.9f,
            dy2 = 2.0f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 24.0f)
          curveToRelative(
            dx1 = 1.1f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = -0.9f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          verticalLineTo(y = 7.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1f,
            dx2 = -0.9f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 28.0f, y = 25.0f)
          horizontalLineTo(x = 4.0f)
          verticalLineTo(y = 7.0f)
          horizontalLineToRelative(dx = 24.0f)
          verticalLineToRelative(dy = 18.0f)
          close()
          moveTo(x = 26.0f, y = 18.0f)
          lineToRelative(dx = -5.0f, dy = 5.0f)
          lineToRelative(dx = -5.0f, dy = -5.0f)
          lineToRelative(dx = 1.41f, dy = -1.41f)
          lineToRelative(dx = 2.59f, dy = 2.59f)
          verticalLineToRelative(dy = -10.18f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 10.18f)
          lineToRelative(dx = 2.59f, dy = -2.59f)
          lineToRelative(dx = 1.41f, dy = 1.41f)
          close()
          moveTo(x = 12.0f, y = 9.0f)
          lineToRelative(dx = -1.52f, dy = 5.0f)
          lineToRelative(dx = -0.48f, dy = 1.98f)
          lineToRelative(dx = -0.46f, dy = -1.98f)
          lineToRelative(dx = -1.54f, dy = -5.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 14.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -8.0f)
          lineToRelative(dx = -0.16f, dy = -2.0f)
          lineToRelative(dx = 0.58f, dy = 2.0f)
          lineToRelative(dx = 1.58f, dy = 4.63f)
          lineToRelative(dx = 1.58f, dy = -4.63f)
          lineToRelative(dx = 0.58f, dy = -2.0f)
          lineToRelative(dx = -0.16f, dy = 2.0f)
          verticalLineToRelative(dy = 8.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -14.0f)
          horizontalLineToRelative(dx = -2.0f)
          close()
        }
      }.build()
      .also { _markdown = it }
  }

@Suppress("ObjectPropertyName")
private var _markdown: ImageVector? = null
