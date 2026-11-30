// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.MehTheme

private const val SKELETON_PULSE_DURATION_MS = 1_200

/**
 * Carbon skeleton loading block backed by `colors.skeletonBackground` and `colors.skeletonElement`,
 * using sharp `0.dp` geometry by default.
 */
@Composable
fun SkeletonPlaceholder(
  modifier: Modifier = Modifier,
  animated: Boolean = true,
  shape: Shape = RectangleShape,
) {
  val colors = MehTheme.colors
  val fillColor = if (animated) {
    val transition = rememberInfiniteTransition(label = "skeletonPulse")
    val animatedColor by transition.animateColor(
      initialValue = colors.skeletonBackground,
      targetValue = colors.skeletonElement,
      animationSpec = infiniteRepeatable(
        animation = tween(durationMillis = SKELETON_PULSE_DURATION_MS),
        repeatMode = RepeatMode.Reverse,
      ),
      label = "skeletonColor",
    )
    animatedColor
  } else {
    colors.skeletonElement
  }

  Box(
    modifier = modifier
      .clip(shape)
      .background(fillColor),
  )
}

/**
 * Multi-line Carbon text skeleton placeholder.
 */
@Composable
fun SkeletonText(
  modifier: Modifier = Modifier,
  lines: Int = 3,
  lineHeight: Dp = 14.dp,
  lineSpacing: Dp = MehTheme.spacing.spacing03,
  lastLineWidthFraction: Float = 0.65f,
  heading: Boolean = false,
  animated: Boolean = true,
) {
  val effectiveHeight = if (heading) 24.dp else lineHeight
  val count = lines.coerceAtLeast(1)

  Column(
    modifier = modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(lineSpacing),
  ) {
    repeat(count) { index ->
      val widthFraction = if (count > 1 && index == count - 1) {
        lastLineWidthFraction.coerceIn(0.1f, 1f)
      } else {
        1f
      }
      SkeletonPlaceholder(
        animated = animated,
        modifier = Modifier
          .fillMaxWidth(widthFraction)
          .height(effectiveHeight),
      )
    }
  }
}

/**
 * Circular Carbon avatar skeleton placeholder matching [AvatarSize].
 */
@Composable
fun SkeletonAvatar(
  modifier: Modifier = Modifier,
  size: AvatarSize = AvatarSize.Medium,
  animated: Boolean = true,
) {
  SkeletonPlaceholder(
    animated = animated,
    shape = CircleShape,
    modifier = modifier.size(size.dimension),
  )
}
