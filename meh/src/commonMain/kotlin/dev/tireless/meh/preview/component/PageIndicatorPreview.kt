// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import dev.tireless.meh.component.PageIndicator
import dev.tireless.meh.component.PageIndicatorStyle
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 360)
@Preview(name = "Dark", widthDp = 360, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun PageIndicatorPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val sectionStyle = MehTheme.typography.heading01.copy(color = colors.textPrimary)

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing05),
    ) {
      BasicText(text = "Bars (Default)", style = sectionStyle)
      PageIndicator(pageCount = 5, currentPage = 1, style = PageIndicatorStyle.Bars)

      BasicText(text = "Dots", style = sectionStyle)
      PageIndicator(pageCount = 5, currentPage = 2, style = PageIndicatorStyle.Dots)

      BasicText(text = "Counter", style = sectionStyle)
      PageIndicator(pageCount = 5, currentPage = 3, style = PageIndicatorStyle.Counter)
    }
  }
}
