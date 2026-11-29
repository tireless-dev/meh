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
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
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
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.MehTheme

private val BottomNavHeight = 56.dp
private val BottomNavIndicatorThickness = 3.dp

/**
 * Carbon-styled mobile Bottom Navigation Bar (`56.dp` height, sharp `0.dp` geometry, `1.dp` top
 * divider) for 3–5 top-level destinations.
 *
 * Populate with [BottomNavigationItem] children.
 */
@Composable
fun BottomNavigation(
  modifier: Modifier = Modifier,
  content: @Composable RowScope.() -> Unit,
) {
  val colors = MehTheme.colors

  Row(
    modifier = modifier
      .fillMaxWidth()
      .height(BottomNavHeight)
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
    content = content,
  )
}

/**
 * Destination tab inside a [BottomNavigation] bar.
 *
 * Active items display Carbon's `3.dp` top `borderInteractive` indicator bar and high-contrast
 * primary icon and label tokens.
 */
@Composable
fun RowScope.BottomNavigationItem(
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

  val indicatorColor = when {
    !selected -> Color.Transparent
    !enabled -> colors.borderDisabled
    else -> colors.borderInteractive
  }

  val showLabel = alwaysShowLabel || selected

  Column(
    modifier = modifier
      .weight(1f)
      .fillMaxHeight()
      .background(containerColor)
      .drawBehind {
        if (indicatorColor != Color.Transparent) {
          drawRect(
            color = indicatorColor,
            topLeft = Offset.Zero,
            size = Size(size.width, BottomNavIndicatorThickness.toPx()),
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
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(spacing.spacing01, Alignment.CenterVertically),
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
