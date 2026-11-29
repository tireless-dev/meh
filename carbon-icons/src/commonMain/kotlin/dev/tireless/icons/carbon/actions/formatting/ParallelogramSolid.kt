// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.formatting

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ParallelogramSolid: ImageVector
  get() {
    val current = _parallelogramSolid
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ParallelogramSolid",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 9.526f, y = 3.3273f)
          curveToRelative(
            dx1 = 0.2843f,
            dy1 = -0.796f,
            dx2 = 1.0382f,
            dy2 = -1.3273f,
            dx3 = 1.8834f,
            dy3 = -1.3273f,
          )
          horizontalLineToRelative(dx = 17.7526f)
          curveToRelative(
            dx1 = 1.3831f,
            dy1 = 0.0f,
            dx2 = 2.3486f,
            dy2 = 1.3702f,
            dx3 = 1.8835f,
            dy3 = 2.6727f,
          )
          lineToRelative(dx = -8.5715f, dy = 24.0f)
          curveToRelative(
            dx1 = -0.2842f,
            dy1 = 0.796f,
            dx2 = -1.0382f,
            dy2 = 1.3273f,
            dx3 = -1.8834f,
            dy3 = 1.3273f,
          )
          horizontalLineTo(x = 2.838f)
          curveToRelative(
            dx1 = -1.3831f,
            dy1 = 0.0f,
            dx2 = -2.3487f,
            dy2 = -1.3702f,
            dx3 = -1.8835f,
            dy3 = -2.6727f,
          )
          lineTo(x = 9.526f, y = 3.3273f)
          close()
        }
      }.build()
      .also { _parallelogramSolid = it }
  }

@Suppress("ObjectPropertyName")
private var _parallelogramSolid: ImageVector? = null
