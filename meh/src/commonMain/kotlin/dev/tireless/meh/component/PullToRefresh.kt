// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Velocity
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.LoadingSize
import dev.tireless.meh.theme.MehTheme

private val RefreshIndicatorHeight = 48.dp
private val RefreshTriggerThreshold = 64.dp
private val MaxPullDistance = 96.dp
private const val PULL_DRAG_RESISTANCE = 0.5f

/**
 * Carbon-styled mobile pull-to-refresh container using [nestedScroll] to intercept downward
 * overscroll gestures on scrollable children (`LazyColumn`, `verticalScroll`, etc.).
 */
@Composable
fun PullToRefreshBox(
  isRefreshing: Boolean,
  onRefresh: () -> Unit,
  modifier: Modifier = Modifier,
  enabled: Boolean = true,
  pullLabel: String = "Pull to refresh",
  releaseLabel: String = "Release to refresh",
  refreshingLabel: String = "Refreshing...",
  content: @Composable BoxScope.() -> Unit,
) {
  val density = LocalDensity.current
  val indicatorHeightPx = with(density) { RefreshIndicatorHeight.toPx() }
  val thresholdPx = with(density) { RefreshTriggerThreshold.toPx() }
  val maxPullPx = with(density) { MaxPullDistance.toPx() }

  var pullOffsetPx by remember { mutableFloatStateOf(0f) }

  val nestedScrollConnection = remember(enabled, isRefreshing, onRefresh, thresholdPx, maxPullPx) {
    object : NestedScrollConnection {
      override fun onPreScroll(
        available: Offset,
        source: NestedScrollSource,
      ): Offset {
        if (!enabled || isRefreshing || source != NestedScrollSource.UserInput) {
          return Offset.Zero
        }
        if (available.y < 0f && pullOffsetPx > 0f) {
          val newOffset = (pullOffsetPx + available.y * PULL_DRAG_RESISTANCE).coerceAtLeast(0f)
          val consumedY = (newOffset - pullOffsetPx) / PULL_DRAG_RESISTANCE
          pullOffsetPx = newOffset
          return Offset(0f, consumedY)
        }
        return Offset.Zero
      }

      override fun onPostScroll(
        consumed: Offset,
        available: Offset,
        source: NestedScrollSource,
      ): Offset {
        if (!enabled || isRefreshing || source != NestedScrollSource.UserInput) {
          return Offset.Zero
        }
        if (available.y > 0f) {
          val newOffset = (pullOffsetPx + available.y * PULL_DRAG_RESISTANCE).coerceAtMost(maxPullPx)
          val consumedY = (newOffset - pullOffsetPx) / PULL_DRAG_RESISTANCE
          pullOffsetPx = newOffset
          return Offset(0f, consumedY)
        }
        return Offset.Zero
      }

      override suspend fun onPreFling(available: Velocity): Velocity {
        if (enabled && !isRefreshing && pullOffsetPx > 0f) {
          if (pullOffsetPx >= thresholdPx) {
            onRefresh()
          }
          pullOffsetPx = 0f
        }
        return Velocity.Zero
      }
    }
  }

  val activeOffsetPx = if (isRefreshing) indicatorHeightPx else pullOffsetPx
  val activeOffsetDp = with(density) { activeOffsetPx.toDp() }
  val progress = (pullOffsetPx / thresholdPx).coerceIn(0f, 1f)

  Box(
    modifier = modifier
      .clipToBounds()
      .nestedScroll(nestedScrollConnection),
  ) {
    if (isRefreshing || pullOffsetPx > 0f) {
      PullToRefreshIndicator(
        isRefreshing = isRefreshing,
        progress = progress,
        pullLabel = pullLabel,
        releaseLabel = releaseLabel,
        refreshingLabel = refreshingLabel,
        modifier = Modifier.align(Alignment.TopCenter),
      )
    }

    Box(
      modifier = Modifier
        .fillMaxWidth()
        .padding(top = activeOffsetDp),
      content = content,
    )
  }
}

/**
 * Carbon-styled top refresh bar showing pull progress or active [Loading] state.
 */
@Composable
fun PullToRefreshIndicator(
  isRefreshing: Boolean,
  progress: Float,
  modifier: Modifier = Modifier,
  pullLabel: String = "Pull to refresh",
  releaseLabel: String = "Release to refresh",
  refreshingLabel: String = "Refreshing...",
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val clampedProgress = progress.coerceIn(0f, 1f)
  val statusText = when {
    isRefreshing -> refreshingLabel
    clampedProgress >= 1f -> releaseLabel
    else -> pullLabel
  }

  Row(
    modifier = modifier
      .fillMaxWidth()
      .height(RefreshIndicatorHeight)
      .background(colors.layer01)
      .drawBehind {
        val borderStroke = 1.dp.toPx()
        drawLine(
          color = colors.borderSubtle01,
          start = Offset(0f, size.height - borderStroke / 2f),
          end = Offset(size.width, size.height - borderStroke / 2f),
          strokeWidth = borderStroke,
        )
        val barFraction = if (isRefreshing) 1f else clampedProgress
        if (barFraction > 0f) {
          val barHeight = 2.dp.toPx()
          drawRect(
            color = colors.borderInteractive,
            topLeft = Offset(0f, size.height - barHeight),
            size = Size(size.width * barFraction, barHeight),
          )
        }
      }
      .semantics { liveRegion = LiveRegionMode.Polite }
      .padding(horizontal = spacing.spacing05),
    horizontalArrangement = Arrangement.spacedBy(spacing.spacing03, Alignment.CenterHorizontally),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    if (isRefreshing) {
      Loading(
        size = LoadingSize.Small,
        description = refreshingLabel,
      )
    } else {
      Icon(
        image = if (clampedProgress >= 1f) MehTheme.icons.ArrowUp else MehTheme.icons.ArrowDown,
        size = IconSize.Small,
        tint = colors.iconSecondary,
      )
    }

    BasicText(
      text = statusText,
      style = MehTheme.typography.label01.copy(color = colors.textSecondary),
      maxLines = 1,
    )
  }
}
