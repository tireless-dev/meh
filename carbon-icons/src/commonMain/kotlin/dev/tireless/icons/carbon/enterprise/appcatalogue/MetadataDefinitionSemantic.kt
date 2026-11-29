// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.enterprise.appcatalogue

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val MetadataDefinitionSemantic: ImageVector
  get() {
    val current = _metadataDefinitionSemantic
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.MetadataDefinitionSemantic",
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
          horizontalLineToRelative(dx = 24.0f)
          curveToRelative(
            dx1 = 1.1025f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.897f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 24.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = -0.8975f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          close()
          moveTo(x = 4.0f, y = 4.0f)
          lineToRelative(dx = -0.001f, dy = 0.0474f)
          lineToRelative(dx = 0.001f, dy = 23.9526f)
          horizontalLineToRelative(dx = 24.0f)
          verticalLineTo(y = 4.0f)
          horizontalLineTo(x = 4.0f)
          close()
          moveTo(x = 23.0f, y = 14.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 3.0f)
          close()
          moveTo(x = 18.0f, y = 18.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -4.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          close()
        }
      }.build()
      .also { _metadataDefinitionSemantic = it }
  }

@Suppress("ObjectPropertyName")
private var _metadataDefinitionSemantic: ImageVector? = null
