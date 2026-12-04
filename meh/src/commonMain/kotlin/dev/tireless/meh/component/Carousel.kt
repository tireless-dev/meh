// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.MehTheme
import kotlinx.coroutines.launch

/**
 * Carbon-styled horizontal snap-scrolling carousel built on `HorizontalPager` with configurable
 * peek [contentPadding], [pageSpacing], and synchronized [PageIndicator].
 */
@Composable
fun Carousel(
  itemCount: Int,
  modifier: Modifier = Modifier,
  state: PagerState = rememberPagerState(pageCount = { itemCount }),
  contentPadding: PaddingValues = PaddingValues(end = 32.dp),
  pageSpacing: Dp = 12.dp,
  showIndicator: Boolean = true,
  indicatorStyle: PageIndicatorStyle = PageIndicatorStyle.Bars,
  itemContent: @Composable (index: Int) -> Unit,
) {
  if (itemCount <= 0) return

  val spacing = MehTheme.spacing
  val scope = rememberCoroutineScope()

  Column(
    modifier = modifier.fillMaxWidth(),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(spacing.spacing04),
  ) {
    HorizontalPager(
      state = state,
      contentPadding = contentPadding,
      pageSpacing = pageSpacing,
      modifier = Modifier.fillMaxWidth(),
    ) { page ->
      itemContent(page)
    }

    if (showIndicator && itemCount > 1) {
      PageIndicator(
        pageCount = itemCount,
        currentPage = state.currentPage,
        style = indicatorStyle,
        onPageClick = { targetPage ->
          scope.launch { state.animateScrollToPage(targetPage) }
        },
      )
    }
  }
}
