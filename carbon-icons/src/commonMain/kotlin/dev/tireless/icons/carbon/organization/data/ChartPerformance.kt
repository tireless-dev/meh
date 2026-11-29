// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ChartPerformance: ImageVector
  get() {
    val current = _chartPerformance
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ChartPerformance",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 28.0f, y = 28.0f)
          verticalLineToRelative(dy = -13.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 13.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -11.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 11.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -9.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 9.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -7.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 7.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineTo(y = 2.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 26.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1f,
            dx2 = 0.9f,
            dy2 = 2.0f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 26.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -2.0f)
          close()
          moveTo(x = 28.0f, y = 4.0f)
          verticalLineToRelative(dy = 7.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -3.58f)
          lineToRelative(dx = -8.29f, dy = 8.29f)
          curveToRelative(
            dx1 = -0.2f,
            dy1 = 0.19f,
            dx2 = -0.45f,
            dy2 = 0.29f,
            dx3 = -0.71f,
            dy3 = 0.29f,
          )
          reflectiveCurveToRelative(
            dx1 = -0.51f,
            dy1 = -0.1f,
            dx2 = -0.71f,
            dy2 = -0.29f,
          )
          lineToRelative(dx = -4.29f, dy = -4.3f)
          lineToRelative(dx = -4.29f, dy = 4.3f)
          lineToRelative(dx = -1.42f, dy = -1.42f)
          lineToRelative(dx = 5.0f, dy = -5.0f)
          curveToRelative(
            dx1 = 0.39f,
            dy1 = -0.39f,
            dx2 = 1.03f,
            dy2 = -0.39f,
            dx3 = 1.42f,
            dy3 = 0.0f,
          )
          lineToRelative(dx = 4.29f, dy = 4.3f)
          lineToRelative(dx = 7.58f, dy = -7.59f)
          horizontalLineToRelative(dx = -3.58f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 7.0f)
          close()
        }
      }.build()
      .also { _chartPerformance = it }
  }

@Suppress("ObjectPropertyName")
private var _chartPerformance: ImageVector? = null
