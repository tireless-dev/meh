// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import dev.tireless.meh.component.SpeedDial
import dev.tireless.meh.component.SpeedDialAction
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 320)
@Preview(name = "Dark", widthDp = 320, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun SpeedDialPreview() {
  PreviewTheme {
    val icons = MehTheme.icons
    Box(
      modifier = Modifier.fillMaxWidth(),
      contentAlignment = Alignment.BottomEnd,
    ) {
      SpeedDial(
        expanded = true,
        onExpandedChange = {},
        actions = listOf(
          SpeedDialAction(label = "New deployment", icon = icons.Add, onClick = {}),
          SpeedDialAction(label = "Export logs", icon = icons.Download, onClick = {}),
          SpeedDialAction(label = "Filter clusters", icon = icons.Filter, onClick = {}),
        ),
      )
    }
  }
}
