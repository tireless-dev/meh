// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.file

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val TaskHold: ImageVector
  get() {
    val current = _taskHold
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.TaskHold",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 27.0f, y = 30.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -9.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 9.0f)
          close()
          moveTo(x = 23.0f, y = 30.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -9.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 9.0f)
          close()
          moveTo(x = 17.0f, y = 30.0f)
          horizontalLineTo(x = 7.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8975f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineTo(y = 7.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = 0.897f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = -1.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = 0.897f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 8.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.897f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 1.0f)
          horizontalLineToRelative(dx = 3.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.897f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 10.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineTo(y = 7.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = -12.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = 21.0f)
          horizontalLineToRelative(dx = 10.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 12.0f, y = 8.0f)
          horizontalLineToRelative(dx = 8.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = -8.0f)
          verticalLineToRelative(dy = 4.0f)
          close()
        }
      }.build()
      .also { _taskHold = it }
  }

@Suppress("ObjectPropertyName")
private var _taskHold: ImageVector? = null
