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
import dev.tireless.meh.component.Banner
import dev.tireless.meh.component.BannerKind
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun BannerPreview() {
  PreviewTheme {
    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
    ) {
      Banner(
        message = "A new app update is ready to install.",
        kind = BannerKind.Info,
        actionLabel = "Update",
        onActionClick = {},
        onDismiss = {},
      )
      Banner(
        message = "All clusters synced across 3 regions.",
        kind = BannerKind.Success,
        onDismiss = {},
      )
      Banner(
        message = "You are viewing cached data while offline.",
        kind = BannerKind.Warning,
        actionLabel = "Retry",
        onActionClick = {},
      )
      Banner(
        message = "Authentication token expired.",
        kind = BannerKind.Error,
        actionLabel = "Sign in",
        onActionClick = {},
      )
      Banner(
        message = "Scheduled maintenance tonight at 02:00 UTC.",
        kind = BannerKind.Inverse,
        actionLabel = "Details",
        onActionClick = {},
        onDismiss = {},
      )
    }
  }
}
