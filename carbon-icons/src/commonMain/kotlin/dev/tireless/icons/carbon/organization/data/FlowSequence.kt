// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val FlowSequence: ImageVector
  get() {
    val current = _flowSequence
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.FlowSequence",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 20.0f, y = 23.0f)
          horizontalLineToRelative(dx = -8.1f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.4f,
            dx2 = -0.2f,
            dy2 = -0.7f,
            dx3 = -0.4f,
            dy3 = -1.0f,
          )
          lineToRelative(dx = 10.5f, dy = -10.5f)
          curveToRelative(
            dx1 = 0.6f,
            dy1 = 0.4f,
            dx2 = 1.3f,
            dy2 = 0.6f,
            dx3 = 2.0f,
            dy3 = 0.6f,
          )
          curveToRelative(
            dx1 = 2.2f,
            dy1 = 0.0f,
            dx2 = 4.0f,
            dy2 = -1.8f,
            dx3 = 4.0f,
            dy3 = -4.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -1.8f,
            dy1 = -4.0f,
            dx2 = -4.0f,
            dy2 = -4.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -3.4f,
            dy1 = 1.3f,
            dx2 = -3.9f,
            dy2 = 3.0f,
          )
          horizontalLineToRelative(dx = -7.1f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 7.1f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.4f,
            dx2 = 0.2f,
            dy2 = 0.7f,
            dx3 = 0.4f,
            dy3 = 1.0f,
          )
          lineToRelative(dx = -10.5f, dy = 10.5f)
          curveToRelative(
            dx1 = -0.6f,
            dy1 = -0.4f,
            dx2 = -1.3f,
            dy2 = -0.6f,
            dx3 = -2.0f,
            dy3 = -0.6f,
          )
          curveToRelative(
            dx1 = -2.2f,
            dy1 = 0.0f,
            dx2 = -4.0f,
            dy2 = 1.8f,
            dx3 = -4.0f,
            dy3 = 4.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.8f,
            dy1 = 4.0f,
            dx2 = 4.0f,
            dy2 = 4.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 3.4f,
            dy1 = -1.3f,
            dx2 = 3.9f,
            dy2 = -3.0f,
          )
          horizontalLineToRelative(dx = 8.1f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = 8.0f)
          verticalLineToRelative(dy = -8.0f)
          horizontalLineToRelative(dx = -8.0f)
          verticalLineToRelative(dy = 3.0f)
          close()
          moveTo(x = 24.0f, y = 6.0f)
          curveToRelative(
            dx1 = 1.1f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = 0.9f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -0.9f,
            dy1 = 2.0f,
            dx2 = -2.0f,
            dy2 = 2.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -2.0f,
            dy1 = -0.9f,
            dx2 = -2.0f,
            dy2 = -2.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.9f,
            dy1 = -2.0f,
            dx2 = 2.0f,
            dy2 = -2.0f,
          )
          close()
          moveTo(x = 8.0f, y = 26.0f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.9f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.9f,
            dy1 = -2.0f,
            dx2 = 2.0f,
            dy2 = -2.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 2.0f,
            dy1 = 0.9f,
            dx2 = 2.0f,
            dy2 = 2.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -0.9f,
            dy1 = 2.0f,
            dx2 = -2.0f,
            dy2 = 2.0f,
          )
          close()
          moveTo(x = 22.0f, y = 22.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -4.0f)
          close()
          moveTo(x = 4.0f, y = 12.0f)
          verticalLineTo(y = 4.0f)
          lineToRelative(dx = 7.0f, dy = 4.0f)
          lineToRelative(dx = -7.0f, dy = 4.0f)
          close()
        }
      }.build()
      .also { _flowSequence = it }
  }

@Suppress("ObjectPropertyName")
private var _flowSequence: ImageVector? = null
