// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Target: ImageVector
  get() {
    val current = _target
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.Target",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 17.0f, y = 30.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -2.041f)
          curveToRelative(
            dx1 = -5.8208f,
            dy1 = -0.4824f,
            dx2 = -10.4761f,
            dy2 = -5.1387f,
            dx3 = -10.9585f,
            dy3 = -10.959f,
          )
          horizontalLineToRelative(dx = -2.0415f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 2.0415f)
          curveToRelative(
            dx1 = 0.4824f,
            dy1 = -5.8208f,
            dx2 = 5.1377f,
            dy2 = -10.4761f,
            dx3 = 10.9585f,
            dy3 = -10.9585f,
          )
          verticalLineToRelative(dy = -2.0415f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 2.0415f)
          curveToRelative(
            dx1 = 5.8203f,
            dy1 = 0.4824f,
            dx2 = 10.4766f,
            dy2 = 5.1377f,
            dx3 = 10.959f,
            dy3 = 10.9585f,
          )
          horizontalLineToRelative(dx = 2.041f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -2.041f)
          curveToRelative(
            dx1 = -0.4824f,
            dy1 = 5.8203f,
            dx2 = -5.1387f,
            dy2 = 10.4766f,
            dx3 = -10.959f,
            dy3 = 10.959f,
          )
          verticalLineToRelative(dy = 2.041f)
          close()
          moveTo(x = 15.0f, y = 22.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 3.9502f)
          curveToRelative(
            dx1 = 4.7168f,
            dy1 = -0.4707f,
            dx2 = 8.4795f,
            dy2 = -4.2334f,
            dx3 = 8.9502f,
            dy3 = -8.9502f,
          )
          horizontalLineToRelative(dx = -3.9502f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 3.9502f)
          curveToRelative(
            dx1 = -0.4707f,
            dy1 = -4.7173f,
            dx2 = -4.2334f,
            dy2 = -8.48f,
            dx3 = -8.9502f,
            dy3 = -8.9502f,
          )
          verticalLineToRelative(dy = 3.9502f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -3.9502f)
          curveToRelative(
            dx1 = -4.7173f,
            dy1 = 0.4702f,
            dx2 = -8.48f,
            dy2 = 4.2329f,
            dx3 = -8.9502f,
            dy3 = 8.9502f,
          )
          horizontalLineToRelative(dx = 3.9502f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -3.9502f)
          curveToRelative(
            dx1 = 0.4702f,
            dy1 = 4.7168f,
            dx2 = 4.2329f,
            dy2 = 8.4795f,
            dx3 = 8.9502f,
            dy3 = 8.9502f,
          )
          verticalLineToRelative(dy = -3.9502f)
          close()
          moveTo(x = 18.8281f, y = 20.2422f)
          lineToRelative(dx = -2.8286f, dy = -2.8281f)
          lineToRelative(dx = -2.8281f, dy = 2.8281f)
          lineToRelative(dx = -1.4141f, dy = -1.4141f)
          lineToRelative(dx = 2.8281f, dy = -2.8286f)
          lineToRelative(dx = -2.8281f, dy = -2.8281f)
          lineToRelative(dx = 1.4141f, dy = -1.4141f)
          lineToRelative(dx = 2.8281f, dy = 2.8281f)
          lineToRelative(dx = 2.8286f, dy = -2.8281f)
          lineToRelative(dx = 1.4141f, dy = 1.4141f)
          lineToRelative(dx = -2.8281f, dy = 2.8281f)
          lineToRelative(dx = 2.8281f, dy = 2.8286f)
          lineToRelative(dx = -1.4141f, dy = 1.4141f)
          close()
        }
      }.build()
      .also { _target = it }
  }

@Suppress("ObjectPropertyName")
private var _target: ImageVector? = null
