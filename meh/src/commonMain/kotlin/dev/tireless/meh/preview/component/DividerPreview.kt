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
import dev.tireless.meh.component.DividerEmphasis
import dev.tireless.meh.component.HorizontalDivider
import dev.tireless.meh.component.VerticalDivider
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun DividerPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val sectionStyle = MehTheme.typography.heading01.copy(color = colors.textPrimary)
    val labelStyle = MehTheme.typography.label01.copy(color = colors.textSecondary)

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing05),
    ) {
      BasicText(text = "Horizontal Emphases", style = sectionStyle)
      Column(verticalArrangement = Arrangement.spacedBy(spacing.spacing03)) {
        BasicText(text = "Subtle (borderSubtle00)", style = labelStyle)
        HorizontalDivider(emphasis = DividerEmphasis.Subtle)
        BasicText(text = "Layer (borderSubtle01)", style = labelStyle)
        HorizontalDivider(emphasis = DividerEmphasis.Layer)
        BasicText(text = "Strong (borderStrong01) + Start Indent", style = labelStyle)
        HorizontalDivider(emphasis = DividerEmphasis.Strong, startIndent = 32.dp)
      }

      BasicText(text = "Vertical Dividers", style = sectionStyle)
      Row(
        modifier = Modifier.height(32.dp),
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing04),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        BasicText(text = "Overview", style = labelStyle)
        VerticalDivider(emphasis = DividerEmphasis.Subtle)
        BasicText(text = "Metrics", style = labelStyle)
        VerticalDivider(emphasis = DividerEmphasis.Strong, topIndent = 4.dp, bottomIndent = 4.dp)
        BasicText(text = "Logs", style = labelStyle)
      }
    }
  }
}
