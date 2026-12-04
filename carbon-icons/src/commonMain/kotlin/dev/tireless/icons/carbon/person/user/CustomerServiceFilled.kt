// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.person.user

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val CustomerServiceFilled: ImageVector
  get() {
    val current = _customerServiceFilled
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.CustomerServiceFilled",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 16.0f, y = 16.0f)
          curveToRelative(
            dx1 = -3.866f,
            dy1 = 0.0f,
            dx2 = -7.0f,
            dy2 = -3.134f,
            dx3 = -7.0f,
            dy3 = -7.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 3.134f,
            dy1 = -7.0f,
            dx2 = 7.0f,
            dy2 = -7.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 7.0f,
            dy1 = 3.134f,
            dx2 = 7.0f,
            dy2 = 7.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -3.134f,
            dy1 = 7.0f,
            dx2 = -7.0f,
            dy2 = 7.0f,
          )
          close()
          moveTo(x = 22.0f, y = 17.0f)
          horizontalLineToRelative(dx = 1.0f)
          curveToRelative(
            dx1 = 2.2091f,
            dy1 = 0.0f,
            dx2 = 4.0f,
            dy2 = -1.7909f,
            dx3 = 4.0f,
            dy3 = -4.0f,
          )
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1046f,
            dx2 = -0.8954f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = -1.0f)
          curveToRelative(
            dx1 = -0.5523f,
            dy1 = 0.0f,
            dx2 = -1.0f,
            dy2 = 0.4477f,
            dx3 = -1.0f,
            dy3 = 1.0f,
          )
          horizontalLineToRelative(dx = 0.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.5523f,
            dx2 = 0.4477f,
            dy2 = 1.0f,
            dx3 = 1.0f,
            dy3 = 1.0f,
          )
          close()
          moveTo(x = 19.0f, y = 18.0f)
          horizontalLineToRelative(dx = -6.0f)
          curveToRelative(
            dx1 = -3.866f,
            dy1 = 0.0f,
            dx2 = -7.0f,
            dy2 = 3.134f,
            dx3 = -7.0f,
            dy3 = 7.0f,
          )
          verticalLineToRelative(dy = 5.0f)
          horizontalLineToRelative(dx = 20.0f)
          verticalLineToRelative(dy = -5.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -3.866f,
            dx2 = -3.134f,
            dy2 = -7.0f,
            dx3 = -7.0f,
            dy3 = -7.0f,
          )
          close()
        }
      }.build()
      .also { _customerServiceFilled = it }
  }

@Suppress("ObjectPropertyName")
private var _customerServiceFilled: ImageVector? = null
