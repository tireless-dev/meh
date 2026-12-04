// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.file

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val FileDiff: ImageVector
  get() {
    val current = _fileDiff
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.FileDiff",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 29.0f, y = 30.0f)
          horizontalLineToRelative(dx = -8.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 8.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 18.0f, y = 30.0f)
          horizontalLineToRelative(dx = -10.0f)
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
          horizontalLineToRelative(dx = 10.0f)
          curveToRelative(
            dx1 = 0.2656f,
            dy1 = 0.0f,
            dx2 = 0.5195f,
            dy2 = 0.1055f,
            dx3 = 0.707f,
            dy3 = 0.293f,
          )
          lineToRelative(dx = 7.0f, dy = 7.0f)
          curveToRelative(
            dx1 = 0.1875f,
            dy1 = 0.1875f,
            dx2 = 0.293f,
            dy2 = 0.4419f,
            dx3 = 0.293f,
            dy3 = 0.707f,
          )
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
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
          horizontalLineToRelative(dx = -8.0f)
          verticalLineToRelative(dy = 24.0f)
          horizontalLineToRelative(dx = 10.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 18.0f, y = 4.4141f)
          verticalLineToRelative(dy = 5.5859f)
          horizontalLineToRelative(dx = 5.5859f)
          lineToRelative(dx = -5.5859f, dy = -5.5859f)
          close()
          moveTo(x = 26.0f, y = 26.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = 3.0f)
          close()
        }
      }.build()
      .also { _fileDiff = it }
  }

@Suppress("ObjectPropertyName")
private var _fileDiff: ImageVector? = null
