// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.MehTheme
import dev.tireless.meh.theme.dp

/**
 * Carbon-styled structured mobile [Card] with sharp `0.dp` geometry, `$layer-01` surface,
 * `$border-subtle-01` outline, optional edge-to-edge [media] slot, structured header
 * ([overline], [title], [subtitle], [headerAction]), body [content], and optional flush [footer]
 * action bar (populate with [CardFooterAction] for Carbon's flush card footer pattern).
 */
@Composable
fun Card(
  modifier: Modifier = Modifier,
  title: String? = null,
  overline: String? = null,
  subtitle: String? = null,
  media: (@Composable () -> Unit)? = null,
  headerAction: (@Composable () -> Unit)? = null,
  footer: (@Composable RowScope.() -> Unit)? = null,
  onClick: (() -> Unit)? = null,
  enabled: Boolean = true,
  interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
  content: (@Composable ColumnScope.() -> Unit)? = null,
) {
  val hovered by interactionSource.collectIsHoveredAsState()
  val pressed by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()

  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography
  val isClickable = onClick != null && enabled
  val hasHeader = !overline.isNullOrBlank() || !title.isNullOrBlank() || !subtitle.isNullOrBlank() || headerAction != null

  val containerColor = when {
    !isClickable -> colors.layer01
    pressed -> colors.layerActive01
    hovered -> colors.layerHover01
    else -> colors.layer01
  }

  Column(
    modifier = modifier
      .fillMaxWidth()
      .background(containerColor)
      .then(
        if (focused && isClickable) {
          Modifier.focusBorder(
            focusColor = colors.focus,
            focusInsetColor = null,
          )
        } else {
          Modifier.border(width = 1.dp, color = colors.borderSubtle01)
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
      ),
  ) {
    if (media != null) {
      Box(modifier = Modifier.fillMaxWidth()) {
        media()
      }
      if (hasHeader || content != null || footer != null) {
        HorizontalDivider(emphasis = DividerEmphasis.Layer)
      }
    }

    if (hasHeader) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(
            start = spacing.spacing05,
            end = spacing.spacing05,
            top = spacing.spacing05,
            bottom = if (content != null) spacing.spacing03 else spacing.spacing05,
          ),
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing03),
        verticalAlignment = Alignment.Top,
      ) {
        Column(
          modifier = Modifier.weight(1f),
          verticalArrangement = Arrangement.spacedBy(spacing.spacing01),
        ) {
          if (!overline.isNullOrBlank()) {
            BasicText(
              text = overline,
              style = typography.label01.copy(
                color = if (enabled) colors.textHelper else colors.textDisabled,
              ),
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
          if (!title.isNullOrBlank()) {
            BasicText(
              text = title,
              style = typography.headingCompact02.copy(
                color = if (enabled) colors.textPrimary else colors.textDisabled,
              ),
              maxLines = 2,
              overflow = TextOverflow.Ellipsis,
              modifier = Modifier.semantics { heading() },
            )
          }
          if (!subtitle.isNullOrBlank()) {
            BasicText(
              text = subtitle,
              style = typography.label01.copy(
                color = if (enabled) colors.textSecondary else colors.textDisabled,
              ),
              maxLines = 2,
              overflow = TextOverflow.Ellipsis,
            )
          }
        }

        if (headerAction != null) {
          headerAction()
        }
      }
    }

    if (content != null) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(
            start = spacing.spacing05,
            end = spacing.spacing05,
            top = if (hasHeader) 0.dp else spacing.spacing05,
            bottom = spacing.spacing05,
          ),
        verticalArrangement = Arrangement.spacedBy(spacing.spacing03),
        content = content,
      )
    }

    if (footer != null) {
      HorizontalDivider(emphasis = DividerEmphasis.Layer)
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .height(ControlSize.Large.dp),
        verticalAlignment = Alignment.CenterVertically,
        content = footer,
      )
    }
  }
}

/**
 * Flush `48.dp` Carbon action button for use inside a [Card] `footer`, matching Carbon's flush
 * bottom-action bar pattern across [Modal], [BottomSheet], and [BottomActionBar].
 */
@Composable
fun RowScope.CardFooterAction(
  text: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  kind: ButtonKind = ButtonKind.Ghost,
  enabled: Boolean = true,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val interactionSource = remember { MutableInteractionSource() }
  val hovered by interactionSource.collectIsHoveredAsState()
  val pressed by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()

  val isGhost = kind == ButtonKind.Ghost || kind == ButtonKind.Danger.Ghost
  val backgroundColor = when {
    !enabled && isGhost -> Color.Transparent

    !enabled -> colors.buttonDisabled

    kind == ButtonKind.Primary -> when {
      pressed -> colors.buttonPrimaryActive
      hovered -> colors.buttonPrimaryHover
      else -> colors.buttonPrimary
    }

    kind == ButtonKind.Secondary -> when {
      pressed -> colors.buttonSecondaryActive
      hovered -> colors.buttonSecondaryHover
      else -> colors.buttonSecondary
    }

    kind == ButtonKind.Danger.Primary -> when {
      pressed -> colors.buttonDangerActive
      hovered -> colors.buttonDangerHover
      else -> colors.buttonDangerPrimary
    }

    else -> when {
      pressed -> colors.layerActive01
      hovered -> colors.layerHover01
      else -> Color.Transparent
    }
  }

  val textColor = when {
    !enabled && isGhost -> colors.textDisabled
    !enabled -> colors.textOnColorDisabled
    kind == ButtonKind.Danger.Ghost -> colors.textError
    isGhost -> colors.linkPrimary
    else -> colors.textOnColor
  }

  Box(
    modifier = modifier
      .weight(1f)
      .height(ControlSize.Large.dp)
      .background(backgroundColor)
      .then(
        if (focused && enabled) {
          Modifier.focusBorder(
            focusColor = colors.focus,
            focusInsetColor = colors.focusInset.takeIf { !isGhost },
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
