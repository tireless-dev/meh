// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.formatting

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ParallelogramOutline: ImageVector
  get() {
    val current = _parallelogramOutline
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ParallelogramOutline",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 20.5908f, y = 30.0f)
          horizontalLineTo(x = 2.8379f)
          curveToRelative(
            dx1 = -0.6494f,
            dy1 = 0.0f,
            dx2 = -1.2603f,
            dy2 = -0.3164f,
            dx3 = -1.6343f,
            dy3 = -0.8477f,
          )
          curveToRelative(
            dx1 = -0.374f,
            dy1 = -0.5303f,
            dx2 = -0.4673f,
            dy2 = -1.2129f,
            dx3 = -0.249f,
            dy3 = -1.8242f,
          )
          lineTo(x = 9.5259f, y = 3.3276f)
          curveToRelative(
            dx1 = 0.2837f,
            dy1 = -0.7939f,
            dx2 = 1.0405f,
            dy2 = -1.3276f,
            dx3 = 1.8833f,
            dy3 = -1.3276f,
          )
          horizontalLineToRelative(dx = 17.7529f)
          curveToRelative(
            dx1 = 0.6494f,
            dy1 = 0.0f,
            dx2 = 1.2607f,
            dy2 = 0.3169f,
            dx3 = 1.6348f,
            dy3 = 0.8477f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.4668f,
            dy1 = 1.2129f,
            dx2 = 0.248f,
            dy2 = 1.8247f,
          )
          lineToRelative(dx = -8.5713f, dy = 23.9995f)
          curveToRelative(
            dx1 = -0.2852f,
            dy1 = 0.7949f,
            dx2 = -1.041f,
            dy2 = 1.3281f,
            dx3 = -1.8828f,
            dy3 = 1.3281f,
          )
          close()
          moveTo(x = 11.4102f, y = 3.9995f)
          lineTo(x = 2.8384f, y = 28.0f)
          horizontalLineToRelative(dx = 17.7524f)
          lineTo(x = 29.1621f, y = 3.9995f)
          horizontalLineTo(x = 11.4102f)
          close()
        }
      }.build()
      .also { _parallelogramOutline = it }
  }

@Suppress("ObjectPropertyName")
private var _parallelogramOutline: ImageVector? = null
