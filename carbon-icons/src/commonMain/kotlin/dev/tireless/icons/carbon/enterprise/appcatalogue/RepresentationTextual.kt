// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.enterprise.appcatalogue

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val RepresentationTextual: ImageVector
  get() {
    val current = _representationTextual
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.RepresentationTextual",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 28.0f, y = 30.0f)
          horizontalLineTo(x = 4.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8975f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          lineToRelative(dx = 0.0059f, dy = -24.1499f)
          curveToRelative(
            dx1 = 0.1084f,
            dy1 = -1.0776f,
            dx2 = 0.9639f,
            dy2 = -1.8501f,
            dx3 = 1.9941f,
            dy3 = -1.8501f,
          )
          horizontalLineToRelative(dx = 16.0898f)
          curveToRelative(
            dx1 = 0.4883f,
            dy1 = 0.0f,
            dx2 = 0.958f,
            dy2 = 0.1777f,
            dx3 = 1.3232f,
            dy3 = 0.5f,
          )
          lineToRelative(dx = 7.9102f, dy = 6.9795f)
          curveToRelative(
            dx1 = 0.4307f,
            dy1 = 0.3804f,
            dx2 = 0.6768f,
            dy2 = 0.9268f,
            dx3 = 0.6768f,
            dy3 = 1.5f,
          )
          verticalLineToRelative(dy = 17.0205f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = -0.8975f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 18.0f, y = 4.0f)
          lineToRelative(dx = -14.001f, dy = 0.0474f)
          lineToRelative(dx = 0.001f, dy = 23.9526f)
          horizontalLineToRelative(dx = 24.0f)
          verticalLineToRelative(dy = -15.0f)
          horizontalLineToRelative(dx = -8.0f)
          curveToRelative(
            dx1 = -1.1025f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.897f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -7.0f)
          close()
          moveTo(x = 20.0f, y = 4.0f)
          verticalLineToRelative(dy = 7.0f)
          lineToRelative(dx = 8.0f, dy = -0.0205f)
          lineToRelative(dx = -7.9102f, dy = -6.9795f)
          horizontalLineToRelative(dx = -0.0898f)
          close()
          moveTo(x = 13.0f, y = 12.0f)
          horizontalLineToRelative(dx = -7.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 7.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 11.0f, y = 8.0f)
          horizontalLineToRelative(dx = -5.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 5.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 15.1304f, y = 16.3164f)
          horizontalLineToRelative(dx = -3.2508f)
          verticalLineToRelative(dy = 9.6836f)
          horizontalLineToRelative(dx = -2.6143f)
          verticalLineToRelative(dy = -9.6836f)
          horizontalLineToRelative(dx = -3.2508f)
          verticalLineToRelative(dy = -2.322f)
          horizontalLineToRelative(dx = 9.1159f)
          verticalLineToRelative(dy = 2.322f)
          close()
          moveTo(x = 18.8037f, y = 26.0f)
          horizontalLineToRelative(dx = -2.5456f)
          verticalLineToRelative(dy = -9.03f)
          horizontalLineToRelative(dx = 2.5456f)
          verticalLineToRelative(dy = 1.9608f)
          horizontalLineToRelative(dx = 0.086f)
          curveToRelative(
            dx1 = 0.2064f,
            dy1 = -0.9976f,
            dx2 = 0.8944f,
            dy2 = -1.9608f,
            dx3 = 2.3048f,
            dy3 = -1.9608f,
          )
          horizontalLineToRelative(dx = 0.4472f)
          verticalLineToRelative(dy = 2.3736f)
          horizontalLineToRelative(dx = -0.6364f)
          curveToRelative(
            dx1 = -1.4792f,
            dy1 = 0.0f,
            dx2 = -2.2016f,
            dy2 = 0.3268f,
            dx3 = -2.2016f,
            dy3 = 1.376f,
          )
          verticalLineToRelative(dy = 5.2804f)
          close()
        }
      }.build()
      .also { _representationTextual = it }
  }

@Suppress("ObjectPropertyName")
private var _representationTextual: ImageVector? = null
