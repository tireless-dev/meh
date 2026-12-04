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
import dev.tireless.meh.component.Avatar
import dev.tireless.meh.component.AvatarColor
import dev.tireless.meh.component.AvatarSize
import dev.tireless.meh.component.Badge
import dev.tireless.meh.component.BadgeKind
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun AvatarPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val sectionStyle = MehTheme.typography.heading01.copy(color = colors.textPrimary)

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing06),
    ) {
      BasicText(text = "Sizes", style = sectionStyle)
      Row(
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing04),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Avatar(initials = "JS", size = AvatarSize.Small)
        Avatar(initials = "JS", size = AvatarSize.Medium)
        Avatar(initials = "JS", size = AvatarSize.Large)
        Avatar(initials = "JS", size = AvatarSize.XLarge)
      }

      BasicText(text = "Colors & Icon Fallback", style = sectionStyle)
      Row(
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing03),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Avatar(initials = "GR", color = AvatarColor.Gray)
        Avatar(initials = "BL", color = AvatarColor.Blue)
        Avatar(initials = "GN", color = AvatarColor.Green)
        Avatar(initials = "PR", color = AvatarColor.Purple)
        Avatar(initials = "TL", color = AvatarColor.Teal)
        Avatar(initials = "RD", color = AvatarColor.Red)
        Avatar(color = AvatarColor.Cyan)
      }

      BasicText(text = "With Status Badge", style = sectionStyle)
      Row(
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing05),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Avatar(
          initials = "AL",
          size = AvatarSize.Large,
          color = AvatarColor.Teal,
          badge = { Badge(kind = BadgeKind.Success) },
        )
        Avatar(
          initials = "MK",
          size = AvatarSize.XLarge,
          color = AvatarColor.Purple,
          badge = { Badge(kind = BadgeKind.Danger) },
        )
      }
    }
  }
}
