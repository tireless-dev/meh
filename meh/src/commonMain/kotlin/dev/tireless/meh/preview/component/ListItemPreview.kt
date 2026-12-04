// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.tireless.meh.component.Avatar
import dev.tireless.meh.component.AvatarColor
import dev.tireless.meh.component.AvatarSize
import dev.tireless.meh.component.Badge
import dev.tireless.meh.component.BadgeKind
import dev.tireless.meh.component.Icon
import dev.tireless.meh.component.ListItem
import dev.tireless.meh.component.Toggle
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.MehTheme
import dev.tireless.meh.theme.ToggleSize

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun ListItemPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val icons = MehTheme.icons

    Column(
      modifier = Modifier
        .fillMaxWidth()
        .border(1.dp, colors.borderSubtle01),
    ) {
      ListItem(
        overline = "ACCOUNT",
        headline = "Jerry Shang",
        supportingText = "jerry@tireless.dev • Organization admin",
        leadingContent = {
          Avatar(
            initials = "JS",
            size = AvatarSize.Large,
            color = AvatarColor.Blue,
            badge = { Badge(kind = BadgeKind.Success) },
          )
        },
        trailingContent = {
          Icon(image = icons.ChevronRight, size = IconSize.Small, tint = colors.iconSecondary)
        },
        onClick = {},
      )
      ListItem(
        headline = "Notifications",
        supportingText = "Alerts for deployments and incidents",
        leadingContent = {
          Icon(image = icons.Notification, size = IconSize.Expressive, tint = colors.iconPrimary)
        },
        trailingContent = { Badge(count = 4) },
        onClick = {},
      )
      ListItem(
        headline = "Offline mode",
        supportingText = "Cache recent cluster metrics locally",
        leadingContent = {
          Icon(image = icons.Download, size = IconSize.Expressive, tint = colors.iconPrimary)
        },
        trailingContent = {
          Toggle(toggled = true, onToggledChange = {}, size = ToggleSize.Small)
        },
      )
      ListItem(
        headline = "Audit export",
        supportingText = "Requires enterprise plan",
        leadingContent = {
          Icon(image = icons.Document, size = IconSize.Expressive, tint = colors.iconDisabled)
        },
        enabled = false,
        showDivider = false,
        onClick = {},
      )
    }
  }
}
