// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.file

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ProductCategories: ImageVector
  get() {
    val current = _productCategories
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ProductCategories",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 28.0f, y = 30.0f)
          horizontalLineToRelative(dx = -8.0f)
          curveToRelative(
            dx1 = -1.1025f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8975f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -10.5195f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.6108f,
            dx2 = 0.2734f,
            dy2 = -1.1797f,
            dx3 = 0.75f,
            dy3 = -1.5615f,
          )
          lineToRelative(dx = 4.0f, dy = -3.1997f)
          curveToRelative(
            dx1 = 0.7363f,
            dy1 = -0.5903f,
            dx2 = 1.7637f,
            dy2 = -0.5889f,
            dx3 = 2.5f,
            dy3 = 0.0f,
          )
          lineToRelative(dx = 4.0f, dy = 3.1997f)
          curveToRelative(
            dx1 = 0.4766f,
            dy1 = 0.3818f,
            dx2 = 0.75f,
            dy2 = 0.9507f,
            dx3 = 0.75f,
            dy3 = 1.5615f,
          )
          verticalLineToRelative(dy = 10.5195f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = -0.8975f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 24.0f, y = 14.2808f)
          lineToRelative(dx = -4.0f, dy = 3.1997f)
          verticalLineToRelative(dy = 10.5195f)
          horizontalLineToRelative(dx = 8.0f)
          verticalLineToRelative(dy = -10.5195f)
          lineToRelative(dx = -4.0f, dy = -3.1997f)
          close()
          moveTo(x = 15.0f, y = 28.0f)
          horizontalLineTo(x = 4.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8975f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineTo(y = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = 0.897f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 22.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.897f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = 6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.103f,
            dx2 = -0.8975f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = -6.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.897f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = 22.0f)
          horizontalLineToRelative(dx = 11.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 12.0f, y = 4.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = -6.0f)
          close()
          moveTo(x = 26.0f, y = 20.0f)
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
      .also { _productCategories = it }
  }

@Suppress("ObjectPropertyName")
private var _productCategories: ImageVector? = null
