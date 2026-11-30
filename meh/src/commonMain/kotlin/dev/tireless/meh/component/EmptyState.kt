// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.MehTheme

private val EmptyStateMaxWidth = 360.dp
private val EmptyStateIconContainerSize = 48.dp

/**
 * Carbon-styled placeholder view for empty lists, zero search results, or recoverable mobile
 * error states.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EmptyState(
  title: String,
  modifier: Modifier = Modifier,
  description: String? = null,
  icon: ImageVector? = null,
  primaryActionLabel: String? = null,
  onPrimaryActionClick: (() -> Unit)? = null,
  secondaryActionLabel: String? = null,
  onSecondaryActionClick: (() -> Unit)? = null,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography
  val hasPrimary = !primaryActionLabel.isNullOrBlank() && onPrimaryActionClick != null
  val hasSecondary = !secondaryActionLabel.isNullOrBlank() && onSecondaryActionClick != null

  Column(
    modifier = modifier
      .widthIn(max = EmptyStateMaxWidth)
      .fillMaxWidth()
      .padding(horizontal = spacing.spacing05, vertical = spacing.spacing07),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(spacing.spacing04),
  ) {
    if (icon != null) {
      Box(
        modifier = Modifier
          .size(EmptyStateIconContainerSize)
          .background(colors.layer01)
          .border(width = 1.dp, color = colors.borderSubtle01),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          image = icon,
          size = IconSize.Medium,
          tint = colors.iconSecondary,
        )
      }
    }

    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(spacing.spacing02),
    ) {
      BasicText(
        text = title,
        style = typography.heading03.copy(
          color = colors.textPrimary,
          textAlign = TextAlign.Center,
        ),
        modifier = Modifier.semantics { heading() },
      )

      if (!description.isNullOrBlank()) {
        BasicText(
          text = description,
          style = typography.body01.copy(
            color = colors.textSecondary,
            textAlign = TextAlign.Center,
          ),
        )
      }
    }

    if (hasPrimary || hasSecondary) {
      FlowRow(
        modifier = Modifier.padding(top = spacing.spacing02),
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing03, Alignment.CenterHorizontally),
        verticalArrangement = Arrangement.spacedBy(spacing.spacing03),
      ) {
        if (hasSecondary) {
          Button(
            text = secondaryActionLabel,
            onClick = onSecondaryActionClick,
            kind = ButtonKind.Tertiary,
            size = ControlSize.Medium,
          )
        }
        if (hasPrimary) {
          Button(
            text = primaryActionLabel,
            onClick = onPrimaryActionClick,
            kind = ButtonKind.Primary,
            size = ControlSize.Medium,
          )
        }
      }
    }
  }
}
