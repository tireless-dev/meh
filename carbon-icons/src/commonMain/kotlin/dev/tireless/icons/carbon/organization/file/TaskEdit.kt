// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.file

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val TaskEdit: ImageVector
  get() {
    val current = _taskEdit
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.TaskEdit",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 25.0f, y = 5.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = -1.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1f,
            dx2 = -0.9f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = -8.0f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.9f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 1.0f)
          horizontalLineToRelative(dx = -3.0f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.9f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 21.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1f,
            dx2 = 0.9f,
            dy2 = 2.0f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 5.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -5.0f)
          verticalLineTo(y = 7.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = 12.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1f,
            dx2 = -0.9f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 20.0f, y = 8.0f)
          horizontalLineToRelative(dx = -8.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 8.0f)
          verticalLineToRelative(dy = 4.0f)
          close()
          moveTo(x = 29.71f, y = 19.29f)
          lineToRelative(dx = -3.0f, dy = -3.0f)
          curveToRelative(
            dx1 = -0.39f,
            dy1 = -0.39f,
            dx2 = -1.03f,
            dy2 = -0.39f,
            dx3 = -1.42f,
            dy3 = 0.0f,
          )
          lineToRelative(dx = -3.0f, dy = 3.0f)
          lineToRelative(dx = -6.29f, dy = 6.3f)
          verticalLineToRelative(dy = 4.41f)
          horizontalLineToRelative(dx = 4.41f)
          lineToRelative(dx = 6.3f, dy = -6.29f)
          lineToRelative(dx = 3.0f, dy = -3.0f)
          curveToRelative(
            dx1 = 0.39f,
            dy1 = -0.39f,
            dx2 = 0.39f,
            dy2 = -1.03f,
            dx3 = 0.0f,
            dy3 = -1.42f,
          )
          close()
          moveTo(x = 19.59f, y = 28.0f)
          horizontalLineToRelative(dx = -1.59f)
          verticalLineToRelative(dy = -1.59f)
          lineToRelative(dx = 5.0f, dy = -4.99f)
          lineToRelative(dx = 1.58f, dy = 1.58f)
          lineToRelative(dx = -4.99f, dy = 5.0f)
          close()
          moveTo(x = 26.0f, y = 21.59f)
          lineToRelative(dx = -1.59f, dy = -1.59f)
          lineToRelative(dx = 1.59f, dy = -1.59f)
          lineToRelative(dx = 1.59f, dy = 1.59f)
          lineToRelative(dx = -1.59f, dy = 1.59f)
          close()
        }
      }.build()
      .also { _taskEdit = it }
  }

@Suppress("ObjectPropertyName")
private var _taskEdit: ImageVector? = null
