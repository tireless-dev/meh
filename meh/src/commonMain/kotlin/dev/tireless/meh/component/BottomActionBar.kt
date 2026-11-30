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
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.MehTheme
import dev.tireless.meh.theme.dp

/**
 * Carbon-styled sticky mobile bottom CTA bar (`$layer-01`, `1.dp` top divider, sharp `0.dp`
 * geometry) supporting either a left summary (`summaryLabel` / `summaryValue`) paired with a
 * primary button, or flush single-line split primary/secondary Carbon action buttons.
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

  if (hasSummary) {
    Row(
      modifier = modifier
        .fillMaxWidth()
        .height(IntrinsicSize.Min)
        .defaultMinSize(minHeight = ControlSize.XLarge.dp)
        .background(colors.layer01)
        .drawBehind {
          val stroke = 1.dp.toPx()
          drawLine(
            color = colors.borderSubtle00,
            start = Offset(0f, stroke / 2f),
            end = Offset(size.width, stroke / 2f),
            strokeWidth = stroke,
          )
        },
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Column(
        modifier = Modifier
          .weight(1f)
          .padding(horizontal = spacing.spacing05, vertical = spacing.spacing03),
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

      BottomActionBarButton(
        text = primaryActionLabel,
        onClick = onPrimaryActionClick,
        enabled = primaryActionEnabled,
        kind = if (danger) ButtonKind.Danger.Primary else ButtonKind.Primary,
        modifier = Modifier
          .fillMaxHeight()
          .defaultMinSize(minWidth = 144.dp),
      )
    }
  } else {
    Row(
      modifier = modifier
        .fillMaxWidth()
        .height(ControlSize.Large.dp)
        .background(colors.layer01)
        .drawBehind {
          val stroke = 1.dp.toPx()
          drawLine(
            color = colors.borderSubtle00,
            start = Offset(0f, stroke / 2f),
            end = Offset(size.width, stroke / 2f),
            strokeWidth = stroke,
          )
        },
    ) {
      if (hasSecondary) {
        BottomActionBarButton(
          text = secondaryActionLabel,
          onClick = onSecondaryActionClick,
          enabled = secondaryActionEnabled,
          kind = ButtonKind.Secondary,
          modifier = Modifier.weight(1f),
        )
      }

      BottomActionBarButton(
        text = primaryActionLabel,
        onClick = onPrimaryActionClick,
        enabled = primaryActionEnabled,
        kind = if (danger) ButtonKind.Danger.Primary else ButtonKind.Primary,
        modifier = Modifier.weight(1f),
      )
    }
  }
}

@Composable
private fun BottomActionBarButton(
  text: String,
  onClick: () -> Unit,
  kind: ButtonKind,
  modifier: Modifier = Modifier,
  enabled: Boolean = true,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val interactionSource = remember { MutableInteractionSource() }
  val hovered by interactionSource.collectIsHoveredAsState()
  val pressed by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()

  val backgroundColor = when {
    !enabled -> colors.buttonDisabled

    kind == ButtonKind.Danger.Primary -> when {
      pressed -> colors.buttonDangerActive
      hovered -> colors.buttonDangerHover
      else -> colors.buttonDangerPrimary
    }

    kind == ButtonKind.Secondary -> when {
      pressed -> colors.buttonSecondaryActive
      hovered -> colors.buttonSecondaryHover
      else -> colors.buttonSecondary
    }

    else -> when {
      pressed -> colors.buttonPrimaryActive
      hovered -> colors.buttonPrimaryHover
      else -> colors.buttonPrimary
    }
  }
  val textColor = if (enabled) colors.textOnColor else colors.textOnColorDisabled

  Box(
    modifier = modifier
      .defaultMinSize(minHeight = ControlSize.Large.dp)
      .background(backgroundColor)
      .then(
        if (focused && enabled) {
          Modifier.focusBorder(
            focusColor = colors.focus,
            focusInsetColor = colors.focusInset,
          )
        } else {
          Modifier
        },
      )
      .clickable(
        interactionSource = interactionSource,
        indication = null,
        enabled = enabled,
        role = Role.Button,
        onClick = onClick,
      )
      .padding(horizontal = spacing.spacing05),
    contentAlignment = Alignment.CenterStart,
  ) {
    BasicText(
      text = text,
      style = MehTheme.typography.bodyCompact01.copy(color = textColor),
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
    )
  }
}
