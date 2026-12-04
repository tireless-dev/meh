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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.Colors
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.Icons
import dev.tireless.meh.theme.MehTheme

/**
 * Visual surface tone for [ContextualActionBar].
 */
enum class ContextualActionBarSurface {
  /** Carbon brand primary surface (`buttonPrimary`, matching Carbon DataTable batch actions). */
  Brand,

  /** High-contrast inverse surface (`backgroundInverse`). */
  Inverse,
}

/**
 * Receiver scope for batch action buttons inside [ContextualActionBar].
 */
interface ContextualActionBarScope : RowScope {
  val surface: ContextualActionBarSurface
}

private class ContextualActionBarScopeImpl(
  rowScope: RowScope,
  override val surface: ContextualActionBarSurface,
) : ContextualActionBarScope,
  RowScope by rowScope

private val ContextualBarHeight = 56.dp
private val ContextualBarActionSize = 48.dp

/**
 * Carbon-styled mobile contextual selection bar (`56.dp` height, sharp `0.dp` geometry) that
 * temporarily replaces [TopAppBar] during list multi-selection, displaying the selection count,
 * a clear/close button, and batch [ContextualActionBarAction] items.
 */
@Composable
fun ContextualActionBar(
  selectedCount: Int,
  onClearSelection: () -> Unit,
  modifier: Modifier = Modifier,
  title: String = "$selectedCount selected",
  clearContentDescription: String = "Clear selection",
  surface: ContextualActionBarSurface = ContextualActionBarSurface.Brand,
  actions: @Composable ContextualActionBarScope.() -> Unit = {},
) {
  val spacing = MehTheme.spacing
  val palette = resolveContextualBarColors(surface = surface, colors = MehTheme.colors)

  Row(
    modifier = modifier
      .fillMaxWidth()
      .height(ContextualBarHeight)
      .background(palette.container)
      .padding(horizontal = spacing.spacing02),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    ContextualBarIconButton(
      icon = Icons.Close,
      contentDescription = clearContentDescription,
      palette = palette,
      onClick = onClearSelection,
    )

    BasicText(
      text = title,
      style = MehTheme.typography.headingCompact02.copy(color = palette.content),
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
      modifier = Modifier
        .weight(1f)
        .padding(horizontal = spacing.spacing02),
    )

    Row(
      modifier = Modifier.fillMaxHeight(),
      horizontalArrangement = Arrangement.End,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      ContextualActionBarScopeImpl(this, surface).actions()
    }
  }
}

/**
 * `48.dp × 48.dp` touch-target batch action button for use inside [ContextualActionBar].
 */
@Composable
fun ContextualActionBarScope.ContextualActionBarAction(
  icon: ImageVector,
  contentDescription: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  enabled: Boolean = true,
) {
  val palette = resolveContextualBarColors(surface = surface, colors = MehTheme.colors)
  ContextualBarIconButton(
    icon = icon,
    contentDescription = contentDescription,
    palette = palette,
    enabled = enabled,
    modifier = modifier,
    onClick = onClick,
  )
}

@Composable
private fun ContextualBarIconButton(
  icon: ImageVector,
  contentDescription: String,
  palette: ContextualBarColors,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  enabled: Boolean = true,
) {
  val interactionSource = remember { MutableInteractionSource() }
  val hovered by interactionSource.collectIsHoveredAsState()
  val pressed by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()

  val containerColor = when {
    !enabled -> Color.Transparent
    pressed -> palette.active
    hovered -> palette.hover
    else -> Color.Transparent
  }

  val iconTint = if (enabled) palette.content else palette.disabledContent

  Box(
    modifier = modifier
      .size(ContextualBarActionSize)
      .background(containerColor)
      .then(
        if (focused && enabled) {
          Modifier.focusBorder(
            focusColor = palette.focus,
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
      size = IconSize.Expressive,
      tint = iconTint,
    )
  }
}

@Immutable
private data class ContextualBarColors(
  val container: Color,
  val hover: Color,
  val active: Color,
  val content: Color,
  val disabledContent: Color,
  val focus: Color,
)

private fun resolveContextualBarColors(
  surface: ContextualActionBarSurface,
  colors: Colors,
): ContextualBarColors = when (surface) {
  ContextualActionBarSurface.Brand -> ContextualBarColors(
    container = colors.buttonPrimary,
    hover = colors.buttonPrimaryHover,
    active = colors.buttonPrimaryActive,
    content = colors.textOnColor,
    disabledContent = colors.textOnColorDisabled,
    focus = colors.focusInset,
  )

  ContextualActionBarSurface.Inverse -> ContextualBarColors(
    container = colors.backgroundInverse,
    hover = colors.backgroundInverseHover,
    active = colors.backgroundInverseHover,
    content = colors.textInverse,
    disabledContent = colors.textOnColorDisabled,
    focus = colors.focusInverse,
  )
}
