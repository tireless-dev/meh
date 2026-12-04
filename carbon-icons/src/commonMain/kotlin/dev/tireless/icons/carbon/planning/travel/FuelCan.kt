// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.planning.travel

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val FuelCan: ImageVector
  get() {
    val current = _fuelCan
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.FuelCan",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 24.0f, y = 30.0f)
          horizontalLineTo(x = 8.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8975f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -15.3857f)
          lineToRelative(dx = -1.4282f, dy = -1.4287f)
          curveToRelative(
            dx1 = -0.3843f,
            dy1 = -0.3838f,
            dx2 = -0.5889f,
            dy2 = -0.8984f,
            dx3 = -0.5752f,
            dy3 = -1.4492f,
          )
          curveToRelative(
            dx1 = 0.0132f,
            dy1 = -0.5312f,
            dx2 = 0.23f,
            dy2 = -1.0337f,
            dx3 = 0.6108f,
            dy3 = -1.4146f,
          )
          lineToRelative(dx = 3.7144f, dy = -3.7144f)
          curveToRelative(
            dx1 = 0.3809f,
            dy1 = -0.3809f,
            dx2 = 0.8833f,
            dy2 = -0.5977f,
            dx3 = 1.4146f,
            dy3 = -0.6108f,
          )
          curveToRelative(
            dx1 = 0.5576f,
            dy1 = -0.0269f,
            dx2 = 1.0654f,
            dy2 = 0.1904f,
            dx3 = 1.4497f,
            dy3 = 0.5757f,
          )
          lineToRelative(dx = 1.4282f, dy = 1.4277f)
          horizontalLineToRelative(dx = 4.3857f)
          verticalLineToRelative(dy = -2.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = 0.8975f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 5.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.897f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 24.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = -0.8975f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 8.0f, y = 13.4141f)
          verticalLineToRelative(dy = 14.5859f)
          horizontalLineToRelative(dx = 16.0f)
          verticalLineTo(y = 8.0f)
          horizontalLineToRelative(dx = -10.5859f)
          lineToRelative(dx = -5.4141f, dy = 5.4141f)
          close()
          moveTo(x = 9.7715f, y = 5.9858f)
          lineToRelative(dx = -3.75f, dy = 3.75f)
          lineToRelative(dx = 1.3901f, dy = 1.438f)
          lineToRelative(dx = 3.7744f, dy = -3.7739f)
          lineToRelative(dx = -1.4146f, dy = -1.4141f)
          close()
          moveTo(x = 19.0f, y = 6.0f)
          horizontalLineToRelative(dx = 5.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -5.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 19.5928f, y = 24.0068f)
          lineToRelative(dx = -3.5928f, dy = -3.5928f)
          lineToRelative(dx = -3.5928f, dy = 3.5928f)
          lineToRelative(dx = -1.4141f, dy = -1.4141f)
          lineToRelative(dx = 3.5928f, dy = -3.5928f)
          lineToRelative(dx = -3.5928f, dy = -3.5928f)
          lineToRelative(dx = 1.4141f, dy = -1.4141f)
          lineToRelative(dx = 3.5928f, dy = 3.5928f)
          lineToRelative(dx = 3.5928f, dy = -3.5928f)
          lineToRelative(dx = 1.4141f, dy = 1.4141f)
          lineToRelative(dx = -3.5928f, dy = 3.5928f)
          lineToRelative(dx = 3.5928f, dy = 3.5928f)
          lineToRelative(dx = -1.4141f, dy = 1.4141f)
          close()
        }
      }.build()
      .also { _fuelCan = it }
  }

@Suppress("ObjectPropertyName")
private var _fuelCan: ImageVector? = null
