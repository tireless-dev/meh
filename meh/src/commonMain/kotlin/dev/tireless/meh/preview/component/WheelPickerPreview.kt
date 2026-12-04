// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.tireless.meh.component.WheelPicker
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 380)
@Preview(name = "Dark", widthDp = 380, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun WheelPickerPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val sectionStyle = MehTheme.typography.heading01.copy(color = colors.textPrimary)

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing04),
    ) {
      BasicText(text = "Region & Time Pickers", style = sectionStyle)
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing04),
      ) {
        WheelPicker(
          items = listOf("us-east-1", "us-west-2", "eu-central-1", "ap-northeast-1", "ap-south-1"),
          selectedIndex = 2,
          onSelectedIndexChange = {},
          visibleItemCount = 5,
          modifier = Modifier
            .weight(1.4f)
            .border(1.dp, colors.borderSubtle01),
        )
        WheelPicker(
          items = listOf("08:00", "09:00", "10:00", "11:00", "12:00"),
          selectedIndex = 1,
          onSelectedIndexChange = {},
          visibleItemCount = 5,
          modifier = Modifier
            .weight(1f)
            .border(1.dp, colors.borderSubtle01),
        )
      }
    }
  }
}
