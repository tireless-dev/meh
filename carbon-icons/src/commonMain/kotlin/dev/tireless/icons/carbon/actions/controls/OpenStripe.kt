// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.controls

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val OpenStripe: ImageVector
  get() {
    val current = _openStripe
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.OpenStripe",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 10.875f, y = 28.0f)
          horizontalLineToRelative(dx = -6.75f)
          curveToRelative(
            dx1 = -1.1719f,
            dy1 = 0.0f,
            dx2 = -2.125f,
            dy2 = -0.8975f,
            dx3 = -2.125f,
            dy3 = -2.0f,
          )
          verticalLineTo(y = 6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = 0.9531f,
            dy2 = -2.0f,
            dx3 = 2.125f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 6.75f)
          curveToRelative(
            dx1 = 1.1719f,
            dy1 = 0.0f,
            dx2 = 2.125f,
            dy2 = 0.897f,
            dx3 = 2.125f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 20.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = -0.9531f,
            dy2 = 2.0f,
            dx3 = -2.125f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 4.0112f, y = 25.9844f)
          curveToRelative(
            dx1 = 0.0186f,
            dy1 = 0.0f,
            dx2 = 0.0571f,
            dy2 = 0.0156f,
            dx3 = 0.1138f,
            dy3 = 0.0156f,
          )
          horizontalLineToRelative(dx = 6.75f)
          curveToRelative(
            dx1 = 0.085f,
            dy1 = 0.0f,
            dx2 = 0.1294f,
            dy2 = -0.0361f,
            dx3 = 0.1367f,
            dy3 = -0.0459f,
          )
          lineToRelative(dx = -0.0117f, dy = -19.9458f)
          curveToRelative(
            dx1 = -0.0039f,
            dy1 = 0.0215f,
            dx2 = -0.0474f,
            dy2 = -0.0083f,
            dx3 = -0.125f,
            dy3 = -0.0083f,
          )
          horizontalLineToRelative(dx = -6.75f)
          curveToRelative(
            dx1 = -0.0645f,
            dy1 = 0.0f,
            dx2 = -0.106f,
            dy2 = 0.021f,
            dx3 = -0.125f,
            dy3 = 0.0352f,
          )
          verticalLineToRelative(dy = 19.9561f)
          curveToRelative(
            dx1 = 0.001f,
            dy1 = -0.0049f,
            dx2 = 0.0049f,
            dy2 = -0.0068f,
            dx3 = 0.0112f,
            dy3 = -0.0068f,
          )
          close()
          moveTo(x = 23.707f, y = 21.707f)
          lineToRelative(dx = -1.4141f, dy = -1.4141f)
          lineToRelative(dx = 3.293f, dy = -3.293f)
          horizontalLineToRelative(dx = -8.5859f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 8.5859f)
          lineToRelative(dx = -3.293f, dy = -3.293f)
          lineToRelative(dx = 1.4141f, dy = -1.4141f)
          lineToRelative(dx = 5.707f, dy = 5.707f)
          lineToRelative(dx = -5.707f, dy = 5.707f)
          close()
        }
      }.build()
      .also { _openStripe = it }
  }

@Suppress("ObjectPropertyName")
private var _openStripe: ImageVector? = null
