// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.planning.time

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val EventNumber: ImageVector
  get() {
    val current = _eventNumber
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.EventNumber",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 28.0f, y = 31.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = 3.0f)
          close()
          moveTo(x = 24.0f, y = 26.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 15.0f, y = 28.0f)
          horizontalLineTo(x = 6.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8975f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineTo(y = 6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = 0.897f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 8.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 4.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.897f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 9.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineTo(y = 6.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -8.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = 20.0f)
          horizontalLineToRelative(dx = 9.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
        }
      }.build()
      .also { _eventNumber = it }
  }

@Suppress("ObjectPropertyName")
private var _eventNumber: ImageVector? = null
