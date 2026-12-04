// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ReportChart: ImageVector
  get() {
    val current = _reportChart
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ReportChart",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 25.0f, y = 30.0f)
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
          verticalLineToRelative(dy = 21.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = -0.8975f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 7.0f, y = 7.0f)
          verticalLineToRelative(dy = 21.0f)
          horizontalLineToRelative(dx = 18.0f)
          verticalLineTo(y = 7.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = -12.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = -3.0f)
          close()
          moveTo(x = 12.0f, y = 8.0f)
          horizontalLineToRelative(dx = 8.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = -8.0f)
          verticalLineToRelative(dy = 4.0f)
          close()
          moveTo(x = 16.0f, y = 26.0f)
          curveToRelative(
            dx1 = -3.8599f,
            dy1 = 0.0f,
            dx2 = -7.0f,
            dy2 = -3.1406f,
            dx3 = -7.0f,
            dy3 = -7.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 3.1401f,
            dy1 = -7.0f,
            dx2 = 7.0f,
            dy2 = -7.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 7.0f,
            dy1 = 3.1401f,
            dx2 = 7.0f,
            dy2 = 7.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -3.1406f,
            dy1 = 7.0f,
            dx2 = -7.0f,
            dy2 = 7.0f,
          )
          close()
          moveTo(x = 15.0f, y = 14.1006f)
          curveToRelative(
            dx1 = -2.2793f,
            dy1 = 0.4644f,
            dx2 = -4.0f,
            dy2 = 2.4849f,
            dx3 = -4.0f,
            dy3 = 4.8994f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 2.7568f,
            dx2 = 2.2432f,
            dy2 = 5.0f,
            dx3 = 5.0f,
            dy3 = 5.0f,
          )
          curveToRelative(
            dx1 = 2.415f,
            dy1 = 0.0f,
            dx2 = 4.4346f,
            dy2 = -1.7207f,
            dx3 = 4.8994f,
            dy3 = -4.0f,
          )
          horizontalLineToRelative(dx = -3.8994f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8975f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -3.8994f)
          close()
          moveTo(x = 17.0f, y = 14.1006f)
          verticalLineToRelative(dy = 3.8994f)
          horizontalLineToRelative(dx = 3.8994f)
          curveToRelative(
            dx1 = -0.3984f,
            dy1 = -1.9561f,
            dx2 = -1.9434f,
            dy2 = -3.501f,
            dx3 = -3.8994f,
            dy3 = -3.8994f,
          )
          close()
        }
      }.build()
      .also { _reportChart = it }
  }

@Suppress("ObjectPropertyName")
private var _reportChart: ImageVector? = null
