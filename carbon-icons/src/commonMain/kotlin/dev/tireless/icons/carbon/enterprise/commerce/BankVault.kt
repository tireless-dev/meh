// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.enterprise.commerce

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val BankVault: ImageVector
  get() {
    val current = _bankVault
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.BankVault",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 26.0f, y = 30.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineTo(x = 8.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -2.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.8975f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          verticalLineTo(y = 4.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.103f,
            dx2 = 0.897f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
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
          verticalLineToRelative(dy = 22.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = -0.8975f,
            dy2 = 2.0f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 4.0f, y = 4.0f)
          verticalLineToRelative(dy = 22.0f)
          horizontalLineToRelative(dx = 24.002f)
          lineToRelative(dx = -0.002f, dy = -22.0f)
          horizontalLineTo(x = 4.0f)
          close()
          moveTo(x = 17.0f, y = 22.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -2.1006f)
          curveToRelative(
            dx1 = -0.626f,
            dy1 = -0.127f,
            dx2 = -1.2207f,
            dy2 = -0.374f,
            dx3 = -1.7573f,
            dy3 = -0.7285f,
          )
          lineToRelative(dx = -2.5356f, dy = 2.5361f)
          lineToRelative(dx = -1.4141f, dy = -1.4141f)
          lineToRelative(dx = 2.5366f, dy = -2.5371f)
          curveToRelative(
            dx1 = -0.3555f,
            dy1 = -0.5371f,
            dx2 = -0.6021f,
            dy2 = -1.1318f,
            dx3 = -0.729f,
            dy3 = -1.7559f,
          )
          horizontalLineToRelative(dx = -2.1006f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 2.1001f)
          curveToRelative(
            dx1 = 0.1274f,
            dy1 = -0.626f,
            dx2 = 0.374f,
            dy2 = -1.2207f,
            dx3 = 0.7285f,
            dy3 = -1.7573f,
          )
          lineToRelative(dx = -2.5356f, dy = -2.5356f)
          lineToRelative(dx = 1.4141f, dy = -1.4141f)
          lineToRelative(dx = 2.5366f, dy = 2.5366f)
          curveToRelative(
            dx1 = 0.5376f,
            dy1 = -0.3555f,
            dx2 = 1.1318f,
            dy2 = -0.6021f,
            dx3 = 1.7563f,
            dy3 = -0.729f,
          )
          verticalLineToRelative(dy = -2.1006f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 2.1006f)
          curveToRelative(
            dx1 = 0.626f,
            dy1 = 0.127f,
            dx2 = 1.2207f,
            dy2 = 0.3735f,
            dx3 = 1.7568f,
            dy3 = 0.728f,
          )
          lineToRelative(dx = 2.5361f, dy = -2.5356f)
          lineToRelative(dx = 1.4141f, dy = 1.4141f)
          lineToRelative(dx = -2.5361f, dy = 2.5356f)
          curveToRelative(
            dx1 = 0.3545f,
            dy1 = 0.5366f,
            dx2 = 0.6016f,
            dy2 = 1.1313f,
            dx3 = 0.7285f,
            dy3 = 1.7573f,
          )
          horizontalLineToRelative(dx = 2.1006f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -2.1006f)
          curveToRelative(
            dx1 = -0.127f,
            dy1 = 0.626f,
            dx2 = -0.374f,
            dy2 = 1.2207f,
            dx3 = -0.7285f,
            dy3 = 1.7568f,
          )
          lineToRelative(dx = 2.5361f, dy = 2.5361f)
          lineToRelative(dx = -1.4141f, dy = 1.4141f)
          lineToRelative(dx = -2.5371f, dy = -2.5371f)
          curveToRelative(
            dx1 = -0.5371f,
            dy1 = 0.3555f,
            dx2 = -1.1318f,
            dy2 = 0.6025f,
            dx3 = -1.7559f,
            dy3 = 0.7295f,
          )
          verticalLineToRelative(dy = 2.1006f)
          close()
          moveTo(x = 16.0f, y = 12.0f)
          curveToRelative(
            dx1 = -0.7954f,
            dy1 = 0.0f,
            dx2 = -1.5513f,
            dy2 = 0.3135f,
            dx3 = -2.1279f,
            dy3 = 0.8818f,
          )
          curveToRelative(
            dx1 = -0.5586f,
            dy1 = 0.5669f,
            dx2 = -0.8721f,
            dy2 = 1.3228f,
            dx3 = -0.8721f,
            dy3 = 2.1182f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.7949f,
            dx2 = 0.3135f,
            dy2 = 1.5508f,
            dx3 = 0.8823f,
            dy3 = 2.1279f,
          )
          curveToRelative(
            dx1 = 1.1318f,
            dy1 = 1.1162f,
            dx2 = 3.0908f,
            dy2 = 1.127f,
            dx3 = 4.2456f,
            dy3 = -0.0098f,
          )
          curveToRelative(
            dx1 = 0.5586f,
            dy1 = -0.5674f,
            dx2 = 0.8721f,
            dy2 = -1.3232f,
            dx3 = 0.8721f,
            dy3 = -2.1182f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.793f,
            dx2 = -0.3115f,
            dy2 = -1.5464f,
            dx3 = -0.877f,
            dy3 = -2.1226f,
          )
          curveToRelative(
            dx1 = -0.5771f,
            dy1 = -0.5659f,
            dx2 = -1.3306f,
            dy2 = -0.8774f,
            dx3 = -2.123f,
            dy3 = -0.8774f,
          )
          close()
        }
      }.build()
      .also { _bankVault = it }
  }

@Suppress("ObjectPropertyName")
private var _bankVault: ImageVector? = null
