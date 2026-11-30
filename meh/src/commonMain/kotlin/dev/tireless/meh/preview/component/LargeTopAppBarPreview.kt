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
import dev.tireless.meh.component.LargeTopAppBar
import dev.tireless.meh.component.TopAppBarAction
import dev.tireless.meh.component.TopAppBarSurface
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun LargeTopAppBarPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val icons = MehTheme.icons
    val sectionStyle = MehTheme.typography.heading01.copy(color = colors.textPrimary)

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing05),
    ) {
      BasicText(text = "Expanded (0.0f)", style = sectionStyle)
      LargeTopAppBar(
        title = "Deployments",
        subtitle = "us-east-1 • 4 active clusters",
        collapsedFraction = 0f,
        navigationIcon = icons.ChevronLeft,
        onNavigationClick = {},
        surface = TopAppBarSurface.Layer,
        actions = {
          TopAppBarAction(icon = icons.Search, contentDescription = "Search", onClick = {})
          TopAppBarAction(icon = icons.Settings, contentDescription = "Settings", onClick = {})
        },
      )

      BasicText(text = "Collapsed (1.0f)", style = sectionStyle)
      LargeTopAppBar(
        title = "Deployments",
        subtitle = "us-east-1 • 4 active clusters",
        collapsedFraction = 1f,
        navigationIcon = icons.ChevronLeft,
        onNavigationClick = {},
        surface = TopAppBarSurface.Layer,
        actions = {
          TopAppBarAction(icon = icons.Search, contentDescription = "Search", onClick = {})
          TopAppBarAction(icon = icons.Settings, contentDescription = "Settings", onClick = {})
        },
      )
    }
  }
}
