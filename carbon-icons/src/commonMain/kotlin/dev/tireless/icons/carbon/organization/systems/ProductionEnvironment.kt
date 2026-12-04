// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.systems

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ProductionEnvironment: ImageVector
  get() {
    val current = _productionEnvironment
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ProductionEnvironment",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 6.0f, y = 6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.5522f,
            dx2 = 0.4477f,
            dy2 = -1.0f,
            dx3 = 1.0f,
            dy3 = -1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.0f,
            dy1 = 0.4478f,
            dx2 = 1.0f,
            dy2 = 1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -0.4478f,
            dy1 = 1.0f,
            dx2 = -1.0f,
            dy2 = 1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -1.0f,
            dy1 = -0.4476f,
            dx2 = -1.0f,
            dy2 = -1.0f,
          )
          close()
          moveTo(x = 11.0f, y = 7.0f)
          curveToRelative(
            dx1 = 0.5522f,
            dy1 = 0.0f,
            dx2 = 1.0f,
            dy2 = -0.4476f,
            dx3 = 1.0f,
            dy3 = -1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -0.4478f,
            dy1 = -1.0f,
            dx2 = -1.0f,
            dy2 = -1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -1.0f,
            dy1 = 0.4478f,
            dx2 = -1.0f,
            dy2 = 1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.4477f,
            dy1 = 1.0f,
            dx2 = 1.0f,
            dy2 = 1.0f,
          )
          close()
          moveTo(x = 30.0f, y = 4.0f)
          verticalLineToRelative(dy = 12.0001f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -6.0001f)
          horizontalLineTo(x = 4.0f)
          verticalLineToRelative(dy = 18.0001f)
          horizontalLineToRelative(dx = 7.9999f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -7.9999f)
          curveToRelative(
            dx1 = -1.1046f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8954f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineTo(y = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1046f,
            dx2 = 0.8954f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 24.0f)
          curveToRelative(
            dx1 = 1.1046f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.8954f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 28.0f, y = 4.0f)
          horizontalLineTo(x = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = 24.0f)
          verticalLineToRelative(dy = -4.0f)
          close()
          moveTo(x = 25.58f, y = 22.4101f)
          lineToRelative(dx = 1.42f, dy = -1.41f)
          lineToRelative(dx = 4.0f, dy = 4.0f)
          lineToRelative(dx = -4.0f, dy = 4.0f)
          lineToRelative(dx = -1.41f, dy = -1.42f)
          lineToRelative(dx = 2.58f, dy = -2.58f)
          lineToRelative(dx = -2.59f, dy = -2.59f)
          close()
          moveTo(x = 19.42f, y = 27.5901f)
          lineToRelative(dx = -1.42f, dy = 1.41f)
          lineToRelative(dx = -4.0f, dy = -4.0f)
          lineToRelative(dx = 4.0f, dy = -4.0f)
          lineToRelative(dx = 1.41f, dy = 1.42f)
          lineToRelative(dx = -2.58f, dy = 2.58f)
          lineToRelative(dx = 2.59f, dy = 2.59f)
          close()
          moveTo(x = 24.915f, y = 20.5771f)
          lineToRelative(dx = -1.915f, dy = -0.577f)
          lineToRelative(dx = -2.915f, dy = 9.423f)
          lineToRelative(dx = 1.915f, dy = 0.577f)
          lineToRelative(dx = 2.915f, dy = -9.423f)
          close()
        }
      }.build()
      .also { _productionEnvironment = it }
  }

@Suppress("ObjectPropertyName")
private var _productionEnvironment: ImageVector? = null
