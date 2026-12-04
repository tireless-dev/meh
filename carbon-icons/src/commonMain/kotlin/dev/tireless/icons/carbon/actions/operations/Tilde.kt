// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.operations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Tilde: ImageVector
  get() {
    val current = _tilde
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.Tilde",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 19.9805f, y = 18.5488f)
          curveToRelative(
            dx1 = -1.6572f,
            dy1 = 0.0f,
            dx2 = -3.1748f,
            dy2 = -0.7959f,
            dx3 = -4.541f,
            dy3 = -1.7207f,
          )
          curveToRelative(
            dx1 = -3.5117f,
            dy1 = -2.375f,
            dx2 = -5.25f,
            dy2 = -1.1172f,
            dx3 = -6.729f,
            dy3 = 0.376f,
          )
          lineToRelative(dx = -1.4209f, dy = -1.4077f)
          curveToRelative(
            dx1 = 1.9028f,
            dy1 = -1.9233f,
            dx2 = 4.6768f,
            dy2 = -3.731f,
            dx3 = 9.2705f,
            dy3 = -0.6245f,
          )
          curveToRelative(
            dx1 = 2.4849f,
            dy1 = 1.6802f,
            dx2 = 4.2925f,
            dy2 = 2.1191f,
            dx3 = 6.7241f,
            dy3 = -0.3706f,
          )
          lineToRelative(dx = 1.4316f, dy = 1.3975f)
          curveToRelative(
            dx1 = -1.6826f,
            dy1 = 1.7231f,
            dx2 = -3.2637f,
            dy2 = 2.3501f,
            dx3 = -4.7354f,
            dy3 = 2.3501f,
          )
          close()
        }
      }.build()
      .also { _tilde = it }
  }

@Suppress("ObjectPropertyName")
private var _tilde: ImageVector? = null
