// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.enterprise.appcatalogue

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val UseCaseInclude: ImageVector
  get() {
    val current = _useCaseInclude
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.UseCaseInclude",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 22.0f, y = 30.0f)
          horizontalLineToRelative(dx = -12.0f)
          curveToRelative(
            dx1 = -4.4111f,
            dy1 = 0.0f,
            dx2 = -8.0f,
            dy2 = -3.5889f,
            dx3 = -8.0f,
            dy3 = -8.0f,
          )
          verticalLineToRelative(dy = -12.0f)
          curveTo(
            x1 = 2.0f,
            y1 = 5.5889f,
            x2 = 5.5889f,
            y2 = 2.0f,
            x3 = 10.0f,
            y3 = 2.0f,
          )
          horizontalLineToRelative(dx = 12.0f)
          curveToRelative(
            dx1 = 4.4111f,
            dy1 = 0.0f,
            dx2 = 8.0f,
            dy2 = 3.5889f,
            dx3 = 8.0f,
            dy3 = 8.0f,
          )
          verticalLineToRelative(dy = 12.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 4.4111f,
            dx2 = -3.5889f,
            dy2 = 8.0f,
            dx3 = -8.0f,
            dy3 = 8.0f,
          )
          close()
          moveTo(x = 10.0f, y = 4.0f)
          curveToRelative(
            dx1 = -3.3086f,
            dy1 = 0.0f,
            dx2 = -6.0f,
            dy2 = 2.6914f,
            dx3 = -6.0f,
            dy3 = 6.0f,
          )
          verticalLineToRelative(dy = 12.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 3.3086f,
            dx2 = 2.6914f,
            dy2 = 6.0f,
            dx3 = 6.0f,
            dy3 = 6.0f,
          )
          horizontalLineToRelative(dx = 12.0f)
          curveToRelative(
            dx1 = 3.3086f,
            dy1 = 0.0f,
            dx2 = 6.0f,
            dy2 = -2.6914f,
            dx3 = 6.0f,
            dy3 = -6.0f,
          )
          verticalLineToRelative(dy = -12.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -3.3086f,
            dx2 = -2.6914f,
            dy2 = -6.0f,
            dx3 = -6.0f,
            dy3 = -6.0f,
          )
          horizontalLineToRelative(dx = -12.0f)
          close()
          moveTo(x = 21.0f, y = 21.0f)
          curveToRelative(
            dx1 = -2.7529f,
            dy1 = 0.0f,
            dx2 = -4.9932f,
            dy2 = -2.2363f,
            dx3 = -5.0f,
            dy3 = -4.9873f,
          )
          lineToRelative(dx = -3.9805f, dy = 3.9902f)
          lineToRelative(dx = -1.416f, dy = -1.4121f)
          lineToRelative(dx = 1.5864f, dy = -1.5908f)
          horizontalLineToRelative(dx = -6.1719f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 6.1719f)
          lineToRelative(dx = -1.5913f, dy = -1.5957f)
          lineToRelative(dx = 1.416f, dy = -1.4121f)
          lineToRelative(dx = 3.9854f, dy = 3.9951f)
          curveToRelative(
            dx1 = 0.0068f,
            dy1 = -2.751f,
            dx2 = 2.2471f,
            dy2 = -4.9873f,
            dx3 = 5.0f,
            dy3 = -4.9873f,
          )
          curveToRelative(
            dx1 = 2.7568f,
            dy1 = 0.0f,
            dx2 = 5.0f,
            dy2 = 2.2432f,
            dx3 = 5.0f,
            dy3 = 5.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -2.2432f,
            dy1 = 5.0f,
            dx2 = -5.0f,
            dy2 = 5.0f,
          )
          close()
          moveTo(x = 21.0f, y = 13.0f)
          curveToRelative(
            dx1 = -1.6543f,
            dy1 = 0.0f,
            dx2 = -3.0f,
            dy2 = 1.3457f,
            dx3 = -3.0f,
            dy3 = 3.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 1.3457f,
            dy1 = 3.0f,
            dx2 = 3.0f,
            dy2 = 3.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 3.0f,
            dy1 = -1.3457f,
            dx2 = 3.0f,
            dy2 = -3.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -1.3457f,
            dy1 = -3.0f,
            dx2 = -3.0f,
            dy2 = -3.0f,
          )
          close()
        }
      }.build()
      .also { _useCaseInclude = it }
  }

@Suppress("ObjectPropertyName")
private var _useCaseInclude: ImageVector? = null
