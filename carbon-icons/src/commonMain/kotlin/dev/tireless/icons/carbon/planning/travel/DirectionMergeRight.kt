// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.planning.travel

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val DirectionMergeRight: ImageVector
  get() {
    val current = _directionMergeRight
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.DirectionMergeRight",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 22.0f, y = 28.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -6.3428f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.8018f,
            dx2 = -0.3125f,
            dy2 = -1.5557f,
            dx3 = -0.8789f,
            dy3 = -2.1221f,
          )
          lineToRelative(dx = -2.1211f, dy = -2.1211f)
          verticalLineToRelative(dy = 4.5859f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineTo(y = 7.8257f)
          lineToRelative(dx = -4.5938f, dy = 4.5825f)
          lineToRelative(dx = -1.4121f, dy = -1.416f)
          lineToRelative(dx = 7.0059f, dy = -6.9893f)
          lineToRelative(dx = 7.0059f, dy = 6.9893f)
          lineToRelative(dx = -1.4121f, dy = 1.416f)
          lineToRelative(dx = -4.5938f, dy = -4.5825f)
          verticalLineToRelative(dy = 5.5176f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.8013f,
            dx2 = 0.3125f,
            dy2 = 1.5547f,
            dx3 = 0.8789f,
            dy3 = 2.1206f,
          )
          lineToRelative(dx = 2.6562f, dy = 2.6572f)
          curveToRelative(
            dx1 = 0.9443f,
            dy1 = 0.9443f,
            dx2 = 1.4648f,
            dy2 = 2.2002f,
            dx3 = 1.4648f,
            dy3 = 3.5361f,
          )
          verticalLineToRelative(dy = 6.3428f)
          close()
        }
      }.build()
      .also { _directionMergeRight = it }
  }

@Suppress("ObjectPropertyName")
private var _directionMergeRight: ImageVector? = null
