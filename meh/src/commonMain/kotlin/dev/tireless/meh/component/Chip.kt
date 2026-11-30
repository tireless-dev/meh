// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.Icons
import dev.tireless.meh.theme.MehTheme
import dev.tireless.meh.theme.dp

/**
 * Carbon-styled touch-friendly filter/choice chip with sharp `0.dp` geometry, high-contrast
 * inverse selected surface (`layerSelectedInverse`), optional leading icon or checkmark, and
 * optional trailing count.
 */
@Composable
fun FilterChip(
  label: String,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  enabled: Boolean = true,
  icon: ImageVector? = null,
  showCheckmark: Boolean = true,
  count: Int? = null,
  size: ControlSize = ControlSize.Small,
  interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
  val hovered by interactionSource.collectIsHoveredAsState()
  val pressed by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()

  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val effectiveSize = when (size) {
    ControlSize.Small, ControlSize.Medium -> size
    else -> ControlSize.Small
  }

  val containerColor = when {
    !enabled && selected -> colors.layerSelectedDisabled
    !enabled -> Color.Transparent
    selected && pressed -> colors.backgroundInverse
    selected && hovered -> colors.backgroundInverseHover
    selected -> colors.layerSelectedInverse
    pressed -> colors.layerActive01
    hovered -> colors.layerHover01
    else -> colors.layer01
  }

  val borderColor = when {
    !enabled -> colors.borderDisabled
    selected -> Color.Transparent
    else -> colors.borderStrong01
  }

  val contentColor = when {
    !enabled && selected -> colors.textOnColorDisabled
    !enabled -> colors.textDisabled
    selected -> colors.textInverse
    else -> colors.textPrimary
  }

  val iconTint = when {
    !enabled && selected -> colors.iconOnColorDisabled
    !enabled -> colors.iconDisabled
    selected -> colors.iconInverse
    else -> colors.iconPrimary
  }

  Row(
    modifier = modifier
      .defaultMinSize(minHeight = effectiveSize.dp)
      .background(containerColor)
      .then(
        when {
          focused && enabled -> Modifier.focusBorder(
            focusColor = colors.focus,
            focusInsetColor = colors.focusInset.takeIf { selected },
          )

          borderColor != Color.Transparent -> Modifier.border(
            width = 1.dp,
            color = borderColor,
          )

          else -> Modifier
        },
      )
      .semantics { this.selected = selected }
      .clickable(
        enabled = enabled,
        interactionSource = interactionSource,
        indication = null,
        role = Role.Checkbox,
        onClick = onClick,
      )
      .padding(horizontal = spacing.spacing04, vertical = spacing.spacing02),
    horizontalArrangement = Arrangement.spacedBy(spacing.spacing02),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    val leadingIcon = when {
      selected && showCheckmark -> Icons.Checkmark
      icon != null -> icon
      else -> null
    }
    if (leadingIcon != null) {
      Icon(
        image = leadingIcon,
        size = IconSize.Small,
        tint = iconTint,
      )
    }

    BasicText(
      text = label,
      style = MehTheme.typography.bodyCompact01.copy(
        color = contentColor,
        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
      ),
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
    )

    if (count != null) {
      BasicText(
        text = count.toString(),
        style = MehTheme.typography.label01.copy(
          color = if (selected && enabled) colors.textInverse.copy(alpha = 0.8f) else colors.textSecondary,
        ),
        maxLines = 1,
      )
    }
  }
}

/**
 * Horizontally scrollable container for a row of [FilterChip] items.
 */
@Composable
fun ChipGroup(
  modifier: Modifier = Modifier,
  horizontalScrollable: Boolean = true,
  content: @Composable RowScope.() -> Unit,
) {
  Row(
    modifier = modifier
      .fillMaxWidth()
      .then(if (horizontalScrollable) Modifier.horizontalScroll(rememberScrollState()) else Modifier),
    horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
    verticalAlignment = Alignment.CenterVertically,
    content = content,
  )
}
