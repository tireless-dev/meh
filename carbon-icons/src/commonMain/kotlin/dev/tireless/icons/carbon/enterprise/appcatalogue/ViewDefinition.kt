// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.enterprise.appcatalogue

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ViewDefinition: ImageVector
  get() {
    val current = _viewDefinition
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ViewDefinition",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 28.0f, y = 2.0f)
          horizontalLineTo(x = 4.0f)
          curveToRelative(
            dx1 = -1.03f,
            dy1 = 0.0f,
            dx2 = -1.89f,
            dy2 = 0.77f,
            dx3 = -1.99f,
            dy3 = 1.85f,
          )
          lineToRelative(dx = -0.01f, dy = 24.15f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1f,
            dx2 = 0.9f,
            dy2 = 2.0f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 24.0f)
          curveToRelative(
            dx1 = 1.1f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = -0.9f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          verticalLineTo(y = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1f,
            dx2 = -0.9f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 28.0f, y = 28.0f)
          horizontalLineTo(x = 4.0f)
          verticalLineTo(y = 4.0f)
          horizontalLineToRelative(dx = 24.0f)
          verticalLineToRelative(dy = 24.0f)
          close()
          moveTo(x = 25.0f, y = 13.0f)
          horizontalLineToRelative(dx = -7.0f)
          curveToRelative(
            dx1 = -0.55f,
            dy1 = 0.0f,
            dx2 = -1.0f,
            dy2 = 0.45f,
            dx3 = -1.0f,
            dy3 = 1.0f,
          )
          verticalLineToRelative(dy = 1.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.55f,
            dx2 = -0.45f,
            dy2 = -1.0f,
            dx3 = -1.0f,
            dy3 = -1.0f,
          )
          horizontalLineToRelative(dx = -7.0f)
          curveToRelative(
            dx1 = -0.55f,
            dy1 = 0.0f,
            dx2 = -1.0f,
            dy2 = 0.45f,
            dx3 = -1.0f,
            dy3 = 1.0f,
          )
          verticalLineToRelative(dy = 7.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.55f,
            dx2 = 0.45f,
            dy2 = 1.0f,
            dx3 = 1.0f,
            dy3 = 1.0f,
          )
          horizontalLineToRelative(dx = 7.0f)
          curveToRelative(
            dx1 = 0.55f,
            dy1 = 0.0f,
            dx2 = 1.0f,
            dy2 = -0.45f,
            dx3 = 1.0f,
            dy3 = -1.0f,
          )
          verticalLineToRelative(dy = -1.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.55f,
            dx2 = 0.45f,
            dy2 = 1.0f,
            dx3 = 1.0f,
            dy3 = 1.0f,
          )
          horizontalLineToRelative(dx = 7.0f)
          curveToRelative(
            dx1 = 0.55f,
            dy1 = 0.0f,
            dx2 = 1.0f,
            dy2 = -0.45f,
            dx3 = 1.0f,
            dy3 = -1.0f,
          )
          verticalLineToRelative(dy = -7.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.55f,
            dx2 = -0.45f,
            dy2 = -1.0f,
            dx3 = -1.0f,
            dy3 = -1.0f,
          )
          close()
          moveTo(x = 13.0f, y = 17.0f)
          horizontalLineToRelative(dx = -5.0f)
          verticalLineToRelative(dy = -5.0f)
          horizontalLineToRelative(dx = 5.0f)
          verticalLineToRelative(dy = 5.0f)
          close()
          moveTo(x = 24.0f, y = 20.0f)
          horizontalLineToRelative(dx = -5.0f)
          verticalLineToRelative(dy = -5.0f)
          horizontalLineToRelative(dx = 5.0f)
          verticalLineToRelative(dy = 5.0f)
          close()
        }
      }.build()
      .also { _viewDefinition = it }
  }

@Suppress("ObjectPropertyName")
private var _viewDefinition: ImageVector? = null
