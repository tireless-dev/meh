// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.MehTheme

/**
 * Carbon-styled sticky mobile bottom CTA bar (`$layer-01`, `1.dp` top divider, sharp `0.dp`
 * geometry) supporting either a left summary (`summaryLabel` / `summaryValue`) paired with a
 * primary button, or split primary/secondary form actions.
 */
@Composable
fun BottomActionBar(
  primaryActionLabel: String,
  onPrimaryActionClick: () -> Unit,
  modifier: Modifier = Modifier,
  primaryActionEnabled: Boolean = true,
  danger: Boolean = false,
  secondaryActionLabel: String? = null,
  onSecondaryActionClick: (() -> Unit)? = null,
  secondaryActionEnabled: Boolean = true,
  summaryLabel: String? = null,
  summaryValue: String? = null,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography
  val hasSummary = !summaryLabel.isNullOrBlank() || !summaryValue.isNullOrBlank()
  val hasSecondary = !secondaryActionLabel.isNullOrBlank() && onSecondaryActionClick != null

  Row(
    modifier = modifier
      .fillMaxWidth()
      .background(colors.layer01)
      .drawBehind {
        val stroke = 1.dp.toPx()
        drawLine(
          color = colors.borderSubtle00,
          start = Offset(0f, stroke / 2f),
          end = Offset(size.width, stroke / 2f),
          strokeWidth = stroke,
        )
      }
      .padding(horizontal = spacing.spacing05, vertical = spacing.spacing04),
    horizontalArrangement = Arrangement.spacedBy(spacing.spacing03),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    if (hasSummary) {
      Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(spacing.spacing01),
      ) {
        if (!summaryLabel.isNullOrBlank()) {
          BasicText(
            text = summaryLabel,
            style = typography.label01.copy(color = colors.textSecondary),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
        if (!summaryValue.isNullOrBlank()) {
          BasicText(
            text = summaryValue,
            style = typography.headingCompact02.copy(
              color = colors.textPrimary,
              fontWeight = FontWeight.SemiBold,
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }

      Button(
        text = primaryActionLabel,
        onClick = onPrimaryActionClick,
        enabled = primaryActionEnabled,
        kind = if (danger) ButtonKind.Danger.Primary else ButtonKind.Primary,
        size = ControlSize.Large,
      )
    } else {
      if (hasSecondary) {
        Button(
          text = secondaryActionLabel,
          onClick = onSecondaryActionClick,
          enabled = secondaryActionEnabled,
          kind = ButtonKind.Secondary,
          size = ControlSize.Large,
          modifier = Modifier.weight(1f),
        )
      }

      Button(
        text = primaryActionLabel,
        onClick = onPrimaryActionClick,
        enabled = primaryActionEnabled,
        kind = if (danger) ButtonKind.Danger.Primary else ButtonKind.Primary,
        size = ControlSize.Large,
        modifier = Modifier.weight(1f),
      )
    }
  }
}
