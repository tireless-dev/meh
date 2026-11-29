// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ExecutionHistory: ImageVector
  get() {
    val current = _executionHistory
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ExecutionHistory",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 18.0f, y = 22.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 3.9f,
            dx2 = -3.1f,
            dy2 = 7.0f,
            dx3 = -7.0f,
            dy3 = 7.0f,
          )
          verticalLineToRelative(dy = -2.0f)
          curveToRelative(
            dx1 = 2.8f,
            dy1 = 0.0f,
            dx2 = 5.0f,
            dy2 = -2.2f,
            dx3 = 5.0f,
            dy3 = -5.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -2.2f,
            dy1 = -5.0f,
            dx2 = -5.0f,
            dy2 = -5.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -3.8f,
            dy1 = 1.2f,
            dx2 = -4.6f,
            dy2 = 3.0f,
          )
          horizontalLineToRelative(dx = 2.6f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineTo(x = 3.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 2.4f)
          curveToRelative(
            dx1 = 1.2f,
            dy1 = -2.0f,
            dx2 = 3.5f,
            dy2 = -3.4f,
            dx3 = 6.0f,
            dy3 = -3.4f,
          )
          curveToRelative(
            dx1 = 3.9f,
            dy1 = 0.0f,
            dx2 = 7.0f,
            dy2 = 3.1f,
            dx3 = 7.0f,
            dy3 = 7.0f,
          )
          close()
          moveTo(x = 28.0f, y = 5.0f)
          verticalLineToRelative(dy = 22.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1f,
            dx2 = -0.9f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineTo(x = 4.0f)
          verticalLineToRelative(dy = -6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1f,
            dx2 = 0.9f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 20.0f)
          curveToRelative(
            dx1 = 1.1f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.9f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 26.0f, y = 5.0f)
          horizontalLineTo(x = 6.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = 20.0f)
          verticalLineToRelative(dy = -4.0f)
          close()
        }
      }.build()
      .also { _executionHistory = it }
  }

@Suppress("ObjectPropertyName")
private var _executionHistory: ImageVector? = null
