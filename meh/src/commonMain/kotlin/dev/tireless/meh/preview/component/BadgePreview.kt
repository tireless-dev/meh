// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import dev.tireless.meh.component.Badge
import dev.tireless.meh.component.BadgeKind
import dev.tireless.meh.component.BadgedBox
import dev.tireless.meh.component.Icon
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun BadgePreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val sectionStyle = MehTheme.typography.heading01.copy(color = colors.textPrimary)

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing06),
    ) {
      BasicText(text = "Kinds (Count & Text)", style = sectionStyle)
      Row(
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing04),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Badge(count = 3, kind = BadgeKind.Danger)
        Badge(count = 12, kind = BadgeKind.Primary)
        Badge(count = 120, kind = BadgeKind.Neutral)
        Badge(text = "NEW", kind = BadgeKind.Success)
        Badge(text = "!", kind = BadgeKind.Warning)
      }

      BasicText(text = "Status Dots", style = sectionStyle)
      Row(
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing05),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Badge(kind = BadgeKind.Danger)
        Badge(kind = BadgeKind.Primary)
        Badge(kind = BadgeKind.Neutral)
        Badge(kind = BadgeKind.Success)
        Badge(kind = BadgeKind.Warning)
      }

      BasicText(text = "BadgedBox Anchoring", style = sectionStyle)
      Row(
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing06),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        BadgedBox(badge = { Badge(count = 5) }) {
          Icon(image = MehTheme.icons.Notification, size = IconSize.Medium, tint = colors.iconPrimary)
        }
        BadgedBox(badge = { Badge(count = 104, kind = BadgeKind.Primary) }) {
          Icon(image = MehTheme.icons.Document, size = IconSize.Medium, tint = colors.iconPrimary)
        }
        BadgedBox(badge = { Badge(kind = BadgeKind.Success) }) {
          Icon(image = MehTheme.icons.UserAvatar, size = IconSize.Medium, tint = colors.iconPrimary)
        }
      }
    }
  }
}
