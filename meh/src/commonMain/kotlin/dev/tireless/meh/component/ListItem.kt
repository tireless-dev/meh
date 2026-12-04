// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.MehTheme

private val ListItemMinHeight = 56.dp

/**
 * Carbon-styled mobile list/settings row (`56.dp` min height, sharp `0.dp` geometry) with
 * optional [leadingContent] (e.g., [Avatar] or [Icon]), [overline], [headline], [supportingText],
 * [trailingContent] (e.g., [Toggle], [Badge], or chevron), and click interaction states.
 */
@Composable
fun ListItem(
  headline: String,
  modifier: Modifier = Modifier,
  overline: String? = null,
  supportingText: String? = null,
  leadingContent: (@Composable () -> Unit)? = null,
  trailingContent: (@Composable () -> Unit)? = null,
  onClick: (() -> Unit)? = null,
  enabled: Boolean = true,
  showDivider: Boolean = true,
  containerColor: Color = Color.Unspecified,
  interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
  val hovered by interactionSource.collectIsHoveredAsState()
  val pressed by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()

  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography
  val isClickable = onClick != null && enabled
  val baseColor = if (containerColor.isSpecified) containerColor else colors.layer01

  val resolvedContainer = when {
    !isClickable -> baseColor
    pressed -> colors.layerActive01
    hovered -> colors.layerHover01
    else -> baseColor
  }

  val headlineColor = if (enabled) colors.textPrimary else colors.textDisabled
  val supportingColor = if (enabled) colors.textSecondary else colors.textDisabled
  val overlineColor = if (enabled) colors.textHelper else colors.textDisabled

  Row(
    modifier = modifier
      .fillMaxWidth()
      .defaultMinSize(minHeight = ListItemMinHeight)
      .background(resolvedContainer)
      .drawBehind {
        if (showDivider) {
          val stroke = 1.dp.toPx()
          drawLine(
            color = colors.borderSubtle01,
            start = Offset(0f, size.height - stroke / 2f),
            end = Offset(size.width, size.height - stroke / 2f),
            strokeWidth = stroke,
          )
        }
      }
      .then(
        if (focused && isClickable) {
          Modifier.focusBorder(
            focusColor = colors.focus,
            focusInsetColor = null,
          )
        } else {
          Modifier
        },
      )
      .then(
        if (onClick != null) {
          Modifier.clickable(
            enabled = enabled,
            interactionSource = interactionSource,
            indication = null,
            role = Role.Button,
            onClick = onClick,
          )
        } else {
          Modifier
        },
      )
      .padding(horizontal = spacing.spacing05, vertical = spacing.spacing03),
    horizontalArrangement = Arrangement.spacedBy(spacing.spacing04),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    if (leadingContent != null) {
      Box(contentAlignment = Alignment.Center) {
        leadingContent()
      }
    }

    Column(
      modifier = Modifier.weight(1f),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing01),
    ) {
      if (!overline.isNullOrBlank()) {
        BasicText(
          text = overline,
          style = typography.label01.copy(color = overlineColor),
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }
      BasicText(
        text = headline,
        style = typography.bodyCompact01.copy(
          color = headlineColor,
          fontWeight = FontWeight.Medium,
        ),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
      if (!supportingText.isNullOrBlank()) {
        BasicText(
          text = supportingText,
          style = typography.label01.copy(color = supportingColor),
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )
      }
    }

    if (trailingContent != null) {
      Box(contentAlignment = Alignment.CenterEnd) {
        trailingContent()
      }
    }
  }
}
