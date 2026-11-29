// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.operations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ChangeCircle: ImageVector
  get() {
    val current = _changeCircle
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ChangeCircle",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 16.0f, y = 4.0f)
          curveToRelative(
            dx1 = 6.6168f,
            dy1 = 0.0f,
            dx2 = 12.0f,
            dy2 = 5.3832f,
            dx3 = 12.0f,
            dy3 = 12.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -5.3832f,
            dy1 = 12.0f,
            dx2 = -12.0f,
            dy2 = 12.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -12.0f,
            dy1 = -5.3832f,
            dx2 = -12.0f,
            dy2 = -12.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 5.3832f,
            dy1 = -12.0f,
            dx2 = 12.0f,
            dy2 = -12.0f,
          )
          moveTo(x = 16.0f, y = 2.0f)
          curveToRelative(
            dx1 = -7.732f,
            dy1 = 0.0f,
            dx2 = -14.0f,
            dy2 = 6.268f,
            dx3 = -14.0f,
            dy3 = 14.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 6.268f,
            dy1 = 14.0f,
            dx2 = 14.0f,
            dy2 = 14.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 14.0f,
            dy1 = -6.268f,
            dx2 = 14.0f,
            dy2 = -14.0f,
          )
          reflectiveCurveTo(
            x1 = 23.732f,
            y1 = 2.0f,
            x2 = 16.0f,
            y2 = 2.0f,
          )
          horizontalLineToRelative(dx = 0.0f)
          close()
          moveTo(x = 24.7158f, y = 16.1987f)
          lineToRelative(dx = -1.4316f, dy = -1.3975f)
          curveToRelative(
            dx1 = -2.4316f,
            dy1 = 2.4897f,
            dx2 = -4.2393f,
            dy2 = 2.0508f,
            dx3 = -6.7241f,
            dy3 = 0.3706f,
          )
          curveToRelative(
            dx1 = -4.5938f,
            dy1 = -3.1064f,
            dx2 = -7.3677f,
            dy2 = -1.2988f,
            dx3 = -9.2705f,
            dy3 = 0.6245f,
          )
          lineToRelative(dx = 1.4209f, dy = 1.4077f)
          curveToRelative(
            dx1 = 1.479f,
            dy1 = -1.4932f,
            dx2 = 3.2173f,
            dy2 = -2.751f,
            dx3 = 6.729f,
            dy3 = -0.376f,
          )
          curveToRelative(
            dx1 = 1.3662f,
            dy1 = 0.9248f,
            dx2 = 2.8838f,
            dy2 = 1.7207f,
            dx3 = 4.541f,
            dy3 = 1.7207f,
          )
          curveToRelative(
            dx1 = 1.4717f,
            dy1 = 0.0f,
            dx2 = 3.0527f,
            dy2 = -0.627f,
            dx3 = 4.7354f,
            dy3 = -2.3501f,
          )
          close()
        }
      }.build()
      .also { _changeCircle = it }
  }

@Suppress("ObjectPropertyName")
private var _changeCircle: ImageVector? = null
