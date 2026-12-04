// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val FlowConditional: ImageVector
  get() {
    val current = _flowConditional
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.FlowConditional",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 22.3408f, y = 23.6562f)
          curveToRelative(
            dx1 = -0.5117f,
            dy1 = 0.0f,
            dx2 = -1.0244f,
            dy2 = -0.1953f,
            dx3 = -1.4141f,
            dy3 = -0.585f,
          )
          lineToRelative(dx = -5.6572f, dy = -5.6572f)
          curveToRelative(
            dx1 = -0.1265f,
            dy1 = -0.127f,
            dx2 = -0.2324f,
            dy2 = -0.2656f,
            dx3 = -0.3184f,
            dy3 = -0.4141f,
          )
          horizontalLineToRelative(dx = -5.0776f)
          curveToRelative(
            dx1 = -0.4453f,
            dy1 = 1.7236f,
            dx2 = -2.0132f,
            dy2 = 3.0f,
            dx3 = -3.8735f,
            dy3 = 3.0f,
          )
          curveToRelative(
            dx1 = -2.2056f,
            dy1 = 0.0f,
            dx2 = -4.0f,
            dy2 = -1.7939f,
            dx3 = -4.0f,
            dy3 = -4.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.7944f,
            dy1 = -4.0f,
            dx2 = 4.0f,
            dy2 = -4.0f,
          )
          curveToRelative(
            dx1 = 1.8604f,
            dy1 = 0.0f,
            dx2 = 3.4282f,
            dy2 = 1.2769f,
            dx3 = 3.8735f,
            dy3 = 3.0f,
          )
          horizontalLineToRelative(dx = 5.0776f)
          curveToRelative(
            dx1 = 0.0859f,
            dy1 = -0.1479f,
            dx2 = 0.1919f,
            dy2 = -0.2876f,
            dx3 = 0.3184f,
            dy3 = -0.4141f,
          )
          lineToRelative(dx = 5.6572f, dy = -5.6567f)
          curveToRelative(
            dx1 = 0.7793f,
            dy1 = -0.7803f,
            dx2 = 2.0488f,
            dy2 = -0.7803f,
            dx3 = 2.8281f,
            dy3 = 0.0f,
          )
          lineToRelative(dx = 5.6572f, dy = 5.6567f)
          curveToRelative(
            dx1 = 0.7783f,
            dy1 = 0.7803f,
            dx2 = 0.7783f,
            dy2 = 2.0479f,
            dx3 = 0.001f,
            dy3 = 2.8271f,
          )
          lineToRelative(dx = -5.6582f, dy = 5.6582f)
          curveToRelative(
            dx1 = -0.3896f,
            dy1 = 0.3896f,
            dx2 = -0.9023f,
            dy2 = 0.585f,
            dx3 = -1.4141f,
            dy3 = 0.585f,
          )
          close()
          moveTo(x = 22.3408f, y = 10.3433f)
          lineToRelative(dx = -5.6572f, dy = 5.6567f)
          lineToRelative(dx = 5.6572f, dy = 5.6572f)
          lineToRelative(dx = 5.6572f, dy = -5.6572f)
          lineToRelative(dx = -5.6572f, dy = -5.6567f)
          close()
          moveTo(x = 6.0f, y = 14.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.897f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.897f,
            dy1 = 2.0f,
            dx2 = 2.0f,
            dy2 = 2.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 2.0f,
            dy1 = -0.8975f,
            dx2 = 2.0f,
            dy2 = -2.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -0.897f,
            dy1 = -2.0f,
            dx2 = -2.0f,
            dy2 = -2.0f,
          )
          close()
        }
      }.build()
      .also { _flowConditional = it }
  }

@Suppress("ObjectPropertyName")
private var _flowConditional: ImageVector? = null
