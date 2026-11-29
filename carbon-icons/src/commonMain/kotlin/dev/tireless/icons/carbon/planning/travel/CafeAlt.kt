// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.planning.travel

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val CafeAlt: ImageVector
  get() {
    val current = _cafeAlt
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.CafeAlt",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 21.1055f, y = 30.0f)
          horizontalLineToRelative(dx = -10.2104f)
          curveToRelative(
            dx1 = -1.0205f,
            dy1 = 0.0f,
            dx2 = -1.875f,
            dy2 = -0.7646f,
            dx3 = -1.9878f,
            dy3 = -1.7793f,
          )
          lineToRelative(dx = -1.8022f, dy = -16.2207f)
          horizontalLineToRelative(dx = -0.105f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.897f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -2.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = 0.897f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 0.2192f)
          lineToRelative(dx = 0.6211f, dy = -2.4854f)
          curveToRelative(
            dx1 = 0.2231f,
            dy1 = -0.8921f,
            dx2 = 1.021f,
            dy2 = -1.5146f,
            dx3 = 1.9404f,
            dy3 = -1.5146f,
          )
          horizontalLineToRelative(dx = 12.438f)
          curveToRelative(
            dx1 = 0.9199f,
            dy1 = 0.0f,
            dx2 = 1.7178f,
            dy2 = 0.6226f,
            dx3 = 1.9404f,
            dy3 = 1.5146f,
          )
          lineToRelative(dx = 0.6221f, dy = 2.4854f)
          horizontalLineToRelative(dx = 0.2188f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.897f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 2.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.103f,
            dx2 = -0.8975f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = -0.1045f)
          lineToRelative(dx = -1.8027f, dy = 16.2207f)
          curveToRelative(
            dx1 = -0.1113f,
            dy1 = 1.0137f,
            dx2 = -0.9658f,
            dy2 = 1.7793f,
            dx3 = -1.9873f,
            dy3 = 1.7793f,
          )
          close()
          moveTo(x = 10.5615f, y = 25.0f)
          lineToRelative(dx = 0.3335f, dy = 3.0f)
          horizontalLineToRelative(dx = 10.2104f)
          lineToRelative(dx = 0.333f, dy = -3.0f)
          horizontalLineToRelative(dx = -10.877f)
          close()
          moveTo(x = 10.3394f, y = 23.0f)
          horizontalLineToRelative(dx = 11.3208f)
          lineToRelative(dx = 0.667f, dy = -6.0f)
          horizontalLineToRelative(dx = -12.6543f)
          lineToRelative(dx = 0.6665f, dy = 6.0f)
          close()
          moveTo(x = 9.4507f, y = 15.0f)
          horizontalLineToRelative(dx = 13.0981f)
          lineToRelative(dx = 0.334f, dy = -3.0f)
          horizontalLineToRelative(dx = -13.7656f)
          lineToRelative(dx = 0.3335f, dy = 3.0f)
          close()
          moveTo(x = 25.0f, y = 10.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineTo(x = 7.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 18.0f)
          close()
          moveTo(x = 9.2808f, y = 6.0f)
          horizontalLineToRelative(dx = 13.439f)
          lineToRelative(dx = -0.5f, dy = -2.0f)
          horizontalLineToRelative(dx = -12.439f)
          lineToRelative(dx = -0.5f, dy = 2.0f)
          close()
        }
      }.build()
      .also { _cafeAlt = it }
  }

@Suppress("ObjectPropertyName")
private var _cafeAlt: ImageVector? = null
