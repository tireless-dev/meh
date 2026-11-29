// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.planning.travel

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val GasStationDiesel: ImageVector
  get() {
    val current = _gasStationDiesel
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.GasStationDiesel",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 8.0f, y = 10.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 7.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -7.0f)
          close()
          moveTo(x = 29.0f, y = 9.41f)
          verticalLineToRelative(dy = 15.09f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.93f,
            dx2 = -1.57f,
            dy2 = 3.5f,
            dx3 = -3.5f,
            dy3 = 3.5f,
          )
          reflectiveCurveToRelative(
            dx1 = -3.5f,
            dy1 = -1.57f,
            dx2 = -3.5f,
            dy2 = -3.5f,
          )
          verticalLineToRelative(dy = -7.5f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = 9.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -9.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 5.0f)
          verticalLineTo(y = 6.0f)
          horizontalLineTo(x = 6.0f)
          verticalLineToRelative(dy = 9.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineTo(y = 5.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.55f,
            dx2 = 0.45f,
            dy2 = -1.0f,
            dx3 = 1.0f,
            dy3 = -1.0f,
          )
          horizontalLineToRelative(dx = 13.0f)
          curveToRelative(
            dx1 = 0.55f,
            dy1 = 0.0f,
            dx2 = 1.0f,
            dy2 = 0.45f,
            dx3 = 1.0f,
            dy3 = 1.0f,
          )
          verticalLineToRelative(dy = 10.0f)
          horizontalLineToRelative(dx = 4.0f)
          curveToRelative(
            dx1 = 0.55f,
            dy1 = 0.0f,
            dx2 = 1.0f,
            dy2 = 0.45f,
            dx3 = 1.0f,
            dy3 = 1.0f,
          )
          verticalLineToRelative(dy = 8.5f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.83f,
            dx2 = 0.67f,
            dy2 = 1.5f,
            dx3 = 1.5f,
            dy3 = 1.5f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.5f,
            dy1 = -0.67f,
            dx2 = 1.5f,
            dy2 = -1.5f,
          )
          verticalLineToRelative(dy = -10.5f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.9f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -4.59f)
          lineToRelative(dx = -3.01f, dy = -3.0f)
          lineToRelative(dx = 1.42f, dy = -1.42f)
          lineToRelative(dx = 5.0f, dy = 5.01f)
          curveToRelative(
            dx1 = 0.38f,
            dy1 = 0.38f,
            dx2 = 0.59f,
            dy2 = 0.88f,
            dx3 = 0.59f,
            dy3 = 1.41f,
          )
          close()
          moveTo(x = 6.0f, y = 28.0f)
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = -10.0f)
          horizontalLineToRelative(dx = 4.0f)
          curveToRelative(
            dx1 = 1.6543f,
            dy1 = 0.0f,
            dx2 = 3.0f,
            dy2 = 1.3457f,
            dx3 = 3.0f,
            dy3 = 3.0f,
          )
          verticalLineToRelative(dy = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.6543f,
            dx2 = -1.3457f,
            dy2 = 3.0f,
            dx3 = -3.0f,
            dy3 = 3.0f,
          )
          close()
          moveTo(x = 4.0f, y = 26.0f)
          horizontalLineToRelative(dx = 2.0f)
          curveToRelative(
            dx1 = 0.5513f,
            dy1 = 0.0f,
            dx2 = 1.0f,
            dy2 = -0.4482f,
            dx3 = 1.0f,
            dy3 = -1.0f,
          )
          verticalLineToRelative(dy = -4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.5518f,
            dx2 = -0.4487f,
            dy2 = -1.0f,
            dx3 = -1.0f,
            dy3 = -1.0f,
          )
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 6.0f)
          close()
        }
      }.build()
      .also { _gasStationDiesel = it }
  }

@Suppress("ObjectPropertyName")
private var _gasStationDiesel: ImageVector? = null
