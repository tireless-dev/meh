// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.person.user

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val PartyPopper: ImageVector
  get() {
    val current = _partyPopper
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.PartyPopper",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 5.0f, y = 28.0f)
          curveToRelative(
            dx1 = -0.2607f,
            dy1 = 0.0f,
            dx2 = -0.5161f,
            dy2 = -0.1016f,
            dx3 = -0.707f,
            dy3 = -0.293f,
          )
          curveToRelative(
            dx1 = -0.2749f,
            dy1 = -0.2744f,
            dx2 = -0.3657f,
            dy2 = -0.6836f,
            dx3 = -0.2329f,
            dy3 = -1.0488f,
          )
          lineTo(x = 12.0601f, y = 4.6582f)
          curveToRelative(
            dx1 = 0.1172f,
            dy1 = -0.3213f,
            dx2 = 0.3896f,
            dy2 = -0.5605f,
            dx3 = 0.7231f,
            dy3 = -0.6343f,
          )
          curveToRelative(
            dx1 = 0.3335f,
            dy1 = -0.0757f,
            dx2 = 0.6821f,
            dy2 = 0.0269f,
            dx3 = 0.9238f,
            dy3 = 0.269f,
          )
          lineToRelative(dx = 14.0f, dy = 14.0f)
          curveToRelative(
            dx1 = 0.2422f,
            dy1 = 0.2412f,
            dx2 = 0.3428f,
            dy2 = 0.5898f,
            dx3 = 0.2695f,
            dy3 = 0.9238f,
          )
          curveToRelative(
            dx1 = -0.0742f,
            dy1 = 0.333f,
            dx2 = -0.3135f,
            dy2 = 0.6064f,
            dx3 = -0.6348f,
            dy3 = 0.7227f,
          )
          lineTo(x = 5.3418f, y = 27.9395f)
          curveToRelative(
            dx1 = -0.1113f,
            dy1 = 0.041f,
            dx2 = -0.2271f,
            dy2 = 0.0605f,
            dx3 = -0.3418f,
            dy3 = 0.0605f,
          )
          close()
          moveTo(x = 9.1367f, y = 18.5508f)
          lineToRelative(dx = -2.4648f, dy = 6.7773f)
          lineToRelative(dx = 6.7773f, dy = -2.4648f)
          lineToRelative(dx = -4.3125f, dy = -4.3125f)
          close()
          moveTo(x = 9.8906f, y = 16.4766f)
          lineToRelative(dx = 5.6328f, dy = 5.6328f)
          lineToRelative(dx = 3.793f, dy = -1.3789f)
          lineToRelative(dx = -8.0464f, dy = -8.0464f)
          lineToRelative(dx = -1.3794f, dy = 3.7925f)
          close()
          moveTo(x = 12.0239f, y = 10.6099f)
          lineToRelative(dx = 9.3657f, dy = 9.3657f)
          lineToRelative(dx = 3.793f, dy = -1.3789f)
          lineTo(x = 13.4033f, y = 6.8174f)
          lineToRelative(dx = -1.3794f, dy = 3.7925f)
          close()
          moveTo(x = 30.0f, y = 13.0f)
          horizontalLineToRelative(dx = -4.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = 4.0f)
          verticalLineToRelative(dy = 2.0f)
          close()
          moveTo(x = 25.0127f, y = 8.4019f)
          lineToRelative(dx = -1.4141f, dy = -1.4141f)
          lineToRelative(dx = 3.3926f, dy = -3.3931f)
          lineToRelative(dx = 1.4141f, dy = 1.4141f)
          lineToRelative(dx = -3.3926f, dy = 3.3931f)
          close()
          moveTo(x = 21.0f, y = 6.0f)
          horizontalLineToRelative(dx = -2.0f)
          verticalLineTo(y = 2.0f)
          horizontalLineToRelative(dx = 2.0f)
          verticalLineToRelative(dy = 4.0f)
          close()
        }
      }.build()
      .also { _partyPopper = it }
  }

@Suppress("ObjectPropertyName")
private var _partyPopper: ImageVector? = null
