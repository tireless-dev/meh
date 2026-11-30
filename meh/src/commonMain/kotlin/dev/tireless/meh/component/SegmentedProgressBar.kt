// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.Colors
import dev.tireless.meh.theme.MehTheme

/**
 * Semantic status color for [SegmentedProgressBar].
 */
enum class SegmentedProgressStatus {
  Active,
  Success,
  Error,
}

/**
 * Carbon-styled multi-segment horizontal progress bar with sharp `0.dp` segments for mobile
 * onboarding steps, multi-part uploads, or quota breakdowns.
 */
@Composable
fun SegmentedProgressBar(
  segments: Int,
  completedSegments: Int,
  modifier: Modifier = Modifier,
  activeSegmentProgress: Float = 0f,
  label: String? = null,
  helperText: String? = null,
  status: SegmentedProgressStatus = SegmentedProgressStatus.Active,
  barHeight: Dp = 6.dp,
) {
  val safeSegments = segments.coerceAtLeast(1)
  val safeCompleted = completedSegments.coerceIn(0, safeSegments)
  val safeActiveProgress = activeSegmentProgress.coerceIn(0f, 1f)
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography
  val fillColor = resolveSegmentedProgressColor(status, colors)

  Column(
    modifier = modifier
      .fillMaxWidth()
      .semantics {
        contentDescription = "$safeCompleted of $safeSegments steps completed"
      },
    verticalArrangement = Arrangement.spacedBy(spacing.spacing02),
  ) {
    if (!label.isNullOrBlank()) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        BasicText(
          text = label,
          style = typography.label01.copy(
            color = colors.textPrimary,
            fontWeight = FontWeight.SemiBold,
          ),
        )
        BasicText(
          text = "$safeCompleted / $safeSegments",
          style = typography.label01.copy(color = colors.textSecondary),
        )
      }
    }

    Row(
      modifier = Modifier
        .fillMaxWidth()
        .height(barHeight),
      horizontalArrangement = Arrangement.spacedBy(spacing.spacing02),
    ) {
      repeat(safeSegments) { index ->
        val fraction = when {
          index < safeCompleted -> 1f
          index == safeCompleted -> safeActiveProgress
          else -> 0f
        }
        Box(
          modifier = Modifier
            .weight(1f)
            .fillMaxHeight()
            .background(colors.layerAccent01),
        ) {
          if (fraction > 0f) {
            Box(
              modifier = Modifier
                .fillMaxWidth(fraction)
                .fillMaxHeight()
                .background(fillColor),
            )
          }
        }
      }
    }

    if (!helperText.isNullOrBlank()) {
      BasicText(
        text = helperText,
        style = typography.label01.copy(
          color = if (status == SegmentedProgressStatus.Error) colors.textError else colors.textHelper,
        ),
      )
    }
  }
}

private fun resolveSegmentedProgressColor(
  status: SegmentedProgressStatus,
  colors: Colors,
): Color = when (status) {
  SegmentedProgressStatus.Active -> colors.borderInteractive
  SegmentedProgressStatus.Success -> colors.supportSuccess
  SegmentedProgressStatus.Error -> colors.supportError
}
