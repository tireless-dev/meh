// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import dev.tireless.meh.component.StatusIndicator
import dev.tireless.meh.component.StatusIndicatorKind
import dev.tireless.meh.component.StatusIndicatorSize
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun StatusIndicatorPreview() {
  PreviewTheme {
    val spacing = MehTheme.spacing

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(spacing.spacing07),
    ) {
      Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(spacing.spacing04),
      ) {
        StatusIndicator(
          label = "Operational",
          kind = StatusIndicatorKind.Active,
          subtext = "us-east-1",
        )
        StatusIndicator(
          label = "Syncing",
          kind = StatusIndicatorKind.Info,
        )
        StatusIndicator(
          label = "Degraded",
          kind = StatusIndicatorKind.Warning,
        )
        StatusIndicator(
          label = "Outage",
          kind = StatusIndicatorKind.Error,
        )
        StatusIndicator(
          label = "Paused",
          kind = StatusIndicatorKind.Paused,
          size = StatusIndicatorSize.Small,
        )
        StatusIndicator(
          label = "Offline",
          kind = StatusIndicatorKind.Offline,
          size = StatusIndicatorSize.Small,
        )
      }

      Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(spacing.spacing04),
      ) {
        StatusIndicator(
          label = "Healthy",
          kind = StatusIndicatorKind.Active,
          showIcon = true,
        )
        StatusIndicator(
          label = "Updating",
          kind = StatusIndicatorKind.Info,
          showIcon = true,
        )
        StatusIndicator(
          label = "High latency",
          kind = StatusIndicatorKind.Warning,
          showIcon = true,
        )
        StatusIndicator(
          label = "Failed check",
          kind = StatusIndicatorKind.Error,
          showIcon = true,
        )
        StatusIndicator(
          label = "Scheduled",
          kind = StatusIndicatorKind.Paused,
          showIcon = true,
        )
        StatusIndicator(
          label = "Disconnected",
          kind = StatusIndicatorKind.Offline,
          showIcon = true,
        )
      }
    }
  }
}
