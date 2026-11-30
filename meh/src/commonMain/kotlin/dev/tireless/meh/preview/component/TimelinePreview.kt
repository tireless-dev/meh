// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import dev.tireless.meh.component.Timeline
import dev.tireless.meh.component.TimelineEntry
import dev.tireless.meh.component.TimelineStatus
import dev.tireless.meh.preview.PreviewTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun TimelinePreview() {
  PreviewTheme {
    Timeline(
      modifier = Modifier.fillMaxWidth(),
      entries = listOf(
        TimelineEntry(
          title = "Build artifact signed",
          timestamp = "14:02",
          description = "Release v2.4.1 verified with SHA-256 checksum.",
          status = TimelineStatus.Completed,
        ),
        TimelineEntry(
          title = "Rolling out to us-east-1",
          timestamp = "14:05",
          description = "3 of 4 nodes updated and passing health probes.",
          status = TimelineStatus.Current,
        ),
        TimelineEntry(
          title = "High latency warning",
          timestamp = "14:07",
          description = "Edge cache warm-up exceeded 250ms p95 threshold.",
          status = TimelineStatus.Warning,
        ),
        TimelineEntry(
          title = "Canary check failed in ap-northeast-1",
          timestamp = "14:09",
          description = "Automatic rollback triggered on shard 2.",
          status = TimelineStatus.Error,
        ),
        TimelineEntry(
          title = "Promote to global traffic",
          timestamp = "Pending",
          description = "Waiting for regional health checks.",
          status = TimelineStatus.Pending,
        ),
      ),
    )
  }
}
