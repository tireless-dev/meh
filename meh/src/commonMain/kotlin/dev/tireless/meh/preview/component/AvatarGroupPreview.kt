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
import dev.tireless.meh.component.AvatarColor
import dev.tireless.meh.component.AvatarGroup
import dev.tireless.meh.component.AvatarGroupItem
import dev.tireless.meh.component.AvatarSize
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 380)
@Preview(name = "Dark", widthDp = 380, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun AvatarGroupPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val sectionStyle = MehTheme.typography.heading01.copy(color = colors.textPrimary)

    val team = listOf(
      AvatarGroupItem(initials = "JS", color = AvatarColor.Blue),
      AvatarGroupItem(initials = "AL", color = AvatarColor.Teal),
      AvatarGroupItem(initials = "MK", color = AvatarColor.Purple),
      AvatarGroupItem(initials = "RN", color = AvatarColor.Green),
      AvatarGroupItem(initials = "TK", color = AvatarColor.Magenta),
      AvatarGroupItem(initials = "CL", color = AvatarColor.Red),
    )

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing05),
    ) {
      BasicText(text = "Small (max 4)", style = sectionStyle)
      AvatarGroup(items = team, maxVisible = 4, size = AvatarSize.Small)

      BasicText(text = "Medium (max 3)", style = sectionStyle)
      AvatarGroup(items = team, maxVisible = 3, size = AvatarSize.Medium)

      BasicText(text = "Large (no overflow)", style = sectionStyle)
      AvatarGroup(items = team.take(3), maxVisible = 4, size = AvatarSize.Large)
    }
  }
}
