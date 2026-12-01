// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import dev.tireless.meh.component.Card
import dev.tireless.meh.component.Carousel
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun CarouselPreview() {
  PreviewTheme {
    val slides = listOf(
      Triple("OBSERVABILITY", "Real-time Traces", "Inspect p99 latency spikes across all regions."),
      Triple("AUTOMATION", "Zero-downtime Rollouts", "Canary deployments with automatic rollback."),
      Triple("SECURITY", "Policy Guardrails", "Enforce signed artifacts before production."),
    )

    Carousel(
      itemCount = slides.size,
      modifier = Modifier.fillMaxWidth(),
    ) { index ->
      val (overline, title, body) = slides[index]
      Card(
        overline = overline,
        title = title,
        subtitle = "Slide ${index + 1} of ${slides.size}",
      ) {
        BasicText(
          text = body,
          style = MehTheme.typography.body01.copy(color = MehTheme.colors.textSecondary),
        )
      }
    }
  }
}
