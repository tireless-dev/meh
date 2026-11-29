// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ChartDonut: ImageVector
  get() {
    val current = _chartDonut
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ChartDonut",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 16.0f, y = 4.0194f)
          curveToRelative(
            dx1 = -6.6167f,
            dy1 = 0.0f,
            dx2 = -12.0f,
            dy2 = 5.3833f,
            dx3 = -12.0f,
            dy3 = 12.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 5.3833f,
            dy1 = 12.0f,
            dx2 = 12.0f,
            dy2 = 12.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 12.0f,
            dy1 = -5.3833f,
            dx2 = 12.0f,
            dy2 = -12.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -5.3833f,
            dy1 = -12.0f,
            dx2 = -12.0f,
            dy2 = -12.0f,
          )
          close()
          moveTo(x = 11.0f, y = 16.0194f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -2.7568f,
            dx2 = 2.2432f,
            dy2 = -5.0f,
            dx3 = 5.0f,
            dy3 = -5.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 5.0f,
            dy1 = 2.2432f,
            dx2 = 5.0f,
            dy2 = 5.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -2.2432f,
            dy1 = 5.0f,
            dx2 = -5.0f,
            dy2 = 5.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -5.0f,
            dy1 = -2.2432f,
            dx2 = -5.0f,
            dy2 = -5.0f,
          )
          close()
          moveTo(x = 6.0f, y = 16.0194f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -5.1766f,
            dx2 = 3.9537f,
            dy2 = -9.4459f,
            dx3 = 9.0f,
            dy3 = -9.9493f,
          )
          verticalLineToRelative(dy = 3.0292f)
          curveToRelative(
            dx1 = -3.3866f,
            dy1 = 0.4878f,
            dx2 = -6.0f,
            dy2 = 3.4006f,
            dx3 = -6.0f,
            dy3 = 6.9202f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.5647f,
            dx2 = 0.5223f,
            dy2 = 3.0061f,
            dx3 = 1.393f,
            dy3 = 4.1729f,
          )
          lineToRelative(dx = -2.14f, dy = 2.14f)
          curveToRelative(
            dx1 = -1.4066f,
            dy1 = -1.723f,
            dx2 = -2.2531f,
            dy2 = -3.9203f,
            dx3 = -2.2531f,
            dy3 = -6.3129f,
          )
          horizontalLineToRelative(dx = 0.0001f)
          close()
          moveTo(x = 16.0f, y = 26.0194f)
          curveToRelative(
            dx1 = -2.4028f,
            dy1 = 0.0f,
            dx2 = -4.6096f,
            dy2 = -0.8528f,
            dx3 = -6.3358f,
            dy3 = -2.2703f,
          )
          lineToRelative(dx = 2.14f, dy = -2.1399f)
          curveToRelative(
            dx1 = 1.1708f,
            dy1 = 0.8811f,
            dx2 = 2.6209f,
            dy2 = 1.4102f,
            dx3 = 4.1958f,
            dy3 = 1.4102f,
          )
          curveToRelative(
            dx1 = 3.8599f,
            dy1 = 0.0f,
            dx2 = 7.0f,
            dy2 = -3.1401f,
            dx3 = 7.0f,
            dy3 = -7.0f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -3.5195f,
            dx2 = -2.6134f,
            dy2 = -6.4324f,
            dx3 = -6.0f,
            dy3 = -6.9202f,
          )
          verticalLineToRelative(dy = -3.0292f)
          curveToRelative(
            dx1 = 5.0463f,
            dy1 = 0.5034f,
            dx2 = 9.0f,
            dy2 = 4.7727f,
            dx3 = 9.0f,
            dy3 = 9.9493f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 5.5142f,
            dx2 = -4.4858f,
            dy2 = 10.0f,
            dx3 = -10.0f,
            dy3 = 10.0f,
          )
          horizontalLineToRelative(dx = 0.0f)
          close()
        }
      }.build()
      .also { _chartDonut = it }
  }

@Suppress("ObjectPropertyName")
private var _chartDonut: ImageVector? = null
