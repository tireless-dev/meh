// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import dev.tireless.meh.component.ColorSwatchDefaults
import dev.tireless.meh.component.ColorSwatchPicker
import dev.tireless.meh.preview.PreviewTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun ColorSwatchPickerPreview() {
  PreviewTheme {
    ColorSwatchPicker(
      swatches = ColorSwatchDefaults.CarbonPalette,
      selectedId = "teal-50",
      onSelect = {},
      label = "Workspace accent",
      modifier = Modifier.fillMaxWidth(),
    )
  }
}
