// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.tireless.meh.component.AdaptiveNavigationItem
import dev.tireless.meh.component.AdaptiveNavigationType
import dev.tireless.meh.component.AdaptiveScaffold
import dev.tireless.meh.component.TopAppBar
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.Icons
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun AdaptiveScaffoldPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val typography = MehTheme.typography
    val items = listOf(
      AdaptiveNavigationItem(id = "overview", label = "Overview", icon = Icons.Dashboard),
      AdaptiveNavigationItem(id = "alerts", label = "Alerts", icon = Icons.Notification, badgeCount = 3),
      AdaptiveNavigationItem(id = "settings", label = "Settings", icon = Icons.Settings),
    )

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing05),
    ) {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(210.dp)
          .border(width = 1.dp, color = colors.borderSubtle01),
      ) {
        AdaptiveScaffold(
          items = items,
          selectedItemId = "overview",
          onItemSelect = {},
          navigationType = AdaptiveNavigationType.BottomBar,
          topBar = { TopAppBar(title = "Compact (BottomBar)") },
        ) { _, padding ->
          BasicText(
            text = "Phone viewport uses BottomNavigation.",
            style = typography.body01.copy(color = colors.textSecondary),
            modifier = Modifier.padding(padding).padding(spacing.spacing05),
          )
        }
      }

      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(210.dp)
          .border(width = 1.dp, color = colors.borderSubtle01),
      ) {
        AdaptiveScaffold(
          items = items,
          selectedItemId = "alerts",
          onItemSelect = {},
          navigationType = AdaptiveNavigationType.NavigationRail,
          topBar = { TopAppBar(title = "Medium (NavigationRail)") },
        ) { _, padding ->
          BasicText(
            text = "Tablet viewport switches to NavigationRail.",
            style = typography.body01.copy(color = colors.textSecondary),
            modifier = Modifier.padding(padding).padding(spacing.spacing05),
          )
        }
      }
    }
  }
}
