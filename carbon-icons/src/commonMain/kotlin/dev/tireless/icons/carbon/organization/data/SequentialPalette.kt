// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val SequentialPalette: ImageVector
  get() {
    val current = _sequentialPalette
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.SequentialPalette",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 9.9961f, y = 20.0f)
          horizontalLineTo(x = 2.0f)
          verticalLineToRelative(dy = -7.994f)
          horizontalLineToRelative(dx = 7.9961f)
          verticalLineToRelative(dy = 7.994f)
          close()
          moveTo(x = 3.999f, y = 18.0015f)
          horizontalLineToRelative(dx = 3.9981f)
          verticalLineToRelative(dy = -3.997f)
          horizontalLineToRelative(dx = -3.9981f)
          verticalLineToRelative(dy = 3.997f)
          close()
          moveTo(x = 30.0f, y = 12.0f)
          horizontalLineToRelative(dx = -7.9961f)
          verticalLineToRelative(dy = 7.994f)
          horizontalLineToRelative(dx = 7.9961f)
          verticalLineToRelative(dy = -7.994f)
          close()
          moveTo(x = 12.0151f, y = 12.006f)
          verticalLineToRelative(dy = 7.994f)
          horizontalLineToRelative(dx = 7.9961f)
          verticalLineToRelative(dy = -7.994f)
          reflectiveCurveToRelative(
            dx1 = -7.9961f,
            dy1 = 0.0f,
            dx2 = -7.9961f,
            dy2 = 0.0f,
          )
          close()
          moveTo(x = 14.0142f, y = 17.9762f)
          verticalLineToRelative(dy = -3.9717f)
          horizontalLineToRelative(dx = 3.9728f)
          reflectiveCurveToRelative(
            dx1 = -3.9728f,
            dy1 = 3.9717f,
            dx2 = -3.9728f,
            dy2 = 3.9717f,
          )
          close()
        }
      }.build()
      .also { _sequentialPalette = it }
  }

@Suppress("ObjectPropertyName")
private var _sequentialPalette: ImageVector? = null
