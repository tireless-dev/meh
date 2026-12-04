// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.enterprise.commerce

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val PaymentMethods: ImageVector
  get() {
    val current = _paymentMethods
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.PaymentMethods",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 5.0f, y = 26.0f)
          verticalLineTo(y = 15.8281f)
          lineToRelative(dx = -3.5859f, dy = 3.586f)
          lineTo(x = 0.0f, y = 18.0f)
          lineToRelative(dx = 6.0f, dy = -6.0f)
          lineToRelative(dx = 6.0f, dy = 6.0f)
          lineToRelative(dx = -1.4141f, dy = 1.4141f)
          lineToRelative(dx = -3.5859f, dy = -3.586f)
          verticalLineToRelative(dy = 10.1719f)
          horizontalLineToRelative(dx = 12.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineTo(x = 7.0f)
          curveToRelative(
            dx1 = -1.104f,
            dy1 = -0.0013f,
            dx2 = -1.9987f,
            dy2 = -0.896f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          close()
        }
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 31.0f, y = 18.0f)
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -1.0f)
          curveToRelative(
            dx1 = -1.1046f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.8954f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 2.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1046f,
            dx2 = 0.8954f,
            dy2 = 2.0f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -6.0f)
          reflectiveCurveToRelative(
            dx1 = 0.0f,
            dy1 = 2.0f,
            dx2 = 0.0f,
            dy2 = 2.0f,
          )
          horizontalLineToRelative(dx = 3.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 1.0f)
          curveToRelative(
            dx1 = 1.1046f,
            dy1 = 0.0f,
            dx2 = 2.0f,
            dy2 = -0.8954f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          verticalLineToRelative(dy = -2.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1046f,
            dx2 = -0.8954f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
        }
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 28.0f, y = 12.0f)
          verticalLineTo(y = 6.0f)
          curveToRelative(
            dx1 = -0.0012f,
            dy1 = -1.104f,
            dx2 = -0.896f,
            dy2 = -1.9988f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          horizontalLineTo(x = 12.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 14.0f)
          verticalLineToRelative(dy = 6.0f)
        }
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 2.0f, y = 6.0f)
          horizontalLineTo(x = 7.0f)
          verticalLineTo(y = 8.0f)
          horizontalLineTo(x = 2.0f)
          close()
        }
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 2.0f, y = 2.0f)
          horizontalLineTo(x = 10.0f)
          verticalLineTo(y = 4.0f)
          horizontalLineTo(x = 2.0f)
          close()
        }
      }.build()
      .also { _paymentMethods = it }
  }

@Suppress("ObjectPropertyName")
private var _paymentMethods: ImageVector? = null
