// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.toggle

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val UnlockedFilled: ImageVector
  get() {
    val current = _unlockedFilled
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.UnlockedFilled",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
          pathFillType = PathFillType.EvenOdd,
        ) {
          moveTo(x = 12.0f, y = 8.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = 12.0f)
          curveToRelative(
            dx1 = 1.1046f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.8954f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 12.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1046f,
            dx2 = -0.8954f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          horizontalLineTo(x = 8.0f)
          curveToRelative(
            dx1 = -1.1046f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8954f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -12.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1046f,
            dx2 = 0.8954f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -3.3137f,
            dx2 = 2.6863f,
            dy2 = -6.0f,
            dx3 = 6.0f,
            dy3 = -6.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 6.0f,
            dy1 = 2.6863f,
            dx2 = 6.0f,
            dy2 = 6.0f,
          )
          horizontalLineToRelative(dx = -2.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -2.2091f,
            dx2 = -1.7909f,
            dy2 = -4.0f,
            dx3 = -4.0f,
            dy3 = -4.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -4.0f,
            dy1 = 1.7909f,
            dx2 = -4.0f,
            dy2 = 4.0f,
          )
          close()
        }
      }.build()
      .also { _unlockedFilled = it }
  }

@Suppress("ObjectPropertyName")
private var _unlockedFilled: ImageVector? = null
