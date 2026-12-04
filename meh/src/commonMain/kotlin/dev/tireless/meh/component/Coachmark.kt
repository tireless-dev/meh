// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.Icons
import dev.tireless.meh.theme.MehTheme

private val CoachmarkMaxWidth = 340.dp

/**
 * Carbon-styled high-contrast onboarding / feature-discovery callout card (`backgroundInverse`,
 * `textInverse`, sharp `0.dp` geometry) with optional step badge, skip action, and primary CTA.
 */
@Composable
fun CoachmarkCard(
  title: String,
  description: String,
  primaryActionLabel: String,
  onPrimaryActionClick: () -> Unit,
  modifier: Modifier = Modifier,
  stepLabel: String? = null,
  skipActionLabel: String? = null,
  onSkipActionClick: (() -> Unit)? = null,
  onDismissRequest: (() -> Unit)? = null,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography

  Column(
    modifier = modifier
      .widthIn(max = CoachmarkMaxWidth)
      .fillMaxWidth()
      .shadow(
        elevation = 6.dp,
        shape = RectangleShape,
        ambientColor = colors.shadow,
        spotColor = colors.shadow,
      )
      .background(colors.backgroundInverse)
      .padding(spacing.spacing05),
    verticalArrangement = Arrangement.spacedBy(spacing.spacing03),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.Top,
    ) {
      Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(spacing.spacing01),
      ) {
        if (!stepLabel.isNullOrBlank()) {
          BasicText(
            text = stepLabel,
            style = typography.label01.copy(
              color = colors.linkInverse,
              fontWeight = FontWeight.SemiBold,
            ),
          )
        }
        BasicText(
          text = title,
          style = typography.headingCompact02.copy(color = colors.textInverse),
          modifier = Modifier.semantics { heading() },
        )
      }

      if (onDismissRequest != null) {
        Box(
          modifier = Modifier
            .size(32.dp)
            .semantics { contentDescription = "Close coachmark" }
            .clickable(
              interactionSource = remember { MutableInteractionSource() },
              indication = null,
              role = Role.Button,
              onClick = onDismissRequest,
            ),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            image = Icons.Close,
            size = IconSize.Small,
            tint = colors.iconInverse,
          )
        }
      }
    }

    BasicText(
      text = description,
      style = typography.bodyCompact01.copy(color = colors.textInverse),
    )

    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(top = spacing.spacing02),
      horizontalArrangement = Arrangement.spacedBy(spacing.spacing03, Alignment.End),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      if (!skipActionLabel.isNullOrBlank() && onSkipActionClick != null) {
        BasicText(
          text = skipActionLabel,
          style = typography.bodyCompact01.copy(
            color = colors.linkInverse,
            fontWeight = FontWeight.SemiBold,
          ),
          modifier = Modifier
            .clickable(
              interactionSource = remember { MutableInteractionSource() },
              indication = null,
              role = Role.Button,
              onClick = onSkipActionClick,
            )
            .padding(horizontal = spacing.spacing03, vertical = spacing.spacing02),
        )
      }

      Button(
        text = primaryActionLabel,
        onClick = onPrimaryActionClick,
        kind = ButtonKind.Primary,
        size = ControlSize.Small,
      )
    }
  }
}

/**
 * Modal Carbon-styled [Coachmark] overlay displaying a [CoachmarkCard] over a dimmed `$overlay`
 * backdrop.
 */
@Composable
fun Coachmark(
  title: String,
  description: String,
  primaryActionLabel: String,
  onPrimaryActionClick: () -> Unit,
  onDismissRequest: () -> Unit,
  modifier: Modifier = Modifier,
  stepLabel: String? = null,
  skipActionLabel: String? = null,
  onSkipActionClick: (() -> Unit)? = null,
  alignment: Alignment = Alignment.Center,
  dismissOnScrimClick: Boolean = true,
  properties: DialogProperties = DialogProperties(usePlatformDefaultWidth = false),
) {
  Dialog(
    onDismissRequest = onDismissRequest,
    properties = properties,
  ) {
    Box(
      modifier = modifier
        .fillMaxSize()
        .background(MehTheme.colors.overlay)
        .padding(MehTheme.spacing.spacing05),
      contentAlignment = alignment,
    ) {
      if (dismissOnScrimClick) {
        Box(
          modifier = Modifier
            .fillMaxSize()
            .semantics { contentDescription = "Dismiss coachmark" }
            .clickable(
              interactionSource = remember { MutableInteractionSource() },
              indication = null,
              role = Role.Button,
              onClick = onDismissRequest,
            ),
        )
      }

      CoachmarkCard(
        title = title,
        description = description,
        primaryActionLabel = primaryActionLabel,
        onPrimaryActionClick = onPrimaryActionClick,
        stepLabel = stepLabel,
        skipActionLabel = skipActionLabel,
        onSkipActionClick = onSkipActionClick,
        onDismissRequest = onDismissRequest,
      )
    }
  }
}
