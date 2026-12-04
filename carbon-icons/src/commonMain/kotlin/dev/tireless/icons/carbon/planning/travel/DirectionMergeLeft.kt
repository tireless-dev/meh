// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.planning.travel

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val DirectionMergeLeft: ImageVector
  get() {
    val current = _directionMergeLeft
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.DirectionMergeLeft",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 12.0f, y = 28.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -6.3428f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.3359f,
            dx2 = 0.52f,
            dy2 = -2.5918f,
            dx3 = 1.4644f,
            dy3 = -3.5361f,
          )
          lineToRelative(dx = 2.6572f, dy = -2.6567f)
          curveToRelative(
            dx1 = 0.5581f,
            dy1 = -0.5586f,
            dx2 = 0.8784f,
            dy2 = -1.3315f,
            dx3 = 0.8784f,
            dy3 = -2.1211f,
          )
          verticalLineToRelative(dy = -5.5176f)
          lineToRelative(dx = -4.5938f, dy = 4.5825f)
          lineToRelative(dx = -1.4121f, dy = -1.416f)
          lineToRelative(dx = 7.0059f, dy = -6.9893f)
          lineToRelative(dx = 7.0059f, dy = 6.9893f)
          lineToRelative(dx = -1.4121f, dy = 1.416f)
          lineToRelative(dx = -4.5938f, dy = -4.5825f)
          verticalLineToRelative(dy = 14.1743f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.5859f)
          lineToRelative(dx = -2.1216f, dy = 2.1211f)
          curveToRelative(
            dx1 = -0.5664f,
            dy1 = 0.5664f,
            dx2 = -0.8784f,
            dy2 = 1.3203f,
            dx3 = -0.8784f,
            dy3 = 2.1221f,
          )
          verticalLineToRelative(dy = 6.3428f)
          close()
        }
      }.build()
      .also { _directionMergeLeft = it }
  }

@Suppress("ObjectPropertyName")
private var _directionMergeLeft: ImageVector? = null
