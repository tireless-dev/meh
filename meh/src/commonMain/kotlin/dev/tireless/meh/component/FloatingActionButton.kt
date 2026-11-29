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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.Colors
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.MehTheme

/**
 * Visual hierarchy for a Carbon-styled [FloatingActionButton] or [ExtendedFloatingActionButton].
 */
enum class FabKind {
  Primary,
  Secondary,
  Tertiary,
  Danger,
}

/**
 * Size presets for a Carbon-styled [FloatingActionButton].
 */
enum class FabSize(
  val dimension: Dp,
  val iconSize: IconSize,
) {
  Small(dimension = 40.dp, iconSize = IconSize.Small),
  Medium(dimension = 48.dp, iconSize = IconSize.Expressive),
  Large(dimension = 56.dp, iconSize = IconSize.Medium),
}

private val FabElevation = 4.dp

/**
 * Carbon-styled mobile Floating Action Button with sharp `0.dp` geometry, Carbon button tokens,
 * and focus ring support.
 */
@Composable
fun FloatingActionButton(
  icon: ImageVector,
  contentDescription: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  enabled: Boolean = true,
  kind: FabKind = FabKind.Primary,
  size: FabSize = FabSize.Medium,
  interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
  val active by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()
  val hovered by interactionSource.collectIsHoveredAsState()

  val colors = MehTheme.colors
  val fabColors = resolveFabColors(
    kind = kind,
    colors = colors,
    enabled = enabled,
    hovered = hovered,
    active = active,
    focused = focused,
  )

  Box(
    modifier = modifier
      .then(
        if (enabled) {
          Modifier.shadow(
            elevation = FabElevation,
            shape = RectangleShape,
            ambientColor = colors.shadow,
            spotColor = colors.shadow,
          )
        } else {
          Modifier
        },
      )
      .size(size.dimension)
      .background(fabColors.container)
      .then(
        when {
          focused && enabled -> Modifier.focusBorder(
            focusColor = colors.focus,
            focusInsetColor = colors.focusInset,
          )

          fabColors.border != Color.Transparent -> Modifier.border(
            width = 1.dp,
            color = fabColors.border,
          )

          else -> Modifier
        },
      )
      .semantics { this.contentDescription = contentDescription }
      .clickable(
        enabled = enabled,
        onClick = onClick,
        role = Role.Button,
        interactionSource = interactionSource,
        indication = null,
      ),
    contentAlignment = Alignment.Center,
  ) {
    Icon(
      image = icon,
      size = size.iconSize,
      tint = fabColors.icon,
    )
  }
}

/**
 * Carbon-styled extended Floating Action Button displaying both a text label and an icon.
 * When [expanded] is `false`, collapses into an icon-only [FloatingActionButton].
 */
@Composable
fun ExtendedFloatingActionButton(
  text: String,
  icon: ImageVector,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  enabled: Boolean = true,
  kind: FabKind = FabKind.Primary,
  size: FabSize = FabSize.Medium,
  expanded: Boolean = true,
  interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
  if (!expanded) {
    FloatingActionButton(
      icon = icon,
      contentDescription = text,
      onClick = onClick,
      modifier = modifier,
      enabled = enabled,
      kind = kind,
      size = size,
      interactionSource = interactionSource,
    )
    return
  }

  val active by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()
  val hovered by interactionSource.collectIsHoveredAsState()

  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val fabColors = resolveFabColors(
    kind = kind,
    colors = colors,
    enabled = enabled,
    hovered = hovered,
    active = active,
    focused = focused,
  )

  Row(
    modifier = modifier
      .then(
        if (enabled) {
          Modifier.shadow(
            elevation = FabElevation,
            shape = RectangleShape,
            ambientColor = colors.shadow,
            spotColor = colors.shadow,
          )
        } else {
          Modifier
        },
      )
      .defaultMinSize(minHeight = size.dimension)
      .background(fabColors.container)
      .then(
        when {
          focused && enabled -> Modifier.focusBorder(
            focusColor = colors.focus,
            focusInsetColor = colors.focusInset,
          )

          fabColors.border != Color.Transparent -> Modifier.border(
            width = 1.dp,
            color = fabColors.border,
          )

          else -> Modifier
        },
      )
      .clickable(
        enabled = enabled,
        onClick = onClick,
        role = Role.Button,
        interactionSource = interactionSource,
        indication = null,
      )
      .padding(horizontal = spacing.spacing05),
    horizontalArrangement = Arrangement.spacedBy(spacing.spacing03),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Icon(
      image = icon,
      size = size.iconSize,
      tint = fabColors.icon,
    )
    BasicText(
      text = text,
      style = MehTheme.typography.bodyCompact01.copy(color = fabColors.label),
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
    )
  }
}

@Immutable
private data class FabColors(
  val container: Color,
  val icon: Color,
  val label: Color,
  val border: Color = Color.Transparent,
)

private fun resolveFabColors(
  kind: FabKind,
  colors: Colors,
  enabled: Boolean,
  hovered: Boolean,
  active: Boolean,
  focused: Boolean,
): FabColors {
  if (!enabled) {
    return when (kind) {
      FabKind.Primary, FabKind.Secondary, FabKind.Danger -> FabColors(
        container = colors.buttonDisabled,
        icon = colors.iconOnColorDisabled,
        label = colors.textOnColorDisabled,
      )

      FabKind.Tertiary -> FabColors(
        container = colors.layer01,
        icon = colors.iconDisabled,
        label = colors.textDisabled,
        border = colors.buttonDisabled,
      )
    }
  }

  return when (kind) {
    FabKind.Primary -> FabColors(
      container = when {
        active -> colors.buttonPrimaryActive
        hovered -> colors.buttonPrimaryHover
        else -> colors.buttonPrimary
      },
      icon = colors.iconOnColor,
      label = colors.textOnColor,
    )

    FabKind.Secondary -> FabColors(
      container = when {
        active -> colors.buttonSecondaryActive
        hovered -> colors.buttonSecondaryHover
        else -> colors.buttonSecondary
      },
      icon = colors.iconOnColor,
      label = colors.textOnColor,
    )

    FabKind.Tertiary -> {
      val filled = hovered || active || focused
      FabColors(
        container = when {
          active -> colors.buttonTertiaryActive
          hovered -> colors.buttonTertiaryHover
          focused -> colors.buttonTertiary
          else -> colors.layer01
        },
        icon = if (filled) colors.iconInverse else colors.buttonTertiary,
        label = if (filled) colors.textInverse else colors.buttonTertiary,
        border = if (filled) Color.Transparent else colors.buttonTertiary,
      )
    }

    FabKind.Danger -> FabColors(
      container = when {
        active -> colors.buttonDangerActive
        hovered -> colors.buttonDangerHover
        else -> colors.buttonDangerPrimary
      },
      icon = colors.iconOnColor,
      label = colors.textOnColor,
    )
  }
}
