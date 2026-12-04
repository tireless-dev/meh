// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.enterprise.commerce

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ReceiptVerification: ImageVector
  get() {
    val current = _receiptVerification
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.ReceiptVerification",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 25.0f, y = 2.0f)
          horizontalLineTo(x = 7.0f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.9f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 25.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.55f,
            dx2 = 0.45f,
            dy2 = 1.0f,
            dx3 = 1.0f,
            dy3 = 1.0f,
          )
          horizontalLineToRelative(dx = 1.0f)
          curveToRelative(
            dx1 = 0.31f,
            dy1 = 0.0f,
            dx2 = 0.61f,
            dy2 = -0.15f,
            dx3 = 0.8f,
            dy3 = -0.4f,
          )
          lineToRelative(dx = 2.2f, dy = -2.93f)
          lineToRelative(dx = 2.2f, dy = 2.93f)
          curveToRelative(
            dx1 = 0.17f,
            dy1 = 0.23f,
            dx2 = 0.44f,
            dy2 = 0.38f,
            dx3 = 0.73f,
            dy3 = 0.4f,
          )
          horizontalLineToRelative(dx = 0.07f)
          verticalLineToRelative(dy = -2.67f)
          lineToRelative(dx = -2.2f, dy = -2.93f)
          curveToRelative(
            dx1 = -0.38f,
            dy1 = -0.5f,
            dx2 = -1.22f,
            dy2 = -0.5f,
            dx3 = -1.6f,
            dy3 = 0.0f,
          )
          lineToRelative(dx = -2.2f, dy = 2.93f)
          verticalLineTo(y = 4.0f)
          horizontalLineToRelative(dx = 18.0f)
          verticalLineToRelative(dy = 14.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineTo(y = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1f,
            dx2 = -0.9f,
            dy2 = -2.0f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          close()
          moveTo(x = 26.54f, y = 20.54f)
          lineToRelative(dx = -6.54f, dy = 6.55f)
          lineToRelative(dx = -2.79f, dy = -2.8f)
          lineToRelative(dx = -1.42f, dy = 1.42f)
          lineToRelative(dx = 3.5f, dy = 3.5f)
          curveToRelative(
            dx1 = 0.2f,
            dy1 = 0.19f,
            dx2 = 0.45f,
            dy2 = 0.29f,
            dx3 = 0.71f,
            dy3 = 0.29f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.51f,
            dy1 = -0.1f,
            dx2 = 0.71f,
            dy2 = -0.29f,
          )
          lineToRelative(dx = 7.25f, dy = -7.25f)
          lineToRelative(dx = -1.42f, dy = -1.42f)
          close()
          moveTo(x = 21.0f, y = 16.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -2.0f)
          close()
          moveTo(x = 9.0f, y = 16.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 8.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -8.0f)
          close()
          moveTo(x = 21.0f, y = 12.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -2.0f)
          close()
          moveTo(x = 9.0f, y = 12.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 8.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -8.0f)
          close()
          moveTo(x = 9.0f, y = 8.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 14.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -14.0f)
          close()
        }
      }.build()
      .also { _receiptVerification = it }
  }

@Suppress("ObjectPropertyName")
private var _receiptVerification: ImageVector? = null
