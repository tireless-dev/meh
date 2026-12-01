// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import dev.tireless.meh.component.CircularProgress
import dev.tireless.meh.component.CircularProgressSize
import dev.tireless.meh.component.CircularProgressStatus
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun CircularProgressPreview() {
  PreviewTheme {
    val spacing = MehTheme.spacing

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing06),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.Bottom,
      ) {
        CircularProgress(
          progress = 0.68f,
          size = CircularProgressSize.Small,
          label = "Small",
        )
        CircularProgress(
          progress = 0.76f,
          size = CircularProgressSize.Medium,
          label = "Storage",
          caption = "38 / 50 GB",
        )
        CircularProgress(
          progress = 0.92f,
          size = CircularProgressSize.Large,
          status = CircularProgressStatus.Success,
          label = "SLA Uptime",
          valueText = "99.9%",
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.Top,
      ) {
        CircularProgress(
          progress = 0.82f,
          status = CircularProgressStatus.Warning,
          label = "Memory",
        )
        CircularProgress(
          progress = 0.95f,
          status = CircularProgressStatus.Error,
          label = "Quota",
        )
      }
    }
  }
}
