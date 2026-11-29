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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.Colors
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.MehTheme
import dev.tireless.meh.theme.gray100
import dev.tireless.meh.theme.gray30
import dev.tireless.meh.theme.gray50
import dev.tireless.meh.theme.gray80
import dev.tireless.meh.theme.gray80Hover
import dev.tireless.meh.theme.gray90
import dev.tireless.meh.theme.gray90Hover
import dev.tireless.meh.theme.white

/**
 * Surface treatment for a mobile [TopAppBar].
 */
enum class TopAppBarSurface {
  /** Uses `colors.background` with `colors.borderSubtle00`. */
  Background,

  /** Uses `colors.layer01` with `colors.borderSubtle01`. */
  Layer,

  /** Fixed Carbon shell dark bar (`gray100`) with light text and icons. */
  Inverse,
}

/**
 * Receiver scope for trailing actions inside a [TopAppBar], propagating its [surface] styling.
 */
interface TopAppBarScope : RowScope {
  val surface: TopAppBarSurface
}

private class TopAppBarScopeImpl(
  rowScope: RowScope,
  override val surface: TopAppBarSurface,
) : TopAppBarScope,
  RowScope by rowScope

private val TopAppBarHeight = 56.dp
private val TopAppBarActionSize = 48.dp

/**
 * Carbon-styled mobile Top App Bar (`56.dp` height, sharp `0.dp` geometry, `1.dp` bottom divider).
 *
 * Unlike Carbon's web UI Shell [Header], [TopAppBar] follows the active [MehTheme] surface by
 * default and supports standard mobile back/close navigation, optional subtitle, centered or
 * start-aligned title, and trailing [TopAppBarAction] items.
 */
@Composable
fun TopAppBar(
  title: String,
  modifier: Modifier = Modifier,
  subtitle: String? = null,
  navigationIcon: ImageVector? = null,
  navigationContentDescription: String? = null,
  onNavigationClick: (() -> Unit)? = null,
  centerTitle: Boolean = false,
  surface: TopAppBarSurface = TopAppBarSurface.Background,
  actions: @Composable TopAppBarScope.() -> Unit = {},
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography
  val barColors = resolveTopAppBarColors(surface = surface, colors = colors)
  val hasNavigation = navigationIcon != null && onNavigationClick != null

  Box(
    modifier = modifier
      .fillMaxWidth()
      .height(TopAppBarHeight)
      .background(barColors.container)
      .drawBehind {
        val stroke = 1.dp.toPx()
        drawLine(
          color = barColors.border,
          start = Offset(0f, size.height - stroke / 2f),
          end = Offset(size.width, size.height - stroke / 2f),
          strokeWidth = stroke,
        )
      }
      .padding(horizontal = spacing.spacing02),
  ) {
    if (hasNavigation) {
      Box(modifier = Modifier.align(Alignment.CenterStart)) {
        TopAppBarActionButton(
          icon = navigationIcon,
          contentDescription = navigationContentDescription ?: "Navigate up",
          onClick = onNavigationClick,
          surface = surface,
        )
      }
    }

    val titleModifier = if (centerTitle) {
      Modifier
        .align(Alignment.Center)
        .padding(horizontal = TopAppBarActionSize + spacing.spacing03)
    } else {
      Modifier
        .align(Alignment.CenterStart)
        .padding(
          start = if (hasNavigation) TopAppBarActionSize + spacing.spacing02 else spacing.spacing04,
          end = TopAppBarActionSize + spacing.spacing03,
        )
    }

    Column(
      modifier = titleModifier,
      horizontalAlignment = if (centerTitle) Alignment.CenterHorizontally else Alignment.Start,
      verticalArrangement = Arrangement.Center,
    ) {
      BasicText(
        text = title,
        style = typography.headingCompact02.copy(color = barColors.title),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier.semantics { heading() },
      )
      if (!subtitle.isNullOrBlank()) {
        BasicText(
          text = subtitle,
          style = typography.label01.copy(color = barColors.subtitle),
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }
    }

    Row(
      modifier = Modifier
        .align(Alignment.CenterEnd)
        .fillMaxHeight(),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      TopAppBarScopeImpl(this, surface).actions()
    }
  }
}

/**
 * Icon action button sized to a `48.dp × 48.dp` Carbon touch target for use inside [TopAppBar].
 */
@Composable
fun TopAppBarScope.TopAppBarAction(
  icon: ImageVector,
  contentDescription: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  enabled: Boolean = true,
  selected: Boolean = false,
  badge: (@Composable () -> Unit)? = null,
  interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
  TopAppBarActionButton(
    icon = icon,
    contentDescription = contentDescription,
    onClick = onClick,
    surface = surface,
    modifier = modifier,
    enabled = enabled,
    selected = selected,
    badge = badge,
    interactionSource = interactionSource,
  )
}

@Composable
private fun TopAppBarActionButton(
  icon: ImageVector,
  contentDescription: String,
  onClick: () -> Unit,
  surface: TopAppBarSurface,
  modifier: Modifier = Modifier,
  enabled: Boolean = true,
  selected: Boolean = false,
  badge: (@Composable () -> Unit)? = null,
  interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
  val active by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()
  val hovered by interactionSource.collectIsHoveredAsState()

  val colors = MehTheme.colors
  val isInverse = surface == TopAppBarSurface.Inverse

  val containerColor = when {
    !enabled -> Color.Transparent
    isInverse && active -> gray80
    isInverse && hovered -> gray90Hover
    isInverse && selected -> gray90
    !isInverse && active -> colors.backgroundActive
    !isInverse && hovered -> colors.backgroundHover
    !isInverse && selected -> colors.backgroundSelected
    else -> Color.Transparent
  }

  val iconTint = when {
    !enabled -> if (isInverse) gray50 else colors.iconDisabled
    isInverse -> white
    else -> colors.iconPrimary
  }

  val focusColor = if (isInverse) white else colors.focus

  Box(
    modifier = modifier
      .size(TopAppBarActionSize)
      .background(containerColor)
      .then(
        if (focused && enabled) {
          Modifier.focusBorder(
            focusColor = focusColor,
            focusInsetColor = null,
          )
        } else {
          Modifier
        },
      )
      .semantics {
        this.contentDescription = contentDescription
        if (selected) {
          this.selected = true
        }
      }
      .clickable(
        enabled = enabled,
        onClick = onClick,
        role = Role.Button,
        interactionSource = interactionSource,
        indication = null,
      ),
    contentAlignment = Alignment.Center,
  ) {
    if (badge != null) {
      BadgedBox(badge = badge) {
        Icon(
          image = icon,
          size = IconSize.Expressive,
          tint = iconTint,
        )
      }
    } else {
      Icon(
        image = icon,
        size = IconSize.Expressive,
        tint = iconTint,
      )
    }
  }
}

@Immutable
private data class TopAppBarColors(
  val container: Color,
  val border: Color,
  val title: Color,
  val subtitle: Color,
)

private fun resolveTopAppBarColors(
  surface: TopAppBarSurface,
  colors: Colors,
): TopAppBarColors = when (surface) {
  TopAppBarSurface.Background -> TopAppBarColors(
    container = colors.background,
    border = colors.borderSubtle00,
    title = colors.textPrimary,
    subtitle = colors.textSecondary,
  )

  TopAppBarSurface.Layer -> TopAppBarColors(
    container = colors.layer01,
    border = colors.borderSubtle01,
    title = colors.textPrimary,
    subtitle = colors.textSecondary,
  )

  TopAppBarSurface.Inverse -> TopAppBarColors(
    container = gray100,
    border = gray80Hover,
    title = white,
    subtitle = gray30,
  )
}
