// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.MehTheme

/**
 * Horizontal viewport size bucket for responsive Compose Multiplatform layouts.
 */
enum class WindowWidthSizeClass {
  /** Phones in portrait (`< 600.dp`). */
  Compact,

  /** Tablets in portrait and unfolded foldables (`600.dp ..< 840.dp`). */
  Medium,

  /** Tablets in landscape and desktop windows (`>= 840.dp`). */
  Expanded,
}

/**
 * Vertical viewport size bucket for responsive Compose Multiplatform layouts.
 */
enum class WindowHeightSizeClass {
  /** Phones in landscape (`< 480.dp`). */
  Compact,

  /** Standard phones and tablets (`480.dp ..< 900.dp`). */
  Medium,

  /** Tall tablets and desktop monitors (`>= 900.dp`). */
  Expanded,
}

/**
 * Pair of [widthSizeClass] and [heightSizeClass] derived from the available viewport dimensions.
 */
@Immutable
data class WindowSizeClass(
  val widthSizeClass: WindowWidthSizeClass,
  val heightSizeClass: WindowHeightSizeClass,
) {
  companion object {
    val CompactWidthBreakpoint: Dp = 600.dp
    val ExpandedWidthBreakpoint: Dp = 840.dp
    val CompactHeightBreakpoint: Dp = 480.dp
    val ExpandedHeightBreakpoint: Dp = 900.dp

    fun calculateFromSize(
      width: Dp,
      height: Dp,
    ): WindowSizeClass {
      val widthClass = when {
        width < CompactWidthBreakpoint -> WindowWidthSizeClass.Compact
        width < ExpandedWidthBreakpoint -> WindowWidthSizeClass.Medium
        else -> WindowWidthSizeClass.Expanded
      }
      val heightClass = when {
        height < CompactHeightBreakpoint -> WindowHeightSizeClass.Compact
        height < ExpandedHeightBreakpoint -> WindowHeightSizeClass.Medium
        else -> WindowHeightSizeClass.Expanded
      }
      return WindowSizeClass(
        widthSizeClass = widthClass,
        heightSizeClass = heightClass,
      )
    }
  }
}

/**
 * Navigation chrome selected by [AdaptiveScaffold].
 */
enum class AdaptiveNavigationType {
  /** Bottom navigation bar for compact screens. */
  BottomBar,

  /** Leading vertical navigation rail for medium screens. */
  NavigationRail,

  /** Permanent leading navigation drawer for expanded screens. */
  PermanentDrawer,
}

/**
 * Destination item rendered across [BottomNavigation], [NavigationRail], and
 * [NavigationDrawerSurface] by [AdaptiveScaffold].
 */
@Immutable
data class AdaptiveNavigationItem(
  val id: String,
  val label: String,
  val icon: ImageVector,
  val badgeCount: Int? = null,
  val badgeDot: Boolean = false,
  val enabled: Boolean = true,
)

/**
 * Responsive Carbon-styled scaffold that automatically adapts primary navigation chrome across
 * [WindowWidthSizeClass.Compact] ([BottomNavigation]), [WindowWidthSizeClass.Medium]
 * ([NavigationRail]), and [WindowWidthSizeClass.Expanded] (permanent [NavigationDrawerSurface]).
 */
@Composable
fun AdaptiveScaffold(
  items: List<AdaptiveNavigationItem>,
  selectedItemId: String,
  onItemSelect: (AdaptiveNavigationItem) -> Unit,
  modifier: Modifier = Modifier,
  navigationType: AdaptiveNavigationType? = null,
  topBar: @Composable () -> Unit = {},
  floatingActionButton: @Composable () -> Unit = {},
  floatingActionButtonPosition: FabPosition = FabPosition.End,
  snackbarHost: @Composable () -> Unit = {},
  railHeader: (@Composable ColumnScope.() -> Unit)? = null,
  railFooter: (@Composable ColumnScope.() -> Unit)? = null,
  drawerHeader: (@Composable ColumnScope.() -> Unit)? = null,
  drawerFooter: (@Composable ColumnScope.() -> Unit)? = null,
  drawerWidth: Dp = 256.dp,
  containerColor: Color = MehTheme.colors.background,
  content: @Composable (WindowSizeClass, PaddingValues) -> Unit,
) {
  BoxWithConstraints(
    modifier = modifier
      .fillMaxSize()
      .background(containerColor),
  ) {
    val windowSizeClass = WindowSizeClass.calculateFromSize(
      width = maxWidth,
      height = maxHeight,
    )
    val resolvedNavigationType = navigationType ?: when (windowSizeClass.widthSizeClass) {
      WindowWidthSizeClass.Compact -> AdaptiveNavigationType.BottomBar
      WindowWidthSizeClass.Medium -> AdaptiveNavigationType.NavigationRail
      WindowWidthSizeClass.Expanded -> AdaptiveNavigationType.PermanentDrawer
    }

    Row(modifier = Modifier.fillMaxSize()) {
      if (items.isNotEmpty() && resolvedNavigationType == AdaptiveNavigationType.NavigationRail) {
        NavigationRail(
          modifier = Modifier.fillMaxHeight(),
          header = railHeader,
          footer = railFooter,
        ) {
          items.forEach { item ->
            NavigationRailItem(
              selected = item.id == selectedItemId,
              onClick = { onItemSelect(item) },
              icon = item.icon,
              label = item.label,
              enabled = item.enabled,
              badge = adaptiveBadgeSlot(item),
            )
          }
        }
      } else if (items.isNotEmpty() && resolvedNavigationType == AdaptiveNavigationType.PermanentDrawer) {
        NavigationDrawerSurface(
          modifier = Modifier.fillMaxHeight(),
          width = drawerWidth,
          header = drawerHeader,
          footer = drawerFooter,
        ) {
          items.forEach { item ->
            NavigationDrawerItem(
              label = item.label,
              selected = item.id == selectedItemId,
              onClick = { onItemSelect(item) },
              icon = item.icon,
              enabled = item.enabled,
              badge = adaptiveBadgeSlot(item),
            )
          }
        }
        VerticalDivider()
      }

      Box(
        modifier = Modifier
          .weight(1f)
          .fillMaxHeight(),
      ) {
        Scaffold(
          modifier = Modifier.fillMaxSize(),
          topBar = topBar,
          bottomBar = {
            if (items.isNotEmpty() && resolvedNavigationType == AdaptiveNavigationType.BottomBar) {
              BottomNavigation {
                items.forEach { item ->
                  BottomNavigationItem(
                    selected = item.id == selectedItemId,
                    onClick = { onItemSelect(item) },
                    icon = item.icon,
                    label = item.label,
                    enabled = item.enabled,
                    badge = adaptiveBadgeSlot(item),
                  )
                }
              }
            }
          },
          floatingActionButton = floatingActionButton,
          floatingActionButtonPosition = floatingActionButtonPosition,
          snackbarHost = snackbarHost,
          containerColor = containerColor,
        ) { innerPadding ->
          content(windowSizeClass, innerPadding)
        }
      }
    }
  }
}

private fun adaptiveBadgeSlot(item: AdaptiveNavigationItem): (@Composable () -> Unit)? = when {
  item.badgeCount != null && item.badgeCount > 0 -> {
    { Badge(count = item.badgeCount) }
  }

  item.badgeDot -> {
    { Badge() }
  }

  else -> null
}
