// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.tireless.meh.component.AvatarColor
import dev.tireless.meh.component.AvatarGroup
import dev.tireless.meh.component.AvatarGroupItem
import dev.tireless.meh.component.AvatarSize
import dev.tireless.meh.component.Button
import dev.tireless.meh.component.ButtonKind
import dev.tireless.meh.component.Card
import dev.tireless.meh.component.Tag
import dev.tireless.meh.component.TagType
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun CardPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing05),
    ) {
      Card(
        overline = "PRODUCTION CLUSTER",
        title = "us-east-1 primary",
        subtitle = "Kubernetes 1.31 • 4 healthy nodes",
        media = {
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .height(72.dp)
              .background(colors.layerAccent01),
            contentAlignment = Alignment.Center,
          ) {
            BasicText(
              text = "99.98% uptime • 18ms p95",
              style = MehTheme.typography.code02.copy(color = colors.textPrimary),
            )
          }
        },
        headerAction = {
          Tag(text = "Healthy", type = TagType.Green)
        },
        footer = {
          Button(text = "Logs", kind = ButtonKind.Ghost, size = ControlSize.Small, onClick = {})
          Button(text = "Scale", kind = ButtonKind.Primary, size = ControlSize.Small, onClick = {})
        },
      ) {
        BasicText(
          text = "Auto-scaling active across 3 availability zones with zero failed probes in the last 24h.",
          style = MehTheme.typography.body01.copy(color = colors.textSecondary),
        )
        AvatarGroup(
          items = listOf(
            AvatarGroupItem(initials = "JS", color = AvatarColor.Blue),
            AvatarGroupItem(initials = "AL", color = AvatarColor.Teal),
            AvatarGroupItem(initials = "MK", color = AvatarColor.Purple),
            AvatarGroupItem(initials = "RN", color = AvatarColor.Green),
            AvatarGroupItem(initials = "TK", color = AvatarColor.Magenta),
          ),
          maxVisible = 3,
          size = AvatarSize.Small,
          ringColor = colors.layer01,
        )
      }
    }
  }
}
