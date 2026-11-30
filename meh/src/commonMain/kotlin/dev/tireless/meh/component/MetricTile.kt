// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.Icons
import dev.tireless.meh.theme.MehTheme

/**
 * Semantic direction for a [MetricTile] delta indicator.
 */
enum class MetricTrend {
  Positive,
  Negative,
  Neutral,
}

/**
 * Carbon-styled mobile KPI / observability stat tile (`$layer-01`, `1.dp` border, sharp `0.dp`
 * geometry) displaying a metric [label], primary [value], optional [delta] with [trend] icon,
 * and optional [caption].
 */
@Composable
fun MetricTile(
  label: String,
  value: String,
  modifier: Modifier = Modifier,
  delta: String? = null,
  trend: MetricTrend = MetricTrend.Neutral,
  caption: String? = null,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography

  val trendColor = when (trend) {
    MetricTrend.Positive -> colors.supportSuccess
    MetricTrend.Negative -> colors.supportError
    MetricTrend.Neutral -> colors.textSecondary
  }
  val trendIcon = when (trend) {
    MetricTrend.Positive -> Icons.ArrowUp
    MetricTrend.Negative -> Icons.ArrowDown
    MetricTrend.Neutral -> null
  }

  Column(
    modifier = modifier
      .fillMaxWidth()
      .background(colors.layer01)
      .border(width = 1.dp, color = colors.borderSubtle01)
      .padding(spacing.spacing05),
    verticalArrangement = Arrangement.spacedBy(spacing.spacing02),
  ) {
    BasicText(
      text = label,
      style = typography.label01.copy(color = colors.textSecondary),
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
    )

    BasicText(
      text = value,
      style = typography.heading04.copy(
        color = colors.textPrimary,
        fontWeight = FontWeight.SemiBold,
      ),
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
    )

    if (!delta.isNullOrBlank() || !caption.isNullOrBlank()) {
      Row(
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing02),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        if (!delta.isNullOrBlank()) {
          Row(
            horizontalArrangement = Arrangement.spacedBy(spacing.spacing01),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            if (trendIcon != null) {
              Icon(
                image = trendIcon,
                size = IconSize.Small,
                tint = trendColor,
              )
            }
            BasicText(
              text = delta,
              style = typography.label01.copy(
                color = trendColor,
                fontWeight = FontWeight.SemiBold,
              ),
              maxLines = 1,
            )
          }
        }
        if (!caption.isNullOrBlank()) {
          BasicText(
            text = caption,
            style = typography.label01.copy(color = colors.textHelper),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }
    }
  }
}
