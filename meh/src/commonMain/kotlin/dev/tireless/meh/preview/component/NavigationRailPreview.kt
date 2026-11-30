// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.tireless.meh.component.Avatar
import dev.tireless.meh.component.AvatarColor
import dev.tireless.meh.component.AvatarSize
import dev.tireless.meh.component.Badge
import dev.tireless.meh.component.FabSize
import dev.tireless.meh.component.FloatingActionButton
import dev.tireless.meh.component.NavigationRail
import dev.tireless.meh.component.NavigationRailItem
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 360, heightDp = 420)
@Preview(name = "Dark", widthDp = 360, heightDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun NavigationRailPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val icons = MehTheme.icons

    Row(
      modifier = Modifier
        .fillMaxWidth()
        .height(360.dp)
        .border(1.dp, colors.borderSubtle01),
    ) {
      NavigationRail(
        header = {
          FloatingActionButton(
            icon = icons.Add,
            contentDescription = "New item",
            size = FabSize.Small,
            onClick = {},
          )
        },
        footer = {
          Avatar(initials = "JS", size = AvatarSize.Medium, color = AvatarColor.Blue)
        },
      ) {
        NavigationRailItem(
          label = "Overview",
          icon = icons.Dashboard,
          selected = true,
          onClick = {},
        )
        NavigationRailItem(
          label = "Activity",
          icon = icons.Activity,
          selected = false,
          badge = { Badge(count = 5) },
          onClick = {},
        )
        NavigationRailItem(
          label = "Files",
          icon = icons.Folder,
          selected = false,
          onClick = {},
        )
        NavigationRailItem(
          label = "Settings",
          icon = icons.Settings,
          selected = false,
          enabled = false,
          onClick = {},
        )
      }

      Box(
        modifier = Modifier
          .weight(1f)
          .fillMaxHeight()
          .padding(MehTheme.spacing.spacing05),
        contentAlignment = Alignment.Center,
      ) {
        BasicText(
          text = "Adaptive tablet / landscape content",
          style = MehTheme.typography.body01.copy(color = colors.textSecondary),
        )
      }
    }
  }
}
