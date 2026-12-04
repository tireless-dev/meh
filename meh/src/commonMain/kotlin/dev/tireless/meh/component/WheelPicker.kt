// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.MehTheme
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.launch
import kotlin.math.abs

private val DefaultWheelItemHeight = 40.dp

/**
 * Carbon-styled mobile vertical snap-to-item wheel picker backed by [LazyColumn] and
 * [rememberSnapFlingBehavior].
 *
 * Displays [visibleItemCount] rows (coerced to an odd number >= 3) with a sharp Carbon center
 * selection band and `$border-interactive` highlight hairlines.
 */
@Composable
fun WheelPicker(
  items: List<String>,
  selectedIndex: Int,
  onSelectedIndexChange: (Int) -> Unit,
  modifier: Modifier = Modifier,
  visibleItemCount: Int = 5,
  itemHeight: Dp = DefaultWheelItemHeight,
  enabled: Boolean = true,
) {
  if (items.isEmpty()) return

  val colors = MehTheme.colors
  val typography = MehTheme.typography
  val safeVisibleCount = visibleItemCount.coerceAtLeast(3).let { if (it % 2 == 0) it + 1 else it }
  val halfVisible = safeVisibleCount / 2
  val safeSelected = selectedIndex.coerceIn(0, items.lastIndex)

  val listState = rememberLazyListState(initialFirstVisibleItemIndex = safeSelected)
  val flingBehavior = rememberSnapFlingBehavior(lazyListState = listState)
  val scope = rememberCoroutineScope()
  val currentSelected by rememberUpdatedState(safeSelected)
  val currentCallback by rememberUpdatedState(onSelectedIndexChange)

  LaunchedEffect(safeSelected) {
    if (listState.firstVisibleItemIndex != safeSelected && !listState.isScrollInProgress) {
      listState.scrollToItem(safeSelected)
    }
  }

  LaunchedEffect(listState, items.size) {
    snapshotFlow { listState.isScrollInProgress }
      .drop(1)
      .filter { !it }
      .distinctUntilChanged()
      .collect {
        val index = listState.firstVisibleItemIndex.coerceIn(0, items.lastIndex)
        if (index != currentSelected) {
          currentCallback(index)
        }
      }
  }

  val totalHeight = itemHeight * safeVisibleCount

  Box(
    modifier = modifier
      .fillMaxWidth()
      .height(totalHeight)
      .background(colors.layer01),
    contentAlignment = Alignment.Center,
  ) {
    // Center Carbon selection band
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(itemHeight)
        .background(colors.layerSelected01)
        .drawBehind {
          val stroke = 1.dp.toPx()
          val lineColor = if (enabled) colors.borderInteractive else colors.borderDisabled
          drawLine(
            color = lineColor,
            start = Offset(0f, stroke / 2f),
            end = Offset(size.width, stroke / 2f),
            strokeWidth = stroke,
          )
          drawLine(
            color = lineColor,
            start = Offset(0f, size.height - stroke / 2f),
            end = Offset(size.width, size.height - stroke / 2f),
            strokeWidth = stroke,
          )
        },
    )

    LazyColumn(
      state = listState,
      flingBehavior = flingBehavior,
      userScrollEnabled = enabled,
      contentPadding = PaddingValues(vertical = itemHeight * halfVisible),
      modifier = Modifier.fillMaxWidth(),
    ) {
      itemsIndexed(items) { index, label ->
        val distance = abs(index - safeSelected)
        val isSelected = index == safeSelected
        val textColor = when {
          !enabled -> colors.textDisabled
          isSelected -> colors.textPrimary
          distance == 1 -> colors.textSecondary
          else -> colors.textHelper
        }

        Box(
          modifier = Modifier
            .fillMaxWidth()
            .height(itemHeight)
            .semantics { selected = isSelected }
            .clickable(
              enabled = enabled,
              interactionSource = remember { MutableInteractionSource() },
              indication = null,
              role = Role.Tab,
              onClick = {
                onSelectedIndexChange(index)
                scope.launch {
                  listState.animateScrollToItem(index)
                }
              },
            )
            .padding(horizontal = MehTheme.spacing.spacing05),
          contentAlignment = Alignment.Center,
        ) {
          BasicText(
            text = label,
            style = typography.bodyCompact01.copy(
              color = textColor,
              fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
              textAlign = TextAlign.Center,
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }
    }
  }
}
