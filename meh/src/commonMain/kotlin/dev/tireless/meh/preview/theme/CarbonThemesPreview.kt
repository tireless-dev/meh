// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.tireless.meh.component.Button
import dev.tireless.meh.component.ButtonKind
import dev.tireless.meh.component.StatusIndicator
import dev.tireless.meh.component.StatusIndicatorKind
import dev.tireless.meh.component.StatusIndicatorSize
import dev.tireless.meh.component.Tag
import dev.tireless.meh.component.TagType
import dev.tireless.meh.theme.CarbonTheme
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.MehTheme

@Preview(name = "All Four Carbon Themes", widthDp = 640)
@Composable
internal fun CarbonThemesPreview() {
  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(1.dp),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(1.dp),
    ) {
      ThemeTile(theme = CarbonTheme.White, title = "White", modifier = Modifier.weight(1f))
      ThemeTile(theme = CarbonTheme.Gray10, title = "Gray 10", modifier = Modifier.weight(1f))
    }
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(1.dp),
    ) {
      ThemeTile(theme = CarbonTheme.Gray90, title = "Gray 90", modifier = Modifier.weight(1f))
      ThemeTile(theme = CarbonTheme.Gray100, title = "Gray 100", modifier = Modifier.weight(1f))
    }
  }
}

@Composable
private fun ThemeTile(
  theme: CarbonTheme,
  title: String,
  modifier: Modifier = Modifier,
) {
  MehTheme(theme = theme) {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val typography = MehTheme.typography

    Column(
      modifier = modifier
        .background(colors.background)
        .padding(spacing.spacing05),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing04),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        BasicText(
          text = title,
          style = typography.heading03.copy(
            color = colors.textPrimary,
            fontWeight = FontWeight.SemiBold,
          ),
        )
        Tag(
          text = if (theme.isDark) "Dark" else "Light",
          type = TagType.Blue,
        )
      }

      Column(
        modifier = Modifier
          .fillMaxWidth()
          .background(colors.layer01)
          .border(width = 1.dp, color = colors.borderSubtle01)
          .padding(spacing.spacing04),
        verticalArrangement = Arrangement.spacedBy(spacing.spacing03),
      ) {
        BasicText(
          text = "Layer 01 surface",
          style = typography.headingCompact01.copy(color = colors.textPrimary),
        )
        StatusIndicator(
          label = "Operational",
          kind = StatusIndicatorKind.Active,
          size = StatusIndicatorSize.Small,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(spacing.spacing03)) {
          Button(
            text = "Save",
            size = ControlSize.Small,
            onClick = {},
          )
          Button(
            text = "Cancel",
            kind = ButtonKind.Secondary,
            size = ControlSize.Small,
            onClick = {},
          )
        }
      }
    }
  }
}
