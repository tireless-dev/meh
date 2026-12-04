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
import dev.tireless.meh.component.ContextualActionBar
import dev.tireless.meh.component.ContextualActionBarAction
import dev.tireless.meh.component.ContextualActionBarSurface
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun ContextualActionBarPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val icons = MehTheme.icons
    val sectionStyle = MehTheme.typography.heading01.copy(color = colors.textPrimary)

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing05),
    ) {
      BasicText(text = "Brand Surface (Default)", style = sectionStyle)
      ContextualActionBar(
        selectedCount = 3,
        onClearSelection = {},
        surface = ContextualActionBarSurface.Brand,
        actions = {
          ContextualActionBarAction(icon = icons.Copy, contentDescription = "Copy", onClick = {})
          ContextualActionBarAction(icon = icons.Download, contentDescription = "Export", onClick = {})
          ContextualActionBarAction(icon = icons.TrashCan, contentDescription = "Delete", onClick = {})
        },
      )

      BasicText(text = "Inverse Surface", style = sectionStyle)
      ContextualActionBar(
        selectedCount = 12,
        onClearSelection = {},
        surface = ContextualActionBarSurface.Inverse,
        actions = {
          ContextualActionBarAction(icon = icons.Download, contentDescription = "Export", onClick = {})
          ContextualActionBarAction(icon = icons.TrashCan, contentDescription = "Delete", onClick = {})
        },
      )
    }
  }
}
