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
import dev.tireless.meh.component.DescriptionItem
import dev.tireless.meh.component.DescriptionList
import dev.tireless.meh.component.DescriptionListLayout
import dev.tireless.meh.component.StatusIndicator
import dev.tireless.meh.component.StatusIndicatorKind
import dev.tireless.meh.component.StatusIndicatorSize
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun DescriptionListPreview() {
  PreviewTheme {
    val spacing = MehTheme.spacing

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing05),
    ) {
      DescriptionList(
        title = "Deployment Summary",
        items = listOf(
          DescriptionItem(
            term = "Cluster ID",
            description = "prod-us-east-04",
            onCopyClick = {},
          ),
          DescriptionItem(
            term = "Status",
            description = "",
            trailing = {
              StatusIndicator(
                label = "Active",
                kind = StatusIndicatorKind.Active,
                size = StatusIndicatorSize.Small,
              )
            },
          ),
          DescriptionItem(
            term = "Monthly Estimate",
            description = "$248.00",
            supportingText = "Billed on the 1st",
          ),
        ),
      )

      DescriptionList(
        title = "Webhook Endpoint",
        layout = DescriptionListLayout.Stacked,
        items = listOf(
          DescriptionItem(
            term = "Destination URL",
            description = "https://api.tireless.dev/v2/hooks/deployments",
            supportingText = "TLS 1.3 verified",
            onCopyClick = {},
          ),
        ),
      )
    }
  }
}
