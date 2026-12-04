// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.enterprise.appcatalogue

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Beacon: ImageVector
  get() {
    val current = _beacon
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.Beacon",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 16.0f, y = 30.0f)
          curveToRelative(
            dx1 = -0.4072f,
            dy1 = 0.0f,
            dx2 = -0.7739f,
            dy2 = -0.2471f,
            dx3 = -0.9268f,
            dy3 = -0.624f,
          )
          lineToRelative(dx = -3.5908f, dy = -8.8584f)
          lineToRelative(dx = -8.8579f, dy = -3.5908f)
          curveToRelative(
            dx1 = -0.3774f,
            dy1 = -0.1528f,
            dx2 = -0.6245f,
            dy2 = -0.5195f,
            dx3 = -0.6245f,
            dy3 = -0.9268f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.2471f,
            dy1 = -0.7739f,
            dx2 = 0.6245f,
            dy2 = -0.9268f,
          )
          lineToRelative(dx = 8.8579f, dy = -3.5908f)
          lineToRelative(dx = 3.5908f, dy = -8.8579f)
          curveToRelative(
            dx1 = 0.1528f,
            dy1 = -0.3774f,
            dx2 = 0.5195f,
            dy2 = -0.6245f,
            dx3 = 0.9268f,
            dy3 = -0.6245f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.7739f,
            dy1 = 0.2471f,
            dx2 = 0.9268f,
            dy2 = 0.6245f,
          )
          lineToRelative(dx = 3.5908f, dy = 8.8579f)
          lineToRelative(dx = 8.8584f, dy = 3.5908f)
          curveToRelative(
            dx1 = 0.377f,
            dy1 = 0.1528f,
            dx2 = 0.624f,
            dy2 = 0.5195f,
            dx3 = 0.624f,
            dy3 = 0.9268f,
          )
          reflectiveCurveToRelative(
            dx1 = -0.2471f,
            dy1 = 0.7739f,
            dx2 = -0.624f,
            dy2 = 0.9268f,
          )
          lineToRelative(dx = -8.8584f, dy = 3.5908f)
          lineToRelative(dx = -3.5908f, dy = 8.8584f)
          curveToRelative(
            dx1 = -0.1528f,
            dy1 = 0.377f,
            dx2 = -0.5195f,
            dy2 = 0.624f,
            dx3 = -0.9268f,
            dy3 = 0.624f,
          )
          close()
          moveTo(x = 5.6616f, y = 16.0f)
          lineToRelative(dx = 6.9639f, dy = 2.8232f)
          curveToRelative(
            dx1 = 0.251f,
            dy1 = 0.1016f,
            dx2 = 0.4497f,
            dy2 = 0.3008f,
            dx3 = 0.5513f,
            dy3 = 0.5508f,
          )
          lineToRelative(dx = 2.8232f, dy = 6.9639f)
          lineToRelative(dx = 2.8232f, dy = -6.9639f)
          curveToRelative(
            dx1 = 0.1016f,
            dy1 = -0.25f,
            dx2 = 0.3008f,
            dy2 = -0.4492f,
            dx3 = 0.5508f,
            dy3 = -0.5508f,
          )
          lineToRelative(dx = 6.9639f, dy = -2.8232f)
          lineToRelative(dx = -6.9639f, dy = -2.8232f)
          curveToRelative(
            dx1 = -0.25f,
            dy1 = -0.1016f,
            dx2 = -0.4492f,
            dy2 = -0.3003f,
            dx3 = -0.5508f,
            dy3 = -0.5513f,
          )
          lineToRelative(dx = -2.8232f, dy = -6.9639f)
          lineToRelative(dx = -2.8232f, dy = 6.9639f)
          curveToRelative(
            dx1 = -0.1016f,
            dy1 = 0.251f,
            dx2 = -0.3003f,
            dy2 = 0.4497f,
            dx3 = -0.5513f,
            dy3 = 0.5513f,
          )
          lineToRelative(dx = -6.9639f, dy = 2.8232f)
          close()
          moveTo(x = 16.0f, y = 14.5f)
          curveToRelative(
            dx1 = 0.8284f,
            dy1 = 0.0f,
            dx2 = 1.5f,
            dy2 = 0.6716f,
            dx3 = 1.5f,
            dy3 = 1.5f,
          )
          reflectiveCurveToRelative(
            dx1 = -0.6716f,
            dy1 = 1.5f,
            dx2 = -1.5f,
            dy2 = 1.5f,
          )
          reflectiveCurveToRelative(
            dx1 = -1.5f,
            dy1 = -0.6716f,
            dx2 = -1.5f,
            dy2 = -1.5f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.6716f,
            dy1 = -1.5f,
            dx2 = 1.5f,
            dy2 = -1.5f,
          )
          close()
        }
      }.build()
      .also { _beacon = it }
  }

@Suppress("ObjectPropertyName")
private var _beacon: ImageVector? = null
