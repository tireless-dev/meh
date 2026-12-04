// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.file

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val TaskProgress: ImageVector
  get() {
    val current = _taskProgress
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.TaskProgress",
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
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -6.0f)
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
          moveTo(x = 23.0f, y = 16.0f)
          curveToRelative(
            dx1 = -3.86f,
            dy1 = 0.0f,
            dx2 = -7.0f,
            dy2 = 3.14f,
            dx3 = -7.0f,
            dy3 = 7.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 3.14f,
            dy1 = 7.0f,
            dx2 = 7.0f,
            dy2 = 7.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 7.0f,
            dy1 = -3.14f,
            dx2 = 7.0f,
            dy2 = -7.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -3.14f,
            dy1 = -7.0f,
            dx2 = -7.0f,
            dy2 = -7.0f,
          )
          close()
          moveTo(x = 23.0f, y = 28.0f)
          verticalLineToRelative(dy = -10.0f)
          curveToRelative(
            dx1 = 2.76f,
            dy1 = 0.0f,
            dx2 = 5.0f,
            dy2 = 2.24f,
            dx3 = 5.0f,
            dy3 = 5.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -2.24f,
            dy1 = 5.0f,
            dx2 = -5.0f,
            dy2 = 5.0f,
          )
          close()
        }
      }.build()
      .also { _taskProgress = it }
  }

@Suppress("ObjectPropertyName")
private var _taskProgress: ImageVector? = null
