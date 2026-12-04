// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.operations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val UnassignedWorkOrder: ImageVector
  get() {
    val current = _unassignedWorkOrder
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.UnassignedWorkOrder",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 24.0f, y = 16.0f)
          curveToRelative(
            dx1 = -2.21f,
            dy1 = 0.0f,
            dx2 = -4.0f,
            dy2 = 1.79f,
            dx3 = -4.0f,
            dy3 = 4.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.79f,
            dy1 = 4.0f,
            dx2 = 4.0f,
            dy2 = 4.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 4.0f,
            dy1 = -1.79f,
            dx2 = 4.0f,
            dy2 = -4.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -1.79f,
            dy1 = -4.0f,
            dx2 = -4.0f,
            dy2 = -4.0f,
          )
          close()
          moveTo(x = 24.0f, y = 22.0f)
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
          moveTo(x = 27.0f, y = 25.0f)
          horizontalLineToRelative(dx = -6.0f)
          curveToRelative(
            dx1 = -1.65f,
            dy1 = 0.0f,
            dx2 = -3.0f,
            dy2 = 1.35f,
            dx3 = -3.0f,
            dy3 = 3.0f,
          )
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.55f,
            dx2 = 0.45f,
            dy2 = -1.0f,
            dx3 = 1.0f,
            dy3 = -1.0f,
          )
          horizontalLineToRelative(dx = 6.0f)
          curveToRelative(
            dx1 = 0.55f,
            dy1 = 0.0f,
            dx2 = 1.0f,
            dy2 = 0.45f,
            dx3 = 1.0f,
            dy3 = 1.0f,
          )
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.65f,
            dx2 = -1.35f,
            dy2 = -3.0f,
            dx3 = -3.0f,
            dy3 = -3.0f,
          )
          close()
          moveTo(x = 12.0f, y = 12.0f)
          verticalLineToRelative(dy = 7.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -7.0f)
          horizontalLineToRelative(dx = -2.0f)
          close()
          moveTo(x = 13.0f, y = 21.0f)
          curveToRelative(
            dx1 = -0.55f,
            dy1 = 0.0f,
            dx2 = -1.0f,
            dy2 = 0.45f,
            dx3 = -1.0f,
            dy3 = 1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.45f,
            dy1 = 1.0f,
            dx2 = 1.0f,
            dy2 = 1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.0f,
            dy1 = -0.45f,
            dx2 = 1.0f,
            dy2 = -1.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -0.45f,
            dy1 = -1.0f,
            dx2 = -1.0f,
            dy2 = -1.0f,
          )
          close()
          moveTo(x = 21.0f, y = 5.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = -1.0f)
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
          verticalLineToRelative(dy = 1.0f)
          horizontalLineToRelative(dx = -3.0f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.9f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 19.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1f,
            dx2 = 0.9f,
            dy2 = 2.0f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 9.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineTo(x = 5.0f)
          verticalLineTo(y = 7.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 10.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = 6.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1f,
            dx2 = -0.9f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 10.0f, y = 7.0f)
          verticalLineToRelative(dy = -3.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = 3.0f)
          horizontalLineToRelative(dx = -6.0f)
          close()
        }
      }.build()
      .also { _unassignedWorkOrder = it }
  }

@Suppress("ObjectPropertyName")
private var _unassignedWorkOrder: ImageVector? = null
