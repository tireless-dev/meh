// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.tireless.meh.component.Badge
import dev.tireless.meh.component.BottomNavigation
import dev.tireless.meh.component.BottomNavigationItem
import dev.tireless.meh.component.FloatingActionButton
import dev.tireless.meh.component.Scaffold
import dev.tireless.meh.component.Snackbar
import dev.tireless.meh.component.Tile
import dev.tireless.meh.component.TopAppBar
import dev.tireless.meh.component.TopAppBarAction
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 400, heightDp = 560)
@Preview(name = "Dark", widthDp = 400, heightDp = 560, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun ScaffoldPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val icons = MehTheme.icons

    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(480.dp)
        .border(1.dp, colors.borderSubtle01),
    ) {
      Scaffold(
        topBar = {
          TopAppBar(
            title = "Clusters",
            subtitle = "production",
            navigationIcon = icons.Menu,
            navigationContentDescription = "Menu",
            onNavigationClick = {},
            actions = {
              TopAppBarAction(
                icon = icons.Notification,
                contentDescription = "Notifications",
                onClick = {},
                badge = { Badge(count = 2) },
              )
            },
          )
        },
        bottomBar = {
          BottomNavigation {
            BottomNavigationItem(label = "Overview", icon = icons.Dashboard, selected = true, onClick = {})
            BottomNavigationItem(label = "Activity", icon = icons.Activity, selected = false, onClick = {})
            BottomNavigationItem(label = "Settings", icon = icons.Settings, selected = false, onClick = {})
          }
        },
        floatingActionButton = {
          FloatingActionButton(
            icon = icons.Add,
            contentDescription = "New cluster",
            onClick = {},
          )
        },
        snackbarHost = {
          Snackbar(
            message = "Cluster us-east-1 scaled to 4 nodes",
            actionLabel = "Undo",
            onActionClick = {},
          )
        },
      ) { innerPadding ->
        Column(
          modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(spacing.spacing05),
          verticalArrangement = Arrangement.spacedBy(spacing.spacing03),
        ) {
          Tile(modifier = Modifier.fillMaxWidth()) {
            BasicText(
              text = "us-east-1 • 4 nodes healthy",
              style = MehTheme.typography.bodyCompact01.copy(color = colors.textPrimary),
            )
          }
          Tile(modifier = Modifier.fillMaxWidth()) {
            BasicText(
              text = "eu-central-1 • 2 nodes healthy",
              style = MehTheme.typography.bodyCompact01.copy(color = colors.textPrimary),
            )
          }
        }
      }
    }
  }
}
