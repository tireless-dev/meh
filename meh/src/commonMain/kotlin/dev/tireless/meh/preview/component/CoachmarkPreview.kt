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
import dev.tireless.meh.component.CoachmarkCard
import dev.tireless.meh.preview.PreviewTheme

@Preview(name = "Light", widthDp = 380)
@Preview(name = "Dark", widthDp = 380, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun CoachmarkPreview() {
  PreviewTheme {
    Box(
      modifier = Modifier.fillMaxWidth(),
      contentAlignment = Alignment.Center,
    ) {
      CoachmarkCard(
        stepLabel = "STEP 1 OF 3",
        title = "Quick cluster actions",
        description = "Swipe left on any cluster row to copy its ID, export logs, or trigger a rollback.",
        skipActionLabel = "Skip",
        onSkipActionClick = {},
        primaryActionLabel = "Next",
        onPrimaryActionClick = {},
        onDismissRequest = {},
      )
    }
  }
}
