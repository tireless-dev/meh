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
import dev.tireless.meh.component.OtpInput
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun OtpInputPreview() {
  PreviewTheme {
    val spacing = MehTheme.spacing

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing06),
    ) {
      OtpInput(
        value = "482",
        onValueChange = {},
        length = 6,
        label = "Verification code",
        helperText = "Enter the 6-digit code sent to your device.",
      )

      OtpInput(
        value = "1234",
        onValueChange = {},
        length = 4,
        label = "Security PIN (Masked)",
        masked = true,
      )

      OtpInput(
        value = "9912",
        onValueChange = {},
        length = 4,
        label = "One-time passcode",
        invalid = true,
        invalidText = "Code expired. Request a new code.",
      )
    }
  }
}
