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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.MehTheme
import dev.tireless.meh.theme.dp

private val DefaultDrawerWidth = 280.dp
private val DrawerIndicatorThickness = 3.dp

/**
 * Carbon-styled theme-aware mobile navigation drawer surface (`$layer-01`, sharp `0.dp` geometry,
 * `1.dp` end hairline, optional header and footer slots, and scrollable destination list).
 */
@Composable
fun NavigationDrawerSurface(
  modifier: Modifier = Modifier,
  width: Dp = DefaultDrawerWidth,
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
      },
  ) {
    if (header != null) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(spacing.spacing05),
        content = header,
      )
      HorizontalDivider(emphasis = DividerEmphasis.Layer)
    }

    Column(
      modifier = Modifier
        .weight(1f)
        .fillMaxWidth()
        .verticalScroll(rememberScrollState())
        .padding(vertical = spacing.spacing03),
      content = content,
    )

    if (footer != null) {
      HorizontalDivider(emphasis = DividerEmphasis.Layer)
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(spacing.spacing04),
        content = footer,
      )
    }
  }
}

/**
 * Modal Carbon-styled mobile navigation drawer overlaying [content] with a dimmed `$overlay`
 * scrim when [open] is `true`.
 */
@Composable
fun ModalNavigationDrawer(
  open: Boolean,
  onDismissRequest: () -> Unit,
  drawerContent: @Composable () -> Unit,
  modifier: Modifier = Modifier,
  dismissOnScrimClick: Boolean = true,
  content: @Composable () -> Unit,
) {
  Box(modifier = modifier.fillMaxSize()) {
    content()

    if (open) {
      Box(
        modifier = Modifier
          .fillMaxSize()
          .background(MehTheme.colors.overlay)
          .then(
            if (dismissOnScrimClick) {
              Modifier
                .semantics { contentDescription = "Close navigation drawer" }
                .clickable(
                  interactionSource = remember { MutableInteractionSource() },
                  indication = null,
                  role = Role.Button,
                  onClick = onDismissRequest,
                )
            } else {
              Modifier
            },
          ),
      )

      Box(
        modifier = Modifier
          .align(Alignment.CenterStart)
          .fillMaxHeight(),
      ) {
        drawerContent()
      }
    }
  }
}

/**
 * Touch-friendly `48.dp` destination row for [NavigationDrawerSurface] with Carbon's `3.dp` start
 * `borderInteractive` active indicator bar.
 */
@Composable
fun NavigationDrawerItem(
  label: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  icon: ImageVector? = null,
  selected: Boolean = false,
  enabled: Boolean = true,
  badge: (@Composable () -> Unit)? = null,
  interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
  val hovered by interactionSource.collectIsHoveredAsState()
  val pressed by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()

  val colors = MehTheme.colors
  val spacing = MehTheme.spacing

  val containerColor = when {
    !enabled -> Color.Transparent
    selected && hovered -> colors.layerSelectedHover01
    selected -> colors.layerSelected01
    pressed -> colors.layerActive01
    hovered -> colors.layerHover01
    else -> Color.Transparent
  }

  val textColor = when {
    !enabled -> colors.textDisabled
    selected -> colors.textPrimary
    else -> colors.textSecondary
  }

  val iconTint = when {
    !enabled -> colors.iconDisabled
    selected -> colors.iconPrimary
    else -> colors.iconSecondary
  }

  Row(
    modifier = modifier
      .fillMaxWidth()
      .height(ControlSize.Large.dp)
      .background(containerColor)
      .drawBehind {
        if (selected) {
          drawRect(
            color = if (enabled) colors.borderInteractive else colors.borderDisabled,
            topLeft = Offset.Zero,
            size = Size(DrawerIndicatorThickness.toPx(), size.height),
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
      .semantics { this.selected = selected }
      .clickable(
        enabled = enabled,
        interactionSource = interactionSource,
        indication = null,
        role = Role.Tab,
        onClick = onClick,
      )
      .padding(horizontal = spacing.spacing05),
    horizontalArrangement = Arrangement.spacedBy(spacing.spacing04),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    if (icon != null) {
      Icon(
        image = icon,
        size = IconSize.Expressive,
        tint = iconTint,
      )
    }

    BasicText(
      text = label,
      style = MehTheme.typography.bodyCompact01.copy(
        color = textColor,
        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
      ),
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
      modifier = Modifier.weight(1f),
    )

    if (badge != null) {
      badge()
    }
  }
}

/**
 * Compact uppercase section heading inside a [NavigationDrawerSurface].
 */
@Composable
fun NavigationDrawerSectionHeader(
  title: String,
  modifier: Modifier = Modifier,
) {
  BasicText(
    text = title,
    style = MehTheme.typography.label01.copy(
      color = MehTheme.colors.textHelper,
      fontWeight = FontWeight.SemiBold,
    ),
    maxLines = 1,
    overflow = TextOverflow.Ellipsis,
    modifier = modifier
      .fillMaxWidth()
      .semantics { heading() }
      .padding(
        start = MehTheme.spacing.spacing05,
        end = MehTheme.spacing.spacing05,
        top = MehTheme.spacing.spacing04,
        bottom = MehTheme.spacing.spacing02,
      ),
  )
}
