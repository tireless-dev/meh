// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import dev.tireless.meh.component.AvatarSize
import dev.tireless.meh.component.SkeletonAvatar
import dev.tireless.meh.component.SkeletonPlaceholder
import dev.tireless.meh.component.SkeletonText
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun SkeletonPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val sectionStyle = MehTheme.typography.heading01.copy(color = colors.textPrimary)

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing06),
    ) {
      BasicText(text = "List Row Skeleton", style = sectionStyle)
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing04),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        SkeletonAvatar(size = AvatarSize.Large, animated = false)
        SkeletonText(lines = 2, animated = false, modifier = Modifier.weight(1f))
      }

      BasicText(text = "Heading & Paragraph", style = sectionStyle)
      Column(verticalArrangement = Arrangement.spacedBy(spacing.spacing04)) {
        SkeletonText(lines = 1, heading = true, animated = false, modifier = Modifier.fillMaxWidth(0.55f))
        SkeletonText(lines = 3, animated = false)
      }

      BasicText(text = "Media Block", style = sectionStyle)
      SkeletonPlaceholder(
        animated = false,
        modifier = Modifier
          .fillMaxWidth()
          .height(80.dp),
      )
    }
  }
}
