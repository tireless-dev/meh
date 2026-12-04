// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.person.user

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val UserMinus: ImageVector
  get() {
    val current = _userMinus
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.UserMinus",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 22.0f, y = 30.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -5.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -2.7568f,
            dx2 = -2.2432f,
            dy2 = -5.0f,
            dx3 = -5.0f,
            dy3 = -5.0f,
          )
          horizontalLineToRelative(dx = -6.0f)
          curveToRelative(
            dx1 = -2.7568f,
            dy1 = 0.0f,
            dx2 = -5.0f,
            dy2 = 2.2432f,
            dx3 = -5.0f,
            dy3 = 5.0f,
          )
          verticalLineToRelative(dy = 5.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineToRelative(dy = -5.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -3.8594f,
            dx2 = 3.1401f,
            dy2 = -7.0f,
            dx3 = 7.0f,
            dy3 = -7.0f,
          )
          horizontalLineToRelative(dx = 6.0f)
          curveToRelative(
            dx1 = 3.8594f,
            dy1 = 0.0f,
            dx2 = 7.0f,
            dy2 = 3.1406f,
            dx3 = 7.0f,
            dy3 = 7.0f,
          )
          verticalLineToRelative(dy = 5.0f)
          close()
          moveTo(x = 32.0f, y = 16.0f)
          horizontalLineToRelative(dx = -10.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 10.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 12.0f, y = 16.0f)
          curveToRelative(
            dx1 = -3.8599f,
            dy1 = 0.0f,
            dx2 = -7.0f,
            dy2 = -3.1401f,
            dx3 = -7.0f,
            dy3 = -7.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 3.1401f,
            dy1 = -7.0f,
            dx2 = 7.0f,
            dy2 = -7.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 7.0f,
            dy1 = 3.1401f,
            dx2 = 7.0f,
            dy2 = 7.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -3.1401f,
            dy1 = 7.0f,
            dx2 = -7.0f,
            dy2 = 7.0f,
          )
          close()
          moveTo(x = 12.0f, y = 4.0f)
          curveToRelative(
            dx1 = -2.7568f,
            dy1 = 0.0f,
            dx2 = -5.0f,
            dy2 = 2.2432f,
            dx3 = -5.0f,
            dy3 = 5.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 2.2432f,
            dy1 = 5.0f,
            dx2 = 5.0f,
            dy2 = 5.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 5.0f,
            dy1 = -2.2432f,
            dx2 = 5.0f,
            dy2 = -5.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -2.2432f,
            dy1 = -5.0f,
            dx2 = -5.0f,
            dy2 = -5.0f,
          )
          close()
        }
      }.build()
      .also { _userMinus = it }
  }

@Suppress("ObjectPropertyName")
private var _userMinus: ImageVector? = null
