// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import dev.tireless.meh.component.Badge
import dev.tireless.meh.component.BadgeKind
import dev.tireless.meh.component.BottomNavigation
import dev.tireless.meh.component.BottomNavigationItem
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun BottomNavigationPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val icons = MehTheme.icons
    val sectionStyle = MehTheme.typography.heading01.copy(color = colors.textPrimary)

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing06),
    ) {
      BasicText(text = "Standard (4 Destinations + Badges)", style = sectionStyle)
      BottomNavigation {
        BottomNavigationItem(
          label = "Overview",
          icon = icons.Dashboard,
          selected = true,
          onClick = {},
        )
        BottomNavigationItem(
          label = "Activity",
          icon = icons.Activity,
          selected = false,
          onClick = {},
          badge = { Badge(count = 7) },
        )
        BottomNavigationItem(
          label = "Files",
          icon = icons.Folder,
          selectedIcon = icons.FolderOpen,
          selected = false,
          onClick = {},
        )
        BottomNavigationItem(
          label = "Settings",
          icon = icons.Settings,
          selected = false,
          onClick = {},
          badge = { Badge(kind = BadgeKind.Primary) },
        )
      }

      BasicText(text = "Active Label Only + Disabled Item", style = sectionStyle)
      BottomNavigation {
        BottomNavigationItem(
          label = "Overview",
          icon = icons.Dashboard,
          selected = false,
          onClick = {},
          alwaysShowLabel = false,
        )
        BottomNavigationItem(
          label = "Search",
          icon = icons.Search,
          selected = true,
          onClick = {},
          alwaysShowLabel = false,
        )
        BottomNavigationItem(
          label = "Reports",
          icon = icons.Analytics,
          selected = false,
          enabled = false,
          onClick = {},
          alwaysShowLabel = false,
        )
      }
    }
  }
}
