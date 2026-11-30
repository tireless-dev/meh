// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.Colors
import dev.tireless.meh.theme.MehTheme

/**
 * Border token emphasis for [HorizontalDivider] and [VerticalDivider].
 */
enum class DividerEmphasis {
  /** Uses `colors.borderSubtle00` (default on page background). */
  Subtle,

  /** Uses `colors.borderSubtle01` (default inside `$layer-01` surfaces). */
  Layer,

  /** Uses `colors.borderStrong01` for high-contrast section boundaries. */
  Strong,
}

/**
 * Carbon hairline horizontal divider (`1.dp` default thickness).
 */
@Composable
fun HorizontalDivider(
  modifier: Modifier = Modifier,
  thickness: Dp = 1.dp,
  emphasis: DividerEmphasis = DividerEmphasis.Subtle,
  color: Color = Color.Unspecified,
  startIndent: Dp = 0.dp,
  endIndent: Dp = 0.dp,
) {
  val resolvedColor = if (color.isSpecified) color else resolveDividerColor(emphasis, MehTheme.colors)
  Box(
    modifier = modifier
      .fillMaxWidth()
      .padding(start = startIndent, end = endIndent)
      .height(thickness)
      .background(resolvedColor),
  )
}

/**
 * Carbon hairline vertical divider (`1.dp` default thickness).
 */
@Composable
fun VerticalDivider(
  modifier: Modifier = Modifier,
  thickness: Dp = 1.dp,
  emphasis: DividerEmphasis = DividerEmphasis.Subtle,
  color: Color = Color.Unspecified,
  topIndent: Dp = 0.dp,
  bottomIndent: Dp = 0.dp,
) {
  val resolvedColor = if (color.isSpecified) color else resolveDividerColor(emphasis, MehTheme.colors)
  Box(
    modifier = modifier
      .fillMaxHeight()
      .padding(top = topIndent, bottom = bottomIndent)
      .width(thickness)
      .background(resolvedColor),
  )
}

private fun resolveDividerColor(
  emphasis: DividerEmphasis,
  colors: Colors,
): Color = when (emphasis) {
  DividerEmphasis.Subtle -> colors.borderSubtle00
  DividerEmphasis.Layer -> colors.borderSubtle01
  DividerEmphasis.Strong -> colors.borderStrong01
}
