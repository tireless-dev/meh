// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.planning.time

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val DeliveryTime: ImageVector
  get() {
    val current = _deliveryTime
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.DeliveryTime",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 16.0f, y = 30.0f)
          curveToRelative(
            dx1 = -7.7197f,
            dy1 = 0.0f,
            dx2 = -14.0f,
            dy2 = -6.2803f,
            dx3 = -14.0f,
            dy3 = -14.0f,
          )
          reflectiveCurveTo(
            x1 = 8.2803f,
            y1 = 2.0f,
            x2 = 16.0f,
            y2 = 2.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 14.0f,
            dy1 = 6.2803f,
            dx2 = 14.0f,
            dy2 = 14.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -6.2803f,
            dy1 = 14.0f,
            dx2 = -14.0f,
            dy2 = 14.0f,
          )
          close()
          moveTo(x = 16.0f, y = 4.0f)
          curveToRelative(
            dx1 = -6.6167f,
            dy1 = 0.0f,
            dx2 = -12.0f,
            dy2 = 5.3833f,
            dx3 = -12.0f,
            dy3 = 12.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 5.3833f,
            dy1 = 12.0f,
            dx2 = 12.0f,
            dy2 = 12.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 12.0f,
            dy1 = -5.3828f,
            dx2 = 12.0f,
            dy2 = -12.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -5.3828f,
            dy1 = -12.0f,
            dx2 = -12.0f,
            dy2 = -12.0f,
          )
          close()
          moveTo(x = 20.293f, y = 21.707f)
          lineToRelative(dx = -5.293f, dy = -5.293f)
          verticalLineTo(y = 7.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 8.5859f)
          lineToRelative(dx = 4.707f, dy = 4.707f)
          lineToRelative(dx = -1.4141f, dy = 1.4141f)
          close()
          moveTo(x = 13.0f, y = 17.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 9.0f, y = 17.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
        }
      }.build()
      .also { _deliveryTime = it }
  }

@Suppress("ObjectPropertyName")
private var _deliveryTime: ImageVector? = null
