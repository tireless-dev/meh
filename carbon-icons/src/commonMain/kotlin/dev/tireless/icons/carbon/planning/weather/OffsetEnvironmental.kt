// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.planning.weather

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val OffsetEnvironmental: ImageVector
  get() {
    val current = _offsetEnvironmental
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.OffsetEnvironmental",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 24.6494f, y = 29.5518f)
          curveToRelative(
            dx1 = -1.4902f,
            dy1 = -2.2236f,
            dx2 = -3.9756f,
            dy2 = -3.5518f,
            dx3 = -6.6494f,
            dy3 = -3.5518f,
          )
          horizontalLineToRelative(dx = -1.0f)
          verticalLineToRelative(dy = -11.0f)
          horizontalLineToRelative(dx = -1.0f)
          curveToRelative(
            dx1 = -3.8599f,
            dy1 = 0.0f,
            dx2 = -7.0f,
            dy2 = -3.1401f,
            dx3 = -7.0f,
            dy3 = -7.0f,
          )
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = 3.0f)
          curveToRelative(
            dx1 = 2.3784f,
            dy1 = 0.0f,
            dx2 = 4.4829f,
            dy2 = 1.1919f,
            dx3 = 5.749f,
            dy3 = 3.0103f,
          )
          curveToRelative(
            dx1 = 1.6006f,
            dy1 = -4.0986f,
            dx2 = 5.5928f,
            dy2 = -7.0103f,
            dx3 = 10.251f,
            dy3 = -7.0103f,
          )
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = 3.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 6.0654f,
            dx2 = -4.9346f,
            dy2 = 11.0f,
            dx3 = -11.0f,
            dy3 = 11.0f,
          )
          horizontalLineToRelative(dx = -1.0f)
          verticalLineToRelative(dy = 9.0498f)
          curveToRelative(
            dx1 = 2.9541f,
            dy1 = 0.2949f,
            dx2 = 5.6357f,
            dy2 = 1.8887f,
            dx3 = 7.3115f,
            dy3 = 4.3887f,
          )
          lineToRelative(dx = -1.6621f, dy = 1.1133f)
          close()
          moveTo(x = 19.0f, y = 13.0f)
          horizontalLineToRelative(dx = 1.0f)
          curveToRelative(
            dx1 = 4.9629f,
            dy1 = 0.0f,
            dx2 = 9.0f,
            dy2 = -4.0376f,
            dx3 = 9.0f,
            dy3 = -9.0f,
          )
          verticalLineToRelative(dy = -1.0f)
          horizontalLineToRelative(dx = -1.0f)
          curveToRelative(
            dx1 = -4.9629f,
            dy1 = 0.0f,
            dx2 = -9.0f,
            dy2 = 4.0376f,
            dx3 = -9.0f,
            dy3 = 9.0f,
          )
          verticalLineToRelative(dy = 1.0f)
          close()
          moveTo(x = 11.0f, y = 7.0f)
          verticalLineToRelative(dy = 1.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 2.7568f,
            dx2 = 2.2432f,
            dy2 = 5.0f,
            dx3 = 5.0f,
            dy3 = 5.0f,
          )
          horizontalLineToRelative(dx = 1.0f)
          verticalLineToRelative(dy = -1.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -2.7568f,
            dx2 = -2.2432f,
            dy2 = -5.0f,
            dx3 = -5.0f,
            dy3 = -5.0f,
          )
          horizontalLineToRelative(dx = -1.0f)
          close()
          moveTo(x = 8.0f, y = 27.0f)
          lineToRelative(dx = -1.4141f, dy = -1.4141f)
          lineToRelative(dx = 3.5854f, dy = -3.5859f)
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 8.1714f)
          lineToRelative(dx = -3.5854f, dy = -3.5859f)
          lineToRelative(dx = 1.4141f, dy = -1.4141f)
          lineToRelative(dx = 5.9995f, dy = 6.0f)
          lineToRelative(dx = -5.9995f, dy = 6.0f)
          close()
        }
      }.build()
      .also { _offsetEnvironmental = it }
  }

@Suppress("ObjectPropertyName")
private var _offsetEnvironmental: ImageVector? = null
