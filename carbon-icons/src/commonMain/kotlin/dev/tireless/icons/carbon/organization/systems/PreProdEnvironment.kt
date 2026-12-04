// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.systems

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val PreProdEnvironment: ImageVector
  get() {
    val current = _preProdEnvironment
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.PreProdEnvironment",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 4.0001f, y = 14.0001f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
          reflectiveCurveToRelative(
            dx1 = 2.0f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.0f,
          )
          close()
          moveTo(x = 30.0001f, y = 14.0001f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
          reflectiveCurveToRelative(
            dx1 = 2.0f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.0f,
          )
          close()
          moveTo(x = 4.0001f, y = 20.0001f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 2.0f)
          close()
          moveTo(x = 6.0001f, y = 28.0001f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -2.0f)
          curveToRelative(
            dx1 = -1.1001f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.9f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 2.0f)
          close()
          moveTo(x = 12.0001f, y = 28.0001f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 4.0f)
          close()
          moveTo(x = 28.0f, y = 2.0f)
          horizontalLineTo(x = 4.0f)
          curveToRelative(
            dx1 = -1.1001f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.9f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 8.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 24.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineTo(y = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1f,
            dx2 = -0.8999f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 25.5802f, y = 22.4099f)
          lineToRelative(dx = 1.42f, dy = -1.41f)
          lineToRelative(dx = 4.0f, dy = 4.0f)
          lineToRelative(dx = -4.0f, dy = 4.0f)
          lineToRelative(dx = -1.41f, dy = -1.42f)
          lineToRelative(dx = 2.58f, dy = -2.58f)
          lineToRelative(dx = -2.59f, dy = -2.59f)
          close()
          moveTo(x = 19.4202f, y = 27.5899f)
          lineToRelative(dx = -1.42f, dy = 1.41f)
          lineToRelative(dx = -4.0f, dy = -4.0f)
          lineToRelative(dx = 4.0f, dy = -4.0f)
          lineToRelative(dx = 1.41f, dy = 1.42f)
          lineToRelative(dx = -2.58f, dy = 2.58f)
          lineToRelative(dx = 2.59f, dy = 2.59f)
          close()
          moveTo(x = 24.9152f, y = 20.5769f)
          lineToRelative(dx = -1.915f, dy = -0.577f)
          lineToRelative(dx = -2.915f, dy = 9.423f)
          lineToRelative(dx = 1.915f, dy = 0.577f)
          lineToRelative(dx = 2.915f, dy = -9.423f)
          close()
        }
      }.build()
      .also { _preProdEnvironment = it }
  }

@Suppress("ObjectPropertyName")
private var _preProdEnvironment: ImageVector? = null
