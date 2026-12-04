// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import dev.tireless.meh.theme.MehTheme

/**
 * Carbon-styled mobile list or dashboard section header with [title], optional [subtitle],
 * optional trailing action link ([actionLabel]), and optional bottom divider.
 */
@Composable
fun SectionHeader(
  title: String,
  modifier: Modifier = Modifier,
  subtitle: String? = null,
  actionLabel: String? = null,
  onActionClick: (() -> Unit)? = null,
  showDivider: Boolean = false,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography

  Column(modifier = modifier.fillMaxWidth()) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = spacing.spacing03),
      horizontalArrangement = Arrangement.spacedBy(spacing.spacing03),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(spacing.spacing01),
      ) {
        BasicText(
          text = title,
          style = typography.headingCompact01.copy(color = colors.textPrimary),
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.semantics { heading() },
        )
        if (!subtitle.isNullOrBlank()) {
          BasicText(
            text = subtitle,
            style = typography.label01.copy(color = colors.textSecondary),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }

      if (!actionLabel.isNullOrBlank() && onActionClick != null) {
        BasicText(
          text = actionLabel,
          style = typography.label01.copy(
            color = colors.linkPrimary,
            fontWeight = FontWeight.SemiBold,
          ),
          maxLines = 1,
          modifier = Modifier
            .clickable(
              interactionSource = remember { MutableInteractionSource() },
              indication = null,
              role = Role.Button,
              onClick = onActionClick,
            )
            .padding(vertical = spacing.spacing02),
        )
      }
    }

    if (showDivider) {
      HorizontalDivider(emphasis = DividerEmphasis.Subtle)
    }
  }
}
