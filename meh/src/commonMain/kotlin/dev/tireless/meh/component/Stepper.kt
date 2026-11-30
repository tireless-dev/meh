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
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.Icons
import dev.tireless.meh.theme.MehTheme
import dev.tireless.meh.theme.dp

/**
 * Compact inline Carbon quantity stepper (`− N +`) with sharp `0.dp` geometry for mobile carts,
 * filters, and [ListItem] trailing slots.
 */
@Composable
fun Stepper(
  value: Int,
  onValueChange: (Int) -> Unit,
  modifier: Modifier = Modifier,
  min: Int = 0,
  max: Int = Int.MAX_VALUE,
  step: Int = 1,
  enabled: Boolean = true,
  size: ControlSize = ControlSize.Small,
  decrementContentDescription: String = "Decrease value",
  incrementContentDescription: String = "Increase value",
) {
  val colors = MehTheme.colors
  val effectiveSize = when (size) {
    ControlSize.Small, ControlSize.Medium -> size
    else -> ControlSize.Small
  }
  val buttonDim = effectiveSize.dp
  val safeStep = step.coerceAtLeast(1)
  val canDecrement = enabled && value > min
  val canIncrement = enabled && value < max

  Row(
    modifier = modifier
      .height(buttonDim)
      .background(colors.field01)
      .border(
        width = 1.dp,
        color = if (enabled) colors.borderStrong01 else colors.borderDisabled,
      ),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    StepperButton(
      icon = Icons.Subtract,
      contentDescription = decrementContentDescription,
      enabled = canDecrement,
      dimension = buttonDim,
      onClick = { onValueChange((value - safeStep).coerceAtLeast(min)) },
    )

    Box(
      modifier = Modifier
        .width(1.dp)
        .height(buttonDim)
        .background(if (enabled) colors.borderSubtle01 else colors.borderDisabled),
    )

    Box(
      modifier = Modifier
        .defaultMinSize(minWidth = 40.dp)
        .padding(horizontal = MehTheme.spacing.spacing03),
      contentAlignment = Alignment.Center,
    ) {
      BasicText(
        text = value.toString(),
        style = MehTheme.typography.bodyCompact01.copy(
          color = if (enabled) colors.textPrimary else colors.textDisabled,
          fontWeight = FontWeight.SemiBold,
          textAlign = TextAlign.Center,
        ),
        maxLines = 1,
      )
    }

    Box(
      modifier = Modifier
        .width(1.dp)
        .height(buttonDim)
        .background(if (enabled) colors.borderSubtle01 else colors.borderDisabled),
    )

    StepperButton(
      icon = Icons.Add,
      contentDescription = incrementContentDescription,
      enabled = canIncrement,
      dimension = buttonDim,
      onClick = { onValueChange((value + safeStep).coerceAtMost(max)) },
    )
  }
}

@Composable
private fun StepperButton(
  icon: ImageVector,
  contentDescription: String,
  enabled: Boolean,
  dimension: Dp,
  onClick: () -> Unit,
) {
  val colors = MehTheme.colors
  val interactionSource = remember { MutableInteractionSource() }
  val hovered by interactionSource.collectIsHoveredAsState()
  val pressed by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()

  val backgroundColor = when {
    !enabled -> Color.Transparent
    pressed -> colors.layerActive01
    hovered -> colors.fieldHover01
    else -> Color.Transparent
  }

  Box(
    modifier = Modifier
      .size(dimension)
      .background(backgroundColor)
      .then(
        if (focused && enabled) {
          Modifier.focusBorder(
            focusColor = colors.focus,
            focusInsetColor = null,
          )
        } else {
          Modifier
        },
      )
      .semantics { this.contentDescription = contentDescription }
      .clickable(
        enabled = enabled,
        interactionSource = interactionSource,
        indication = null,
        role = Role.Button,
        onClick = onClick,
      ),
    contentAlignment = Alignment.Center,
  ) {
    Icon(
      image = icon,
      size = IconSize.Small,
      tint = if (enabled) colors.iconPrimary else colors.iconDisabled,
    )
  }
}
