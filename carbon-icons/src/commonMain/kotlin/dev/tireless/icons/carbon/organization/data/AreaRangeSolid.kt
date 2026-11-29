// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.organization.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AreaRangeSolid: ImageVector
  get() {
    val current = _areaRangeSolid
    if (current != null) return current

    return ImageVector
      .Builder(
        name = "CarbonIcons.AreaRangeSolid",
        defaultWidth = 32.0.dp,
        defaultHeight = 32.0.dp,
        viewportWidth = 32.0f,
        viewportHeight = 32.0f,
      ).apply {
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 2.0f, y = 9.0f)
          horizontalLineTo(x = 30.0f)
          verticalLineTo(y = 11.0f)
          horizontalLineTo(x = 2.0f)
          close()
        }
        path(
          fill = SolidColor(Color(0xFF000000)),
        ) {
          moveTo(x = 2.0f, y = 21.0f)
          horizontalLineTo(x = 30.0f)
          verticalLineTo(y = 23.0f)
          horizontalLineTo(x = 2.0f)
          close()
        }
      }.build()
      .also { _areaRangeSolid = it }
  }

@Suppress("ObjectPropertyName")
private var _areaRangeSolid: ImageVector? = null
