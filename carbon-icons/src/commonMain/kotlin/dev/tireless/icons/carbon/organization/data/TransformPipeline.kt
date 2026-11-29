// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val TransformPipeline: ImageVector
  get() {
    val current = _transformPipeline
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.TransformPipeline",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 25.0f, y = 11.0f)
          lineToRelative(dx = -1.4f, dy = 1.4f)
          lineToRelative(dx = 2.6f, dy = 2.6f)
          horizontalLineToRelative(dx = -5.2f)
          verticalLineToRelative(dy = -2.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1f,
            dx2 = -0.9f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = -6.0f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.9f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -3.2f)
          curveToRelative(
            dx1 = -0.4f,
            dy1 = -1.2f,
            dx2 = -1.5f,
            dy2 = -2.0f,
            dx3 = -2.8f,
            dy3 = -2.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -3.0f,
            dy1 = 1.3f,
            dx2 = -3.0f,
            dy2 = 3.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.3f,
            dy1 = 3.0f,
            dx2 = 3.0f,
            dy2 = 3.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 2.4f,
            dy1 = -0.8f,
            dx2 = 2.8f,
            dy2 = -2.0f,
          )
          horizontalLineToRelative(dx = 3.2f)
          verticalLineToRelative(dy = 2.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1f,
            dx2 = 0.9f,
            dy2 = 2.0f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 6.0f)
          curveToRelative(
            dx1 = 1.1f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = -0.9f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 5.2f)
          lineToRelative(dx = -2.6f, dy = 2.6f)
          lineToRelative(dx = 1.4f, dy = 1.4f)
          lineToRelative(dx = 5.0f, dy = -5.0f)
          lineToRelative(dx = -5.0f, dy = -5.0f)
          close()
          moveTo(x = 19.0f, y = 19.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -6.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 6.0f)
          close()
        }
      }.build()
      .also { _transformPipeline = it }
  }

@Suppress("ObjectPropertyName")
private var _transformPipeline: ImageVector? = null
