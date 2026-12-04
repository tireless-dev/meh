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
import dev.tireless.meh.component.Snackbar
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun SnackbarPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val sectionStyle = MehTheme.typography.heading01.copy(color = colors.textPrimary)

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing05),
    ) {
      BasicText(text = "Simple", style = sectionStyle)
      Snackbar(message = "Deployment saved to us-east-1")

      BasicText(text = "With Action", style = sectionStyle)
      Snackbar(
        message = "3 cluster instances archived",
        actionLabel = "Undo",
        onActionClick = {},
      )

      BasicText(text = "With Action & Dismiss", style = sectionStyle)
      Snackbar(
        message = "Connection lost. Retrying automatically in 5s.",
        actionLabel = "Retry",
        onActionClick = {},
        onDismiss = {},
      )
    }
  }
}
