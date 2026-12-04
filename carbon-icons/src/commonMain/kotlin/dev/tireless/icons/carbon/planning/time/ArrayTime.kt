// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.planning.time

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ArrayTime: ImageVector
  get() {
    val current = _arrayTime
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ArrayTime",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 19.3f, y = 20.6999f)
          lineToRelative(dx = -4.3f, dy = -4.3f)
          verticalLineToRelative(dy = -6.4f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 5.6f)
          lineToRelative(dx = 3.7f, dy = 3.7f)
          lineToRelative(dx = -1.4f, dy = 1.4f)
          close()
          moveTo(x = 16.0f, y = 8.0f)
          curveToRelative(
            dx1 = 4.4112f,
            dy1 = 0.0f,
            dx2 = 8.0f,
            dy2 = 3.5889f,
            dx3 = 8.0f,
            dy3 = 8.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -3.5888f,
            dy1 = 8.0f,
            dx2 = -8.0f,
            dy2 = 8.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -8.0f,
            dy1 = -3.5889f,
            dx2 = -8.0f,
            dy2 = -8.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 3.5888f,
            dy1 = -8.0f,
            dx2 = 8.0f,
            dy2 = -8.0f,
          )
          moveTo(x = 16.0f, y = 6.0f)
          curveToRelative(
            dx1 = -5.5229f,
            dy1 = 0.0f,
            dx2 = -10.0f,
            dy2 = 4.4771f,
            dx3 = -10.0f,
            dy3 = 10.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 4.4771f,
            dy1 = 10.0f,
            dx2 = 10.0f,
            dy2 = 10.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 10.0f,
            dy1 = -4.4771f,
            dx2 = 10.0f,
            dy2 = -10.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -4.4771f,
            dy1 = -10.0f,
            dx2 = -10.0f,
            dy2 = -10.0f,
          )
          horizontalLineToRelative(dx = 0.0f)
          close()
          moveTo(x = 4.0f, y = 2.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1046f,
            dx2 = 0.8954f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 30.0f, y = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 4.0f)
          curveToRelative(
            dx1 = 1.1046f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.8954f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 8.0f, y = 28.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -4.0f)
          curveToRelative(
            dx1 = -1.1046f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8954f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = 4.0f)
          close()
          moveTo(x = 30.0f, y = 24.0f)
          verticalLineToRelative(dy = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1046f,
            dx2 = -0.8954f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 2.0f)
          close()
        }
      }.build()
      .also { _arrayTime = it }
  }

@Suppress("ObjectPropertyName")
private var _arrayTime: ImageVector? = null
