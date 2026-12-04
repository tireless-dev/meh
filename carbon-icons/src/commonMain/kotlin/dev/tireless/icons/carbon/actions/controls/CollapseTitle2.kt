// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.controls

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val CollapseTitle2: ImageVector
  get() {
    val current = _collapseTitle2
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.CollapseTitle2",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 26.0f, y = 28.0f)
          horizontalLineToRelative(dx = -13.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 13.0f)
          verticalLineTo(y = 6.0f)
          horizontalLineTo(x = 6.0f)
          verticalLineToRelative(dy = 13.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineTo(y = 6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = 0.897f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 20.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.897f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 20.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = -0.8975f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 7.707f, y = 25.707f)
          lineToRelative(dx = -1.4141f, dy = -1.4141f)
          lineToRelative(dx = 7.293f, dy = -7.293f)
          horizontalLineToRelative(dx = -5.5859f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 9.0f)
          verticalLineToRelative(dy = 9.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -5.5859f)
          lineToRelative(dx = -7.293f, dy = 7.293f)
          close()
        }
      }.build()
      .also { _collapseTitle2 = it }
  }

@Suppress("ObjectPropertyName")
private var _collapseTitle2: ImageVector? = null
