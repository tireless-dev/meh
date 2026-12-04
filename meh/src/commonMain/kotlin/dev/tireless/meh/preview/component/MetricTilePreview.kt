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
import dev.tireless.meh.component.MetricTile
import dev.tireless.meh.component.MetricTrend
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun MetricTilePreview() {
  PreviewTheme {
    val spacing = MehTheme.spacing

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing04),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing04),
      ) {
        MetricTile(
          label = "Throughput",
          value = "42.8k",
          delta = "+12.4%",
          trend = MetricTrend.Positive,
          caption = "req/s",
          modifier = Modifier.weight(1f),
        )
        MetricTile(
          label = "Error Rate",
          value = "0.42%",
          delta = "+0.18%",
          trend = MetricTrend.Negative,
          caption = "vs. 24h",
          modifier = Modifier.weight(1f),
        )
      }
      MetricTile(
        label = "Active Nodes",
        value = "128",
        delta = "0%",
        trend = MetricTrend.Neutral,
        caption = "All 4 regions healthy",
      )
    }
  }
}
