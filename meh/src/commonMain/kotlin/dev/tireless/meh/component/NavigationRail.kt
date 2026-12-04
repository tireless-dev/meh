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
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.MehTheme

private val NavigationRailWidth = 72.dp
private val NavigationRailItemHeight = 56.dp
private val RailIndicatorThickness = 3.dp

/**
 * Carbon-styled adaptive vertical Navigation Rail (`72.dp` width, `$layer-01`, `1.dp` end
 * hairline, sharp `0.dp` geometry) for tablets, foldables, and landscape mobile layouts.
 *
 * Populate with [NavigationRailItem] children.
 */
@Composable
fun NavigationRail(
  modifier: Modifier = Modifier,
  width: Dp = NavigationRailWidth,
  header: (@Composable ColumnScope.() -> Unit)? = null,
  footer: (@Composable ColumnScope.() -> Unit)? = null,
  content: @Composable ColumnScope.() -> Unit,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing

  Column(
    modifier = modifier
      .width(width)
      .fillMaxHeight()
      .background(colors.layer01)
      .drawBehind {
        val stroke = 1.dp.toPx()
        drawLine(
          color = colors.borderSubtle01,
          start = Offset(size.width - stroke / 2f, 0f),
          end = Offset(size.width - stroke / 2f, size.height),
          strokeWidth = stroke,
        )
      }
      .padding(vertical = spacing.spacing03),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    if (header != null) {
      Column(
        modifier = Modifier.padding(bottom = spacing.spacing04),
        horizontalAlignment = Alignment.CenterHorizontally,
        content = header,
      )
    }

    Column(
      modifier = Modifier.fillMaxWidth(),
      horizontalAlignment = Alignment.CenterHorizontally,
      content = content,
    )

    if (footer != null) {
      Spacer(modifier = Modifier.weight(1f))
      Column(
        modifier = Modifier.padding(top = spacing.spacing04),
        horizontalAlignment = Alignment.CenterHorizontally,
        content = footer,
      )
    }
  }
}

/**
 * Destination button inside a [NavigationRail].
 *
 * Active items display Carbon's `3.dp` start `borderInteractive` indicator bar and selected
 * `$layer-selected-01` surface.
 */
@Composable
fun NavigationRailItem(
  label: String,
  icon: ImageVector,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  selectedIcon: ImageVector = icon,
  enabled: Boolean = true,
  alwaysShowLabel: Boolean = true,
  badge: (@Composable () -> Unit)? = null,
  interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
  val active by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()
  val hovered by interactionSource.collectIsHoveredAsState()

  val colors = MehTheme.colors
  val spacing = MehTheme.spacing

  val containerColor = when {
    !enabled -> Color.Transparent
    selected && hovered -> colors.layerSelectedHover01
    selected -> colors.layerSelected01
    active -> colors.layerActive01
    hovered -> colors.layerHover01
    else -> Color.Transparent
  }

  val iconTint = when {
    !enabled -> colors.iconDisabled
    selected -> colors.iconPrimary
    else -> colors.iconSecondary
  }

  val labelColor = when {
    !enabled -> colors.textDisabled
    selected -> colors.textPrimary
    else -> colors.textSecondary
  }

  val showLabel = alwaysShowLabel || selected

  Box(
    modifier = modifier
      .fillMaxWidth()
      .height(NavigationRailItemHeight)
      .background(containerColor)
      .drawBehind {
        if (selected) {
          drawRect(
            color = if (enabled) colors.borderInteractive else colors.borderDisabled,
            topLeft = Offset.Zero,
            size = Size(RailIndicatorThickness.toPx(), size.height),
          )
        }
      }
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
      .semantics {
        this.selected = selected
        if (!showLabel) {
          this.contentDescription = label
        }
      }
      .clickable(
        enabled = enabled,
        onClick = onClick,
        role = Role.Tab,
        interactionSource = interactionSource,
        indication = null,
      )
      .padding(horizontal = spacing.spacing02),
    contentAlignment = Alignment.Center,
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(spacing.spacing01),
    ) {
      val activeIcon = if (selected) selectedIcon else icon
      if (badge != null) {
        BadgedBox(badge = badge) {
          Icon(
            image = activeIcon,
            size = IconSize.Expressive,
            tint = iconTint,
          )
        }
      } else {
        Icon(
          image = activeIcon,
          size = IconSize.Expressive,
          tint = iconTint,
        )
      }

      if (showLabel) {
        BasicText(
          text = label,
          style = MehTheme.typography.label01.copy(
            color = labelColor,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
          ),
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }
    }
  }
}
