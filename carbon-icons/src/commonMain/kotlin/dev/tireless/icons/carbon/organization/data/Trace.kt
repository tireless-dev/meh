// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Trace: ImageVector
  get() {
    val current = _trace
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.Trace",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 4.0f, y = 27.0001f)
          horizontalLineToRelative(dx = 9.0001f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineTo(x = 4.0f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.9f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineTo(y = 3.0001f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 7.9999f)
          horizontalLineToRelative(dx = 9.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineTo(x = 4.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = 9.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineTo(x = 4.0f)
          verticalLineToRelative(dy = 6.0001f)
          close()
          moveTo(x = 10.0f, y = 2.9999f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 20.0f)
          verticalLineToRelative(dy = -2.0f)
          reflectiveCurveToRelative(
            dx1 = -20.0f,
            dy1 = 0.0f,
            dx2 = -20.0f,
            dy2 = 0.0f,
          )
          close()
          moveTo(x = 19.0001f, y = 13.0f)
          horizontalLineToRelative(dx = 10.9999f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -10.9999f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 19.0001f, y = 21.0f)
          horizontalLineToRelative(dx = 10.9999f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -10.9999f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 19.0001f, y = 29.0001f)
          horizontalLineToRelative(dx = 10.9999f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -10.9999f)
          verticalLineToRelative(dy = 2.0f)
          close()
        }
      }.build()
      .also { _trace = it }
  }

@Suppress("ObjectPropertyName")
private var _trace: ImageVector? = null
