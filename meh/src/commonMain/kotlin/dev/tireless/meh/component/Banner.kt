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
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.Colors
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.Icons
import dev.tireless.meh.theme.MehTheme

/**
 * Semantic tone for a full-width mobile [Banner].
 */
enum class BannerKind {
  Info,
  Success,
  Warning,
  Error,
  Inverse,
}

private val BannerMinHeight = 44.dp
private val BannerAccentWidth = 3.dp

/**
 * Carbon-styled flush top-of-screen mobile status banner (e.g., offline mode, update available,
 * or system maintenance) designed to sit directly beneath a [TopAppBar].
 */
@Composable
fun Banner(
  message: String,
  modifier: Modifier = Modifier,
  kind: BannerKind = BannerKind.Info,
  icon: ImageVector? = null,
  actionLabel: String? = null,
  onActionClick: (() -> Unit)? = null,
  onDismiss: (() -> Unit)? = null,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val palette = resolveBannerColors(kind = kind, colors = colors)
  val resolvedIcon = icon ?: resolveBannerIcon(kind)

  Row(
    modifier = modifier
      .fillMaxWidth()
      .defaultMinSize(minHeight = BannerMinHeight)
      .background(palette.container)
      .drawBehind {
        drawRect(
          color = palette.accent,
          topLeft = Offset.Zero,
          size = Size(BannerAccentWidth.toPx(), size.height),
        )
        val borderStroke = 1.dp.toPx()
        drawLine(
          color = palette.border,
          start = Offset(0f, size.height - borderStroke / 2f),
          end = Offset(size.width, size.height - borderStroke / 2f),
          strokeWidth = borderStroke,
        )
      }
      .semantics { liveRegion = LiveRegionMode.Polite }
      .padding(
        start = spacing.spacing05,
        end = if (onDismiss != null) spacing.spacing02 else spacing.spacing04,
        top = spacing.spacing02,
        bottom = spacing.spacing02,
      ),
    horizontalArrangement = Arrangement.spacedBy(spacing.spacing03),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Icon(
      image = resolvedIcon,
      size = IconSize.Small,
      tint = palette.icon,
    )

    BasicText(
      text = message,
      style = MehTheme.typography.bodyCompact01.copy(color = palette.text),
      maxLines = 2,
      overflow = TextOverflow.Ellipsis,
      modifier = Modifier
        .weight(1f)
        .padding(vertical = spacing.spacing01),
    )

    if (!actionLabel.isNullOrBlank() && onActionClick != null) {
      BannerActionButton(
        label = actionLabel,
        palette = palette,
        onClick = onActionClick,
      )
    }

    if (onDismiss != null) {
      BannerDismissButton(
        palette = palette,
        onClick = onDismiss,
      )
    }
  }
}

@Composable
private fun BannerActionButton(
  label: String,
  palette: BannerColors,
  onClick: () -> Unit,
) {
  val interactionSource = remember { MutableInteractionSource() }
  val hovered by interactionSource.collectIsHoveredAsState()
  val pressed by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()

  val backgroundColor = when {
    pressed || hovered -> palette.actionHover
    else -> Color.Transparent
  }

  Box(
    modifier = Modifier
      .defaultMinSize(minHeight = 32.dp)
      .background(backgroundColor)
      .then(
        if (focused) {
          Modifier.focusBorder(
            focusColor = palette.focus,
            focusInsetColor = null,
          )
        } else {
          Modifier
        },
      )
      .clickable(
        interactionSource = interactionSource,
        indication = null,
        role = Role.Button,
        onClick = onClick,
      )
      .padding(horizontal = MehTheme.spacing.spacing03, vertical = MehTheme.spacing.spacing01),
    contentAlignment = Alignment.Center,
  ) {
    BasicText(
      text = label,
      style = MehTheme.typography.bodyCompact01.copy(
        color = palette.action,
        fontWeight = FontWeight.SemiBold,
      ),
      maxLines = 1,
    )
  }
}

@Composable
private fun BannerDismissButton(
  palette: BannerColors,
  onClick: () -> Unit,
) {
  val interactionSource = remember { MutableInteractionSource() }
  val hovered by interactionSource.collectIsHoveredAsState()
  val focused by interactionSource.collectIsFocusedAsState()

  Box(
    modifier = Modifier
      .size(32.dp)
      .background(if (hovered) palette.actionHover else Color.Transparent)
      .then(
        if (focused) {
          Modifier.focusBorder(
            focusColor = palette.focus,
            focusInsetColor = null,
          )
        } else {
          Modifier
        },
      )
      .semantics { contentDescription = "Dismiss banner" }
      .clickable(
        interactionSource = interactionSource,
        indication = null,
        role = Role.Button,
        onClick = onClick,
      ),
    contentAlignment = Alignment.Center,
  ) {
    Icon(
      image = Icons.Close,
      size = IconSize.Small,
      tint = palette.dismissIcon,
    )
  }
}

@Immutable
private data class BannerColors(
  val container: Color,
  val accent: Color,
  val border: Color,
  val icon: Color,
  val text: Color,
  val action: Color,
  val actionHover: Color,
  val dismissIcon: Color,
  val focus: Color,
)

private fun resolveBannerIcon(kind: BannerKind): ImageVector = when (kind) {
  BannerKind.Info, BannerKind.Inverse -> Icons.InformationFilled
  BannerKind.Success -> Icons.CheckmarkFilled
  BannerKind.Warning -> Icons.WarningFilled
  BannerKind.Error -> Icons.ErrorFilled
}

private fun resolveBannerColors(
  kind: BannerKind,
  colors: Colors,
): BannerColors = when (kind) {
  BannerKind.Info -> BannerColors(
    container = colors.layer01,
    accent = colors.supportInfo,
    border = colors.borderSubtle01,
    icon = colors.supportInfo,
    text = colors.textPrimary,
    action = colors.linkPrimary,
    actionHover = colors.layerHover01,
    dismissIcon = colors.iconPrimary,
    focus = colors.focus,
  )

  BannerKind.Success -> BannerColors(
    container = colors.layer01,
    accent = colors.supportSuccess,
    border = colors.borderSubtle01,
    icon = colors.supportSuccess,
    text = colors.textPrimary,
    action = colors.linkPrimary,
    actionHover = colors.layerHover01,
    dismissIcon = colors.iconPrimary,
    focus = colors.focus,
  )

  BannerKind.Warning -> BannerColors(
    container = colors.layer01,
    accent = colors.supportWarning,
    border = colors.borderSubtle01,
    icon = colors.supportWarning,
    text = colors.textPrimary,
    action = colors.linkPrimary,
    actionHover = colors.layerHover01,
    dismissIcon = colors.iconPrimary,
    focus = colors.focus,
  )

  BannerKind.Error -> BannerColors(
    container = colors.layer01,
    accent = colors.supportError,
    border = colors.borderSubtle01,
    icon = colors.supportError,
    text = colors.textPrimary,
    action = colors.linkPrimary,
    actionHover = colors.layerHover01,
    dismissIcon = colors.iconPrimary,
    focus = colors.focus,
  )

  BannerKind.Inverse -> BannerColors(
    container = colors.backgroundInverse,
    accent = colors.supportInfoInverse,
    border = colors.backgroundInverseHover,
    icon = colors.supportInfoInverse,
    text = colors.textInverse,
    action = colors.linkInverse,
    actionHover = colors.backgroundInverseHover,
    dismissIcon = colors.iconInverse,
    focus = colors.focusInverse,
  )
}
