// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.enterprise.ai

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AiObservability: ImageVector
  get() {
    val current = _aiObservability
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.AiObservability",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 22.0f, y = 11.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 1.0f)
          verticalLineToRelative(dy = 7.0f)
          horizontalLineToRelative(dx = -1.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -1.0f)
          verticalLineToRelative(dy = -7.0f)
          horizontalLineToRelative(dx = 1.0f)
          close()
          moveTo(x = 28.6182f, y = 25.9732f)
          lineToRelative(dx = -1.7236f, dy = -3.4626f)
          curveToRelative(
            dx1 = -0.3389f,
            dy1 = -0.6808f,
            dx2 = -1.4502f,
            dy2 = -0.6808f,
            dx3 = -1.7891f,
            dy3 = 0.0f,
          )
          lineToRelative(dx = -3.1055f, dy = 6.2391f)
          lineToRelative(dx = -1.1055f, dy = -2.2213f)
          curveToRelative(
            dx1 = -0.1694f,
            dy1 = -0.3403f,
            dx2 = -0.5156f,
            dy2 = -0.5552f,
            dx3 = -0.8945f,
            dy3 = -0.5552f,
          )
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = 2.0089f)
          horizontalLineToRelative(dx = 3.3818f)
          lineToRelative(dx = 1.7236f, dy = 3.4626f)
          curveToRelative(
            dx1 = 0.1694f,
            dy1 = 0.3404f,
            dx2 = 0.5156f,
            dy2 = 0.5552f,
            dx3 = 0.8945f,
            dy3 = 0.5552f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.7251f,
            dy1 = -0.2148f,
            dx2 = 0.8945f,
            dy2 = -0.5552f,
          )
          lineToRelative(dx = 3.1055f, dy = -6.2391f)
          lineToRelative(dx = 1.1055f, dy = 2.2213f)
          curveToRelative(
            dx1 = 0.1694f,
            dy1 = 0.3404f,
            dx2 = 0.5156f,
            dy2 = 0.5552f,
            dx3 = 0.8945f,
            dy3 = 0.5552f,
          )
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = -2.0089f)
          horizontalLineToRelative(dx = -3.3818f)
          horizontalLineToRelative(dx = 0.0f)
          close()
          moveTo(x = 13.0f, y = 9.0f)
          horizontalLineToRelative(dx = -3.0f)
          lineToRelative(dx = -3.4966f, dy = 11.0f)
          horizontalLineToRelative(dx = 1.9988f)
          lineToRelative(dx = 0.6018f, dy = -2.0f)
          horizontalLineToRelative(dx = 4.7781f)
          lineToRelative(dx = 0.6184f, dy = 2.0f)
          horizontalLineToRelative(dx = 2.0f)
          lineToRelative(dx = -3.5005f, dy = -11.0f)
          close()
          moveTo(x = 9.7058f, y = 16.0001f)
          horizontalLineToRelative(dx = 0.0f)
          lineToRelative(dx = 1.6284f, dy = -5.4112f)
          lineToRelative(dx = 0.2559f, dy = -0.0024f)
          lineToRelative(dx = 1.6736f, dy = 5.4136f)
          horizontalLineToRelative(dx = -3.5579f)
          close()
          moveTo(x = 2.0f, y = 2.0f)
          horizontalLineToRelative(dx = 26.0f)
          verticalLineToRelative(dy = 15.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineTo(y = 0.0f)
          horizontalLineTo(x = 0.0f)
          verticalLineToRelative(dy = 30.0f)
          horizontalLineToRelative(dx = 11.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineTo(x = 2.0f)
          verticalLineTo(y = 2.0f)
          close()
        }
      }.build()
      .also { _aiObservability = it }
  }

@Suppress("ObjectPropertyName")
private var _aiObservability: ImageVector? = null
