// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.status

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ShieldAlert: ImageVector
  get() {
    val current = _shieldAlert
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ShieldAlert",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 17.0f, y = 18.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineTo(y = 7.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 11.0f)
          close()
          moveTo(x = 14.5f, y = 22.5f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.8284f,
            dx2 = 0.6716f,
            dy2 = 1.5f,
            dx3 = 1.5f,
            dy3 = 1.5f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.5f,
            dy1 = -0.6716f,
            dx2 = 1.5f,
            dy2 = -1.5f,
          )
          reflectiveCurveToRelative(
            dx1 = -0.6716f,
            dy1 = -1.5f,
            dx2 = -1.5f,
            dy2 = -1.5f,
          )
          reflectiveCurveToRelative(
            dx1 = -1.5f,
            dy1 = 0.6716f,
            dx2 = -1.5f,
            dy2 = 1.5f,
          )
          close()
          moveTo(x = 16.479f, y = 29.8779f)
          lineToRelative(dx = 5.7856f, dy = -3.1562f)
          curveToRelative(
            dx1 = 3.5381f,
            dy1 = -1.9297f,
            dx2 = 5.7354f,
            dy2 = -5.6543f,
            dx3 = 5.7354f,
            dy3 = -9.7217f,
          )
          verticalLineTo(y = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = -0.8975f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          horizontalLineTo(x = 6.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.897f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 13.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 4.0674f,
            dx2 = 2.1978f,
            dy2 = 7.792f,
            dx3 = 5.7349f,
            dy3 = 9.7217f,
          )
          lineToRelative(dx = 5.7861f, dy = 3.1562f)
          curveToRelative(
            dx1 = 0.1494f,
            dy1 = 0.0811f,
            dx2 = 0.314f,
            dy2 = 0.1221f,
            dx3 = 0.479f,
            dy3 = 0.1221f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.3296f,
            dy1 = -0.041f,
            dx2 = 0.479f,
            dy2 = -0.1221f,
          )
          close()
          moveTo(x = 26.0f, y = 4.0f)
          verticalLineToRelative(dy = 13.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 3.335f,
            dx2 = -1.7979f,
            dy2 = 6.3867f,
            dx3 = -4.6924f,
            dy3 = 7.9658f,
          )
          lineToRelative(dx = -5.3076f, dy = 2.8955f)
          lineToRelative(dx = -5.3071f, dy = -2.8955f)
          curveToRelative(
            dx1 = -2.8945f,
            dy1 = -1.5791f,
            dx2 = -4.6929f,
            dy2 = -4.6309f,
            dx3 = -4.6929f,
            dy3 = -7.9658f,
          )
          verticalLineTo(y = 4.0f)
          horizontalLineToRelative(dx = 20.0f)
          close()
        }
      }.build()
      .also { _shieldAlert = it }
  }

@Suppress("ObjectPropertyName")
private var _shieldAlert: ImageVector? = null
