// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.file

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ClassificationGroups: ImageVector
  get() {
    val current = _classificationGroups
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ClassificationGroups",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 8.0f, y = 17.0f)
          horizontalLineToRelative(dx = 5.0f)
          lineToRelative(dx = 2.0f, dy = 2.0f)
          lineToRelative(dx = -2.0f, dy = 2.0f)
          horizontalLineToRelative(dx = -5.0f)
          verticalLineToRelative(dy = -4.0f)
          close()
          moveTo(x = 30.0f, y = 28.0f)
          verticalLineTo(y = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = -0.8975f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 24.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 4.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = -0.8975f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 8.0f, y = 28.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineTo(y = 4.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -4.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.897f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 24.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = 0.897f,
            dy2 = 2.0f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 24.0f, y = 23.0f)
          verticalLineToRelative(dy = -10.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.2651f,
            dx2 = -0.1055f,
            dy2 = -0.5195f,
            dx3 = -0.293f,
            dy3 = -0.707f,
          )
          lineToRelative(dx = -5.0f, dy = -5.0f)
          curveToRelative(
            dx1 = -0.1875f,
            dy1 = -0.1875f,
            dx2 = -0.4414f,
            dy2 = -0.293f,
            dx3 = -0.707f,
            dy3 = -0.293f,
          )
          horizontalLineToRelative(dx = -6.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.897f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.103f,
            dx2 = 0.897f,
            dy2 = 2.0f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 8.0f)
          horizontalLineToRelative(dx = -12.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = 0.897f,
            dy2 = 2.0f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 10.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = -0.8975f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 21.5859f, y = 13.0f)
          horizontalLineToRelative(dx = -3.5859f)
          verticalLineToRelative(dy = -3.5859f)
          lineToRelative(dx = 3.5859f, dy = 3.5859f)
          close()
        }
      }.build()
      .also { _classificationGroups = it }
  }

@Suppress("ObjectPropertyName")
private var _classificationGroups: ImageVector? = null
