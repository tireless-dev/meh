// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.actions.operations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val GitRepo: ImageVector
  get() {
    val current = _gitRepo
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.GitRepo",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 27.0f, y = 2.0f)
          horizontalLineTo(x = 8.0f)
          curveToRelative(
            dx1 = -2.21f,
            dy1 = 0.0f,
            dx2 = -4.0f,
            dy2 = 1.79f,
            dx3 = -4.0f,
            dy3 = 4.0f,
          )
          verticalLineToRelative(dy = 17.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = 2.21f,
            dx2 = 1.79f,
            dy2 = 4.0f,
            dx3 = 4.0f,
            dy3 = 4.0f,
          )
          horizontalLineToRelative(dx = 1.0f)
          verticalLineToRelative(dy = -2.0f)
          horizontalLineToRelative(dx = -1.0f)
          curveToRelative(
            dx1 = -1.1f,
            dy1 = 0.0f,
            dx2 = -2.0f,
            dy2 = -0.9f,
            dx3 = -2.0f,
            dy3 = -2.0f,
          )
          reflectiveCurveToRelative(
            dx1 = 0.9f,
            dy1 = -2.0f,
            dx2 = 2.0f,
            dy2 = -2.0f,
          )
          horizontalLineToRelative(dx = 18.0f)
          verticalLineToRelative(dy = 4.0f)
          horizontalLineToRelative(dx = -8.0f)
          verticalLineToRelative(dy = 2.0f)
          horizontalLineToRelative(dx = 9.0f)
          curveToRelative(
            dx1 = 0.55f,
            dy1 = 0.0f,
            dx2 = 1.0f,
            dy2 = -0.45f,
            dx3 = 1.0f,
            dy3 = -1.0f,
          )
          verticalLineTo(y = 3.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -0.55f,
            dx2 = -0.45f,
            dy2 = -1.0f,
            dx3 = -1.0f,
            dy3 = -1.0f,
          )
          close()
          moveTo(x = 26.0f, y = 19.0f)
          horizontalLineTo(x = 8.0f)
          curveToRelative(
            dx1 = -0.73f,
            dy1 = 0.0f,
            dx2 = -1.41f,
            dy2 = 0.2f,
            dx3 = -2.0f,
            dy3 = 0.54f,
          )
          verticalLineTo(y = 6.0f)
          curveToRelative(
            dx1 = 0.0f,
            dy1 = -1.1f,
            dx2 = 0.9f,
            dy2 = -2.0f,
            dx3 = 2.0f,
            dy3 = -2.0f,
          )
          horizontalLineToRelative(dx = 18.0f)
          verticalLineToRelative(dy = 15.0f)
          close()
          moveTo(x = 11.0f, y = 23.0f)
          horizontalLineToRelative(dx = 5.0f)
          verticalLineToRelative(dy = 7.0f)
          lineToRelative(dx = -2.5f, dy = -2.0f)
          lineToRelative(dx = -2.5f, dy = 2.0f)
          verticalLineToRelative(dy = -7.0f)
          close()
        }
      }.build()
      .also { _gitRepo = it }
  }

@Suppress("ObjectPropertyName")
private var _gitRepo: ImageVector? = null
