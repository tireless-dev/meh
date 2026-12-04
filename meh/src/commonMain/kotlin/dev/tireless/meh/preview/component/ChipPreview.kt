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
import dev.tireless.meh.component.ChipGroup
import dev.tireless.meh.component.FilterChip
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun ChipPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val icons = MehTheme.icons
    val sectionStyle = MehTheme.typography.heading01.copy(color = colors.textPrimary)

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing05),
    ) {
      BasicText(text = "Filter Chips (Small)", style = sectionStyle)
      ChipGroup(horizontalScrollable = false) {
        FilterChip(label = "All", selected = true, count = 24, onClick = {})
        FilterChip(label = "Healthy", selected = false, count = 18, onClick = {})
        FilterChip(label = "Degraded", selected = false, count = 4, onClick = {})
        FilterChip(label = "Archived", selected = false, enabled = false, onClick = {})
      }

      BasicText(text = "Medium Chips with Icons", style = sectionStyle)
      ChipGroup(horizontalScrollable = false) {
        FilterChip(
          label = "Production",
          selected = true,
          size = ControlSize.Medium,
          onClick = {},
        )
        FilterChip(
          label = "Filter",
          selected = false,
          icon = icons.Filter,
          size = ControlSize.Medium,
          onClick = {},
        )
        FilterChip(
          label = "Alerts",
          selected = true,
          showCheckmark = false,
          icon = icons.Notification,
          size = ControlSize.Medium,
          onClick = {},
        )
      }
    }
  }
}
