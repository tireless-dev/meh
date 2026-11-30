// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.ColorPair
import dev.tireless.meh.theme.Colors
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.MehTheme

/**
 * Size presets for a Carbon-styled [Avatar].
 */
enum class AvatarSize(
  val dimension: Dp,
  val iconSize: IconSize,
) {
  Small(dimension = 24.dp, iconSize = IconSize.Small),
  Medium(dimension = 32.dp, iconSize = IconSize.Small),
  Large(dimension = 40.dp, iconSize = IconSize.Expressive),
  XLarge(dimension = 48.dp, iconSize = IconSize.Medium),
}

/**
 * Semantic color palette for [Avatar], backed by Carbon's accessible tag color pairs.
 */
enum class AvatarColor {
  Gray,
  Blue,
  Green,
  Purple,
  Teal,
  Cyan,
  Magenta,
  Red,
}

/**
 * Circular Carbon-styled user or entity [Avatar] displaying [initials], an [icon] fallback, or
 * custom [content], with an optional bottom-end status [badge].
 */
@Composable
fun Avatar(
  modifier: Modifier = Modifier,
  initials: String? = null,
  icon: ImageVector? = null,
  size: AvatarSize = AvatarSize.Medium,
  color: AvatarColor = AvatarColor.Blue,
  contentDescription: String? = null,
  badge: (@Composable () -> Unit)? = null,
  content: (@Composable BoxScope.() -> Unit)? = null,
) {
  val palette = resolveAvatarPalette(color = color, colors = MehTheme.colors)
  val typography = MehTheme.typography
  val textStyle = when (size) {
    AvatarSize.Small, AvatarSize.Medium -> typography.label01.copy(
      color = palette.text,
      fontWeight = FontWeight.SemiBold,
    )

    AvatarSize.Large, AvatarSize.XLarge -> typography.headingCompact01.copy(
      color = palette.text,
    )
  }

  val semanticsModifier = if (contentDescription != null) {
    Modifier.semantics { this.contentDescription = contentDescription }
  } else {
    Modifier
  }

  Box(
    modifier = modifier.then(semanticsModifier),
    contentAlignment = Alignment.Center,
  ) {
    Box(
      modifier = Modifier
        .size(size.dimension)
        .clip(CircleShape)
        .background(palette.background)
        .border(width = 1.dp, color = palette.border, shape = CircleShape),
      contentAlignment = Alignment.Center,
    ) {
      when {
        content != null -> content()

        !initials.isNullOrBlank() -> BasicText(
          text = initials.trim().take(2).uppercase(),
          style = textStyle,
          maxLines = 1,
        )

        else -> Icon(
          image = icon ?: MehTheme.icons.UserAvatar,
          size = size.iconSize,
          tint = palette.text,
        )
      }
    }

    if (badge != null) {
      Box(
        modifier = Modifier
          .align(Alignment.BottomEnd)
          .clip(CircleShape)
          .background(MehTheme.colors.background)
          .border(width = 1.dp, color = MehTheme.colors.background, shape = CircleShape),
      ) {
        badge()
      }
    }
  }
}

private fun resolveAvatarPalette(
  color: AvatarColor,
  colors: Colors,
): ColorPair = when (color) {
  AvatarColor.Gray -> colors.tagGray
  AvatarColor.Blue -> colors.tagBlue
  AvatarColor.Green -> colors.tagGreen
  AvatarColor.Purple -> colors.tagPurple
  AvatarColor.Teal -> colors.tagTeal
  AvatarColor.Cyan -> colors.tagCyan
  AvatarColor.Magenta -> colors.tagMagenta
  AvatarColor.Red -> colors.tagRed
}
