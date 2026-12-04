// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.planning.time

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val History: ImageVector
  get() {
    val current = _history
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.History",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 18.3115f, y = 29.8096f)
          lineToRelative(dx = -0.3281f, dy = -1.9727f)
          curveToRelative(
            dx1 = 5.8037f,
            dy1 = -0.9648f,
            dx2 = 10.0166f,
            dy2 = -5.9434f,
            dx3 = 10.0166f,
            dy3 = -11.8369f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -6.6167f,
            dx2 = -5.3828f,
            dy2 = -12.0f,
            dx3 = -12.0f,
            dy3 = -12.0f,
          )
          reflectiveCurveToRelative(
            dx1 = -12.0f,
            dy1 = 5.3833f,
            dx2 = -12.0f,
            dy2 = 12.0f,
          )
          horizontalLineToRelative(dx = -2.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -7.7197f,
            dx2 = 6.2803f,
            dy2 = -14.0f,
            dx3 = 14.0f,
            dy3 = -14.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 14.0f,
            dy1 = 6.2803f,
            dx2 = 14.0f,
            dy2 = 14.0f,
          )
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 6.876f,
            dx2 = -4.916f,
            dy2 = 12.6836f,
            dx3 = -11.6885f,
            dy3 = 13.8096f,
          )
          close()
          moveTo(x = 13.5537f, y = 29.7861f)
          curveToRelative(
            dx1 = -1.6157f,
            dy1 = -0.2842f,
            dx2 = -3.1558f,
            dy2 = -0.8467f,
            dx3 = -4.5767f,
            dy3 = -1.6719f,
          )
          lineToRelative(dx = 1.0039f, dy = -1.7305f)
          curveToRelative(
            dx1 = 1.2178f,
            dy1 = 0.707f,
            dx2 = 2.5361f,
            dy2 = 1.1895f,
            dx3 = 3.9194f,
            dy3 = 1.4336f,
          )
          lineToRelative(dx = -0.3467f, dy = 1.9688f)
          close()
          moveTo(x = 5.293f, y = 25.0205f)
          curveToRelative(
            dx1 = -1.0537f,
            dy1 = -1.25f,
            dx2 = -1.873f,
            dy2 = -2.6582f,
            dx3 = -2.4351f,
            dy3 = -4.1846f,
          )
          lineToRelative(dx = 1.877f, dy = -0.6914f)
          curveToRelative(
            dx1 = 0.4814f,
            dy1 = 1.3086f,
            dx2 = 1.1836f,
            dy2 = 2.5156f,
            dx3 = 2.0874f,
            dy3 = 3.5869f,
          )
          lineToRelative(dx = -1.5293f, dy = 1.2891f)
          close()
          moveTo(x = 20.5586f, y = 21.9727f)
          lineToRelative(dx = -5.5586f, dy = -5.5586f)
          verticalLineTo(y = 7.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 8.5859f)
          lineToRelative(dx = 4.9727f, dy = 4.9727f)
          lineToRelative(dx = -1.4141f, dy = 1.4141f)
          close()
        }
      }.build()
      .also { _history = it }
  }

@Suppress("ObjectPropertyName")
private var _history: ImageVector? = null
