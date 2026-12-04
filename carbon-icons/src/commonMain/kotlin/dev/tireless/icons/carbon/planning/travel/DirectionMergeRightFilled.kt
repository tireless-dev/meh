// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.planning.travel

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val DirectionMergeRightFilled: ImageVector
  get() {
    val current = _directionMergeRightFilled
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.DirectionMergeRightFilled",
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
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.9f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 24.0f)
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
          moveTo(x = 17.88f, y = 15.46f)
          lineToRelative(dx = 2.66f, dy = 2.66f)
          curveToRelative(
            dx1 = 0.94f,
            dy1 = 0.95f,
            dx2 = 1.46f,
            dy2 = 2.2f,
            dx3 = 1.46f,
            dy3 = 3.54f,
          )
          verticalLineToRelative(dy = 4.34f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.34f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.8f,
            dx2 = -0.31f,
            dy2 = -1.56f,
            dx3 = -0.88f,
            dy3 = -2.12f,
          )
          lineToRelative(dx = -2.12f, dy = -2.13f)
          verticalLineToRelative(dy = 4.59f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -13.17f)
          lineToRelative(dx = -4.59f, dy = 4.58f)
          lineToRelative(dx = -1.42f, dy = -1.42f)
          lineToRelative(dx = 7.01f, dy = -6.99f)
          lineToRelative(dx = 7.01f, dy = 6.99f)
          lineToRelative(dx = -1.42f, dy = 1.42f)
          lineToRelative(dx = -4.59f, dy = -4.58f)
          verticalLineToRelative(dy = 4.51f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.8f,
            dx2 = 0.31f,
            dy2 = 1.56f,
            dx3 = 0.88f,
            dy3 = 2.12f,
          )
          close()
        }
      }.build()
      .also { _directionMergeRightFilled = it }
  }

@Suppress("ObjectPropertyName")
private var _directionMergeRightFilled: ImageVector? = null
