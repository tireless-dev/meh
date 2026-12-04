// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import dev.tireless.meh.component.ActionSheetAction
import dev.tireless.meh.component.ActionSheetSurface
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun ActionSheetPreview() {
  PreviewTheme {
    val icons = MehTheme.icons

    ActionSheetSurface(
      title = "Deployment actions",
      description = "us-east-1 • release v2.4.1",
      onDismissRequest = {},
      modifier = Modifier.fillMaxWidth(),
      actions = listOf(
        ActionSheetAction(
          label = "Copy deployment ID",
          icon = icons.Copy,
          onClick = {},
        ),
        ActionSheetAction(
          label = "Download logs",
          description = "Export last 24 hours as JSON",
          icon = icons.Download,
          onClick = {},
        ),
        ActionSheetAction(
          label = "Rollback release",
          icon = icons.Undo,
          enabled = false,
          onClick = {},
        ),
        ActionSheetAction(
          label = "Delete deployment",
          icon = icons.TrashCan,
          danger = true,
          onClick = {},
        ),
      ),
    )
  }
}
