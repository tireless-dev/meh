// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.file

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val FileChange: ImageVector
  get() {
    val current = _fileChange
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.FileChange",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 29.81f, y = 24.32f)
          curveToRelative(
            dx1 = -1.15f,
            dy1 = 1.24f,
            dx2 = -2.25f,
            dy2 = 1.68f,
            dx3 = -3.26f,
            dy3 = 1.68f,
          )
          curveToRelative(
            dx1 = -1.16f,
            dy1 = 0.0f,
            dx2 = -2.21f,
            dy2 = -0.58f,
            dx3 = -3.09f,
            dy3 = -1.22f,
          )
          curveToRelative(
            dx1 = -1.9901f,
            dy1 = -1.41f,
            dx2 = -2.86f,
            dy2 = -0.77f,
            dx3 = -3.73f,
            dy3 = 0.16f,
          )
          lineToRelative(dx = -1.46f, dy = -1.37f)
          curveToRelative(
            dx1 = 1.19f,
            dy1 = -1.27f,
            dx2 = 3.15f,
            dy2 = -2.7f,
            dx3 = 6.35f,
            dy3 = -0.41f,
          )
          curveToRelative(
            dx1 = 1.47f,
            dy1 = 1.05f,
            dx2 = 2.36f,
            dy2 = 1.27f,
            dx3 = 3.72f,
            dy3 = -0.2f,
          )
          lineToRelative(dx = 1.47f, dy = 1.36f)
          close()
          moveTo(x = 8.0f, y = 28.0f)
          horizontalLineToRelative(dx = 16.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineTo(x = 8.0f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.9f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineTo(y = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1f,
            dx2 = 0.9f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 10.0f)
          curveToRelative(
            dx1 = 0.27f,
            dy1 = 0.0f,
            dx2 = 0.52f,
            dy2 = 0.11f,
            dx3 = 0.71f,
            dy3 = 0.29f,
          )
          lineToRelative(dx = 7.0f, dy = 7.0f)
          curveToRelative(
            dx1 = 0.18f,
            dy1 = 0.19f,
            dx2 = 0.29f,
            dy2 = 0.44f,
            dx3 = 0.29f,
            dy3 = 0.71f,
          )
          verticalLineToRelative(dy = 10.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -8.0f)
          horizontalLineToRelative(dx = -6.0f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.9f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = -8.0f)
          verticalLineToRelative(dy = 24.0f)
          close()
          moveTo(x = 18.0f, y = 4.41f)
          verticalLineToRelative(dy = 5.59f)
          horizontalLineToRelative(dx = 5.59f)
          lineToRelative(dx = -5.59f, dy = -5.59f)
          close()
        }
      }.build()
      .also { _fileChange = it }
  }

@Suppress("ObjectPropertyName")
private var _fileChange: ImageVector? = null
