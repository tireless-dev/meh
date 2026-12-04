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
import dev.tireless.meh.component.ExtendedFloatingActionButton
import dev.tireless.meh.component.FabKind
import dev.tireless.meh.component.FabSize
import dev.tireless.meh.component.FloatingActionButton
import dev.tireless.meh.preview.PreviewInteractionState
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.preview.rememberPreviewInteractionSource
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 480)
@Preview(name = "Dark", widthDp = 480, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun FloatingActionButtonPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val icons = MehTheme.icons
    val sectionStyle = MehTheme.typography.heading01.copy(color = colors.textPrimary)

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing06),
    ) {
      BasicText(text = "Kinds", style = sectionStyle)
      Row(
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing05),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        FloatingActionButton(icon = icons.Add, contentDescription = "Add", onClick = {}, kind = FabKind.Primary)
        FloatingActionButton(icon = icons.Filter, contentDescription = "Filter", onClick = {}, kind = FabKind.Secondary)
        FloatingActionButton(icon = icons.Search, contentDescription = "Search", onClick = {}, kind = FabKind.Tertiary)
        FloatingActionButton(icon = icons.TrashCan, contentDescription = "Delete", onClick = {}, kind = FabKind.Danger)
        FloatingActionButton(icon = icons.Add, contentDescription = "Disabled", onClick = {}, enabled = false)
      }

      BasicText(text = "Sizes & States", style = sectionStyle)
      Row(
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing05),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        FloatingActionButton(icon = icons.Add, contentDescription = "Small", onClick = {}, size = FabSize.Small)
        FloatingActionButton(icon = icons.Add, contentDescription = "Medium", onClick = {}, size = FabSize.Medium)
        FloatingActionButton(icon = icons.Add, contentDescription = "Large", onClick = {}, size = FabSize.Large)
        FloatingActionButton(
          icon = icons.Add,
          contentDescription = "Focused",
          onClick = {},
          interactionSource = rememberPreviewInteractionSource(PreviewInteractionState.Focus),
        )
      }

      BasicText(text = "Extended", style = sectionStyle)
      Row(
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing04),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        ExtendedFloatingActionButton(text = "New item", icon = icons.Add, onClick = {}, kind = FabKind.Primary)
        ExtendedFloatingActionButton(text = "Filter", icon = icons.Filter, onClick = {}, kind = FabKind.Secondary)
        ExtendedFloatingActionButton(text = "Export", icon = icons.Download, onClick = {}, kind = FabKind.Tertiary)
      }
    }
  }
}
