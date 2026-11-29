// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.file

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Cbl: ImageVector
  get() {
    val current = _cbl
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.Cbl",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 30.0f, y = 21.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = -8.0f)
          verticalLineToRelative(dy = -14.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 12.0f)
          horizontalLineToRelative(dx = 6.0f)
          close()
          moveTo(x = 10.0f, y = 21.0f)
          horizontalLineToRelative(dx = -6.0f)
          verticalLineToRelative(dy = -10.0f)
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -6.0f)
          curveToRelative(
            dx1 = -1.103f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = 0.897f,
            dx3 = -2.0f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 10.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.1025f,
            dx2 = 0.897f,
            dy2 = 2.0f,
            dx3 = 2.0f,
            dy3 = 2.0f,
          )
          horizontalLineToRelative(dx = 6.0f)
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 20.0f, y = 14.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 0.7712f,
            dx2 = -0.3006f,
            dy2 = 1.468f,
            dx3 = -0.7804f,
            dy3 = 2.0f,
          )
          curveToRelative(
            dx1 = 0.4798f,
            dy1 = 0.5321f,
            dx2 = 0.7804f,
            dy2 = 1.2288f,
            dx3 = 0.7804f,
            dy3 = 2.0f,
          )
          verticalLineToRelative(dy = 2.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 1.6543f,
            dx2 = -1.3457f,
            dy2 = 3.0f,
            dx3 = -3.0f,
            dy3 = 3.0f,
          )
          horizontalLineToRelative(dx = -5.0f)
          verticalLineToRelative(dy = -14.0f)
          horizontalLineToRelative(dx = 5.0f)
          curveToRelative(
            dx1 = 1.6543f,
            dy1 = 0.0f,
            dx2 = 3.0f,
            dy2 = 1.3457f,
            dx3 = 3.0f,
            dy3 = 3.0f,
          )
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 18.0f, y = 18.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.5518f,
            dx2 = -0.4487f,
            dy2 = -1.0f,
            dx3 = -1.0f,
            dy3 = -1.0f,
          )
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = 3.0f)
          curveToRelative(
            dx1 = 0.5513f,
            dy1 = 0.0f,
            dx2 = 1.0f,
            dy2 = -0.4482f,
            dx3 = 1.0f,
            dy3 = -1.0f,
          )
          verticalLineToRelative(dy = -2.0f)
          close()
          moveTo(x = 18.0f, y = 12.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.5513f,
            dx2 = -0.4487f,
            dy2 = -1.0f,
            dx3 = -1.0f,
            dy3 = -1.0f,
          )
          horizontalLineToRelative(dx = -3.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = 3.0f)
          curveToRelative(
            dx1 = 0.5513f,
            dy1 = 0.0f,
            dx2 = 1.0f,
            dy2 = -0.4487f,
            dx3 = 1.0f,
            dy3 = -1.0f,
          )
          verticalLineToRelative(dy = -2.0f)
          close()
        }
      }.build()
      .also { _cbl = it }
  }

@Suppress("ObjectPropertyName")
private var _cbl: ImageVector? = null
