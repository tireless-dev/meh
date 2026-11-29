// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.enterprise.ai

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val VoiceMode: ImageVector
  get() {
    val current = _voiceMode
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.VoiceMode",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 17.0f, y = 29.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineTo(y = 3.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 26.0f)
          close()
          moveTo(x = 23.0f, y = 6.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 20.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineTo(y = 6.0f)
          close()
          moveTo(x = 11.0f, y = 6.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 20.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineTo(y = 6.0f)
          close()
          moveTo(x = 5.0f, y = 11.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 10.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -10.0f)
          close()
          moveTo(x = 29.0f, y = 11.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 10.0f)
          horizontalLineToRelative(dx = 2.0031f)
          reflectiveCurveToRelative(
            dx1 = -0.0031f,
            dy1 = -10.0f,
            dx2 = -0.0031f,
            dy2 = -10.0f,
          )
          close()
        }
      }.build()
      .also { _voiceMode = it }
  }

@Suppress("ObjectPropertyName")
private var _voiceMode: ImageVector? = null
