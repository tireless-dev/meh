// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.controls

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val CollapseTitle: ImageVector
  get() {
    val current = _collapseTitle
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.CollapseTitle",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 26.0f, y = 28.0f)
          horizontalLineTo(x = 6.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8975f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineTo(y = 6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = 0.897f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 13.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineTo(x = 6.0f)
          verticalLineToRelative(dy = 20.0f)
          horizontalLineToRelative(dx = 20.0f)
          verticalLineToRelative(dy = -13.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 13.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = -0.8975f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 24.0f, y = 17.0f)
          horizontalLineToRelative(dx = -9.0f)
          verticalLineToRelative(dy = -9.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 5.5859f)
          lineToRelative(dx = 7.293f, dy = -7.293f)
          lineToRelative(dx = 1.4141f, dy = 1.4141f)
          lineToRelative(dx = -7.293f, dy = 7.293f)
          horizontalLineToRelative(dx = 5.5859f)
          verticalLineToRelative(dy = 2.0f)
          close()
        }
      }.build()
      .also { _collapseTitle = it }
  }

@Suppress("ObjectPropertyName")
private var _collapseTitle: ImageVector? = null
