// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.SubcomposeLayout
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.MehTheme

/**
 * Horizontal placement for the [Scaffold] floating action button.
 */
enum class FabPosition {
  End,
  Center,
}

private enum class ScaffoldSlot {
  TopBar,
  BottomBar,
  Snackbar,
  Fab,
  Body,
}

private val FabMargin = 16.dp
private val SnackbarMargin = 16.dp

/**
 * Carbon-styled mobile screen layout shell that coordinates a [topBar], [bottomBar],
 * [floatingActionButton], [snackbarHost], and main scrollable [content] with accurate
 * [PaddingValues] inset accounting.
 */
@Composable
fun Scaffold(
  modifier: Modifier = Modifier,
  topBar: @Composable () -> Unit = {},
  bottomBar: @Composable () -> Unit = {},
  snackbarHost: @Composable () -> Unit = {},
  floatingActionButton: @Composable () -> Unit = {},
  floatingActionButtonPosition: FabPosition = FabPosition.End,
  containerColor: Color = MehTheme.colors.background,
  content: @Composable (PaddingValues) -> Unit,
) {
  Box(
    modifier = modifier
      .fillMaxSize()
      .background(containerColor),
  ) {
    SubcomposeLayout(modifier = Modifier.fillMaxSize()) { constraints ->
      val layoutWidth = constraints.maxWidth
      val layoutHeight = constraints.maxHeight
      val looseConstraints = constraints.copy(minWidth = 0, minHeight = 0)

      val topBarPlaceables = subcompose(ScaffoldSlot.TopBar, topBar).map {
        it.measure(looseConstraints)
      }
      val topBarHeight = topBarPlaceables.maxOfOrNull { it.height } ?: 0

      val bottomBarPlaceables = subcompose(ScaffoldSlot.BottomBar, bottomBar).map {
        it.measure(looseConstraints)
      }
      val bottomBarHeight = bottomBarPlaceables.maxOfOrNull { it.height } ?: 0

      val fabPlaceables = subcompose(ScaffoldSlot.Fab, floatingActionButton).map {
        it.measure(looseConstraints)
      }
      val fabWidth = fabPlaceables.maxOfOrNull { it.width } ?: 0
      val fabHeight = fabPlaceables.maxOfOrNull { it.height } ?: 0

      val fabMarginPx = FabMargin.roundToPx()
      val snackbarMarginPx = SnackbarMargin.roundToPx()

      val snackbarMaxWidth = (layoutWidth - snackbarMarginPx * 2).coerceAtLeast(0)
      val snackbarPlaceables = subcompose(ScaffoldSlot.Snackbar, snackbarHost).map {
        it.measure(looseConstraints.copy(maxWidth = snackbarMaxWidth))
      }
      val snackbarHeight = snackbarPlaceables.maxOfOrNull { it.height } ?: 0
      val snackbarWidth = snackbarPlaceables.maxOfOrNull { it.width } ?: 0

      val contentPadding = PaddingValues(
        top = topBarHeight.toDp(),
        bottom = bottomBarHeight.toDp(),
      )
      val bodyPlaceables = subcompose(ScaffoldSlot.Body) {
        content(contentPadding)
      }.map { it.measure(looseConstraints) }

      layout(layoutWidth, layoutHeight) {
        bodyPlaceables.forEach { it.place(0, 0) }

        topBarPlaceables.forEach { it.place(0, 0) }

        bottomBarPlaceables.forEach { it.place(0, layoutHeight - bottomBarHeight) }

        val fabBottomOffset = bottomBarHeight + fabMarginPx
        if (fabHeight > 0 && fabWidth > 0) {
          val fabX = when (floatingActionButtonPosition) {
            FabPosition.End -> (layoutWidth - fabWidth - fabMarginPx).coerceAtLeast(0)
            FabPosition.Center -> ((layoutWidth - fabWidth) / 2).coerceAtLeast(0)
          }
          val fabY = (layoutHeight - fabBottomOffset - fabHeight).coerceAtLeast(0)
          fabPlaceables.forEach { it.place(fabX, fabY) }
        }

        if (snackbarHeight > 0 && snackbarWidth > 0) {
          val snackbarBottomOffset = if (fabHeight > 0) {
            fabBottomOffset + fabHeight + snackbarMarginPx
          } else {
            bottomBarHeight + snackbarMarginPx
          }
          val snackbarX = ((layoutWidth - snackbarWidth) / 2).coerceAtLeast(0)
          val snackbarY = (layoutHeight - snackbarBottomOffset - snackbarHeight).coerceAtLeast(0)
          snackbarPlaceables.forEach { it.place(snackbarX, snackbarY) }
        }
      }
    }
  }
}
