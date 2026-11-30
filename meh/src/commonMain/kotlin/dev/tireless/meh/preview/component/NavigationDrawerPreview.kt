// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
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
import dev.tireless.meh.component.HorizontalDivider
import dev.tireless.meh.component.NavigationDrawerItem
import dev.tireless.meh.component.NavigationDrawerSectionHeader
import dev.tireless.meh.component.NavigationDrawerSurface
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 360, heightDp = 500)
@Preview(name = "Dark", widthDp = 360, heightDp = 500, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun NavigationDrawerPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val icons = MehTheme.icons

    Box(
      modifier = Modifier
        .height(440.dp)
        .border(1.dp, colors.borderSubtle01),
    ) {
      NavigationDrawerSurface(
        header = {
          Row(
            horizontalArrangement = Arrangement.spacedBy(spacing.spacing04),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Avatar(initials = "JS", size = AvatarSize.Large, color = AvatarColor.Blue)
            Column(verticalArrangement = Arrangement.spacedBy(spacing.spacing01)) {
              BasicText(
                text = "Jerry Shang",
                style = MehTheme.typography.headingCompact01.copy(color = colors.textPrimary),
              )
              BasicText(
                text = "tireless.dev • Admin",
                style = MehTheme.typography.label01.copy(color = colors.textSecondary),
              )
            }
          }
        },
        footer = {
          BasicText(
            text = "meh v0.2.0 • Carbon v11",
            style = MehTheme.typography.label01.copy(color = colors.textHelper),
          )
        },
      ) {
        NavigationDrawerSectionHeader(title = "WORKSPACE")
        NavigationDrawerItem(
          label = "Overview",
          icon = icons.Dashboard,
          selected = true,
          onClick = {},
        )
        NavigationDrawerItem(
          label = "Activity",
          icon = icons.Activity,
          badge = { Badge(count = 6) },
          onClick = {},
        )
        NavigationDrawerItem(
          label = "Documents",
          icon = icons.Document,
          onClick = {},
        )
        HorizontalDivider(modifier = Modifier)
        NavigationDrawerSectionHeader(title = "ACCOUNT")
        NavigationDrawerItem(
          label = "Settings",
          icon = icons.Settings,
          onClick = {},
        )
        NavigationDrawerItem(
          label = "Audit logs",
          icon = icons.List,
          enabled = false,
          onClick = {},
        )
      }
    }
  }
}
