// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.planning.travel

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val LocationSupplier: ImageVector
  get() {
    val current = _locationSupplier
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.LocationSupplier",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 14.02f, y = 22.0f)
          lineToRelative(dx = -5.02f, dy = 5.0f)
          lineToRelative(dx = -1.41f, dy = -1.41f)
          lineToRelative(dx = 2.59f, dy = -2.59f)
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 8.18f)
          lineToRelative(dx = -2.59f, dy = -2.59f)
          lineToRelative(dx = 1.41f, dy = -1.41f)
          lineToRelative(dx = 5.02f, dy = 5.0f)
          close()
          moveTo(x = 28.6699f, y = 19.1787f)
          curveToRelative(
            dx1 = 0.0391f,
            dy1 = -0.0488f,
            dx2 = 0.2432f,
            dy2 = -0.3193f,
            dx3 = 0.2432f,
            dy3 = -0.3193f,
          )
          horizontalLineToRelative(dx = 0.0f)
          curveToRelative(
            dx1 = 1.1279f,
            dy1 = -1.4844f,
            dx2 = 1.749f,
            dy2 = -3.3315f,
            dx3 = 1.748f,
            dy3 = -5.1987f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -4.7754f,
            dx2 = -3.8857f,
            dy2 = -8.6606f,
            dx3 = -8.6611f,
            dy3 = -8.6606f,
          )
          reflectiveCurveToRelative(
            dx1 = -8.6606f,
            dy1 = 3.8848f,
            dx2 = -8.6606f,
            dy2 = 8.6582f,
          )
          curveToRelative(
            dx1 = -0.0029f,
            dy1 = 1.8677f,
            dx2 = 0.626f,
            dy2 = 3.7266f,
            dx3 = 1.7715f,
            dy3 = 5.2344f,
          )
          lineToRelative(dx = 6.8892f, dy = 8.1533f)
          lineToRelative(dx = 6.6699f, dy = -7.8672f)
          close()
          moveTo(x = 16.7031f, y = 17.6826f)
          curveToRelative(
            dx1 = -0.8813f,
            dy1 = -1.1611f,
            dx2 = -1.3657f,
            dy2 = -2.5889f,
            dx3 = -1.3638f,
            dy3 = -4.0229f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -3.6724f,
            dx2 = 2.9878f,
            dy2 = -6.6597f,
            dx3 = 6.6606f,
            dy3 = -6.6597f,
          )
          reflectiveCurveToRelative(
            dx1 = 6.6611f,
            dy1 = 2.9878f,
            dx2 = 6.6611f,
            dy2 = 6.6611f,
          )
          curveToRelative(
            dx1 = 0.001f,
            dy1 = 1.4336f,
            dx2 = -0.4756f,
            dy2 = 2.8501f,
            dx3 = -1.3418f,
            dy3 = 3.9912f,
          )
          lineToRelative(dx = -5.3193f, dy = 6.3018f)
          lineToRelative(dx = -5.0952f, dy = -6.0088f)
          lineToRelative(dx = -0.2017f, dy = -0.2627f)
          close()
          moveTo(x = 24.0f, y = 12.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1046f,
            dx2 = -0.8954f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -2.0f,
            dy1 = 0.8954f,
            dx2 = -2.0f,
            dy2 = 2.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.8954f,
            dy1 = 2.0f,
            dx2 = 2.0f,
            dy2 = 2.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 2.0f,
            dy1 = -0.8954f,
            dx2 = 2.0f,
            dy2 = -2.0f,
          )
          close()
        }
      }.build()
      .also { _locationSupplier = it }
  }

@Suppress("ObjectPropertyName")
private var _locationSupplier: ImageVector? = null
