// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.planning.travel

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val DirectionMergeLeftFilled: ImageVector
  get() {
    val current = _directionMergeLeftFilled
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.DirectionMergeLeftFilled",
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
          moveTo(x = 21.59f, y = 13.41f)
          lineToRelative(dx = -4.59f, dy = -4.58f)
          verticalLineToRelative(dy = 13.17f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.59f)
          lineToRelative(dx = -2.12f, dy = 2.13f)
          curveToRelative(
            dx1 = -0.57f,
            dy1 = 0.56f,
            dx2 = -0.88f,
            dy2 = 1.32f,
            dx3 = -0.88f,
            dy3 = 2.12f,
          )
          verticalLineToRelative(dy = 4.34f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -4.34f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.34f,
            dx2 = 0.52f,
            dy2 = -2.59f,
            dx3 = 1.46f,
            dy3 = -3.54f,
          )
          lineToRelative(dx = 2.66f, dy = -2.66f)
          curveToRelative(
            dx1 = 0.56f,
            dy1 = -0.55f,
            dx2 = 0.88f,
            dy2 = -1.33f,
            dx3 = 0.88f,
            dy3 = -2.12f,
          )
          verticalLineToRelative(dy = -4.51f)
          lineToRelative(dx = -4.59f, dy = 4.58f)
          lineToRelative(dx = -1.42f, dy = -1.42f)
          lineToRelative(dx = 7.01f, dy = -6.99f)
          lineToRelative(dx = 7.01f, dy = 6.99f)
          lineToRelative(dx = -1.42f, dy = 1.42f)
          close()
        }
      }.build()
      .also { _directionMergeLeftFilled = it }
  }

@Suppress("ObjectPropertyName")
private var _directionMergeLeftFilled: ImageVector? = null
