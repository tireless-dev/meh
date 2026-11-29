// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.enterprise.appcatalogue

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val PackageLibrary: ImageVector
  get() {
    val current = _packageLibrary
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.PackageLibrary",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 28.0f, y = 28.0f)
          horizontalLineTo(x = 4.0f)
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
          horizontalLineToRelative(dx = 10.0f)
          curveToRelative(
            dx1 = 1.103f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.897f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = 12.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.897f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 14.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = -0.8975f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 4.0f, y = 12.0f)
          horizontalLineToRelative(dx = -0.0015f)
          lineToRelative(dx = 0.0015f, dy = 14.0f)
          horizontalLineToRelative(dx = 24.0f)
          verticalLineToRelative(dy = -14.0f)
          horizontalLineTo(x = 4.0f)
          close()
          moveTo(x = 4.0f, y = 10.0f)
          horizontalLineToRelative(dx = 10.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineTo(x = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          close()
          moveTo(x = 22.0f, y = 21.0f)
          horizontalLineTo(x = 7.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 15.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 25.0f, y = 17.0f)
          horizontalLineTo(x = 7.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 18.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
        }
      }.build()
      .also { _packageLibrary = it }
  }

@Suppress("ObjectPropertyName")
private var _packageLibrary: ImageVector? = null
