// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.operations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val BpmnConditionalFill: ImageVector
  get() {
    val current = _bpmnConditionalFill
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.BpmnConditionalFill",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 26.0f, y = 2.0f)
          horizontalLineTo(x = 6.0f)
          curveToRelative(
            dx1 = -0.5522f,
            dy1 = 0.0f,
            dx2 = -1.0f,
            dy2 = 0.4478f,
            dx3 = -1.0f,
            dy3 = 1.0f,
          )
          verticalLineToRelative(dy = 26.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.5522f,
            dx2 = 0.4478f,
            dy2 = 1.0f,
            dx3 = 1.0f,
            dy3 = 1.0f,
          )
          horizontalLineToRelative(dx = 20.0f)
          curveToRelative(
            dx1 = 0.5522f,
            dy1 = 0.0f,
            dx2 = 1.0f,
            dy2 = -0.4478f,
            dx3 = 1.0f,
            dy3 = -1.0f,
          )
          verticalLineTo(y = 3.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.5522f,
            dx2 = -0.4478f,
            dy2 = -1.0f,
            dx3 = -1.0f,
            dy3 = -1.0f,
          )
          close()
          moveTo(x = 10.0f, y = 7.0f)
          horizontalLineToRelative(dx = 7.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -7.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 22.0f, y = 24.0f)
          horizontalLineToRelative(dx = -12.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 12.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 22.0f, y = 19.0f)
          horizontalLineToRelative(dx = -12.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 12.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 22.0f, y = 14.0f)
          horizontalLineToRelative(dx = -12.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 12.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
        }
      }.build()
      .also { _bpmnConditionalFill = it }
  }

@Suppress("ObjectPropertyName")
private var _bpmnConditionalFill: ImageVector? = null
