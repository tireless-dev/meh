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
import dev.tireless.meh.component.BottomSheetSurface
import dev.tireless.meh.component.TextInput
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun BottomSheetPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val typography = MehTheme.typography
    val sectionStyle = typography.heading01.copy(color = colors.textPrimary)
    val bodyStyle = typography.body01.copy(color = colors.textPrimary)

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing06),
    ) {
      BasicText(text = "Transactional Bottom Sheet", style = sectionStyle)
      BottomSheetSurface(
        label = "Filter results",
        title = "Deployment region",
        onDismissRequest = {},
        secondaryButtonText = "Reset",
        primaryButtonText = "Apply",
      ) {
        Column(verticalArrangement = Arrangement.spacedBy(spacing.spacing04)) {
          BasicText(
            text = "Choose a region to scope metrics and deployment history.",
            style = bodyStyle,
          )
          TextInput(
            value = "us-east-1",
            onValueChange = {},
            label = "Region",
          )
        }
      }

      BasicText(text = "Danger Bottom Sheet", style = sectionStyle)
      BottomSheetSurface(
        label = "Destructive action",
        title = "Delete workspace?",
        onDismissRequest = {},
        danger = true,
        secondaryButtonText = "Cancel",
        primaryButtonText = "Delete",
      ) {
        BasicText(
          text = "This permanently removes all clusters and audit logs in this workspace.",
          style = bodyStyle,
        )
      }
    }
  }
}
