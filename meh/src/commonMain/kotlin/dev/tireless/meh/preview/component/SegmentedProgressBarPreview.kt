// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import dev.tireless.meh.component.SegmentedProgressBar
import dev.tireless.meh.component.SegmentedProgressStatus
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun SegmentedProgressBarPreview() {
  PreviewTheme {
    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing06),
    ) {
      SegmentedProgressBar(
        segments = 4,
        completedSegments = 2,
        activeSegmentProgress = 0.6f,
        label = "Cluster provisioning",
        helperText = "Configuring regional ingress...",
      )
      SegmentedProgressBar(
        segments = 3,
        completedSegments = 3,
        label = "Verification complete",
        status = SegmentedProgressStatus.Success,
      )
      SegmentedProgressBar(
        segments = 4,
        completedSegments = 1,
        label = "Canary rollout",
        helperText = "Health check failed on step 2",
        status = SegmentedProgressStatus.Error,
      )
    }
  }
}
