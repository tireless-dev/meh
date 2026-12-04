// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.operations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val BpmnConditionalOutline: ImageVector
  get() {
    val current = _bpmnConditionalOutline
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.BpmnConditionalOutline",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 10.0f, y = 17.0f)
          horizontalLineToRelative(dx = 12.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -12.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 10.0f, y = 22.0f)
          horizontalLineToRelative(dx = 12.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -12.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 10.0f, y = 12.0f)
          horizontalLineToRelative(dx = 12.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -12.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 10.0f, y = 7.0f)
          horizontalLineToRelative(dx = 7.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -7.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 26.0f, y = 30.0f)
          horizontalLineTo(x = 6.0f)
          curveToRelative(
            dx1 = -0.5522f,
            dy1 = 0.0f,
            dx2 = -1.0f,
            dy2 = -0.4473f,
            dx3 = -1.0f,
            dy3 = -1.0f,
          )
          verticalLineTo(y = 3.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.5522f,
            dx2 = 0.4478f,
            dy2 = -1.0f,
            dx3 = 1.0f,
            dy3 = -1.0f,
          )
          horizontalLineToRelative(dx = 20.0f)
          curveToRelative(
            dx1 = 0.5527f,
            dy1 = 0.0f,
            dx2 = 1.0f,
            dy2 = 0.4478f,
            dx3 = 1.0f,
            dy3 = 1.0f,
          )
          verticalLineToRelative(dy = 26.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.5527f,
            dx2 = -0.4473f,
            dy2 = 1.0f,
            dx3 = -1.0f,
            dy3 = 1.0f,
          )
          close()
          moveTo(x = 7.0f, y = 28.0f)
          horizontalLineToRelative(dx = 18.0f)
          verticalLineTo(y = 4.0f)
          horizontalLineTo(x = 7.0f)
          verticalLineToRelative(dy = 24.0f)
          close()
        }
      }.build()
      .also { _bpmnConditionalOutline = it }
  }

@Suppress("ObjectPropertyName")
private var _bpmnConditionalOutline: ImageVector? = null
