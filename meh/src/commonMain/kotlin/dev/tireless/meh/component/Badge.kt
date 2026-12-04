// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.Colors
import dev.tireless.meh.theme.MehTheme
import dev.tireless.meh.theme.gray100

/**
 * Semantic tone for a Carbon-styled [Badge].
 */
enum class BadgeKind {
  Danger,
  Primary,
  Neutral,
  Success,
  Warning,
}

private val BadgeDotSize = 8.dp
private val BadgeMinSize = 16.dp

/**
 * Carbon-styled compact status or counter badge with pill radius (matching Carbon `Tag` and
 * `BadgeIndicator`).
 *
 * - When both [count] and [text] are `null`, renders a compact `8.dp` circular status dot.
 * - When [count] is provided, renders the formatted count (capped at [maxCount], e.g. `99+`).
 *   If `count <= 0` and [showZero] is `false`, nothing is rendered.
 * - When [text] is provided, renders the supplied short label directly.
 */
@Composable
fun Badge(
  modifier: Modifier = Modifier,
  count: Int? = null,
  maxCount: Int = 99,
  showZero: Boolean = false,
  text: String? = null,
  kind: BadgeKind = BadgeKind.Danger,
  contentDescription: String? = null,
) {
  val displayText = when {
    text != null -> text

    count != null -> {
      if (count <= 0 && !showZero) return
      if (count > maxCount) "$maxCount+" else count.toString()
    }

    else -> null
  }

  val badgeColors = resolveBadgeColors(kind = kind, colors = MehTheme.colors)
  val semanticsModifier = if (contentDescription != null) {
    Modifier.semantics { this.contentDescription = contentDescription }
  } else {
    Modifier
  }

  if (displayText == null) {
    Box(
      modifier = modifier
        .size(BadgeDotSize)
        .clip(CircleShape)
        .background(badgeColors.container)
        .then(semanticsModifier),
    )
    return
  }

  Box(
    modifier = modifier
      .defaultMinSize(minWidth = BadgeMinSize, minHeight = BadgeMinSize)
      .clip(CircleShape)
      .background(badgeColors.container)
      .padding(horizontal = MehTheme.spacing.spacing02)
      .then(semanticsModifier),
    contentAlignment = Alignment.Center,
  ) {
    BasicText(
      text = displayText,
      style = MehTheme.typography.label01.copy(
        color = badgeColors.content,
        fontWeight = FontWeight.SemiBold,
        textAlign = TextAlign.Center,
      ),
      maxLines = 1,
    )
  }
}

/**
 * Anchors a [badge] at the top-end corner of [content] (such as an icon or navigation item).
 */
@Composable
fun BadgedBox(
  badge: @Composable () -> Unit,
  modifier: Modifier = Modifier,
  badgeOffsetX: Dp = 8.dp,
  badgeOffsetY: Dp = (-6).dp,
  content: @Composable BoxScope.() -> Unit,
) {
  Box(modifier = modifier) {
    content()
    Box(
      modifier = Modifier
        .align(Alignment.TopEnd)
        .offset(x = badgeOffsetX, y = badgeOffsetY),
    ) {
      badge()
    }
  }
}

@Immutable
private data class BadgeColors(
  val container: Color,
  val content: Color,
)

private fun resolveBadgeColors(
  kind: BadgeKind,
  colors: Colors,
): BadgeColors = when (kind) {
  BadgeKind.Danger -> BadgeColors(
    container = colors.buttonDangerPrimary,
    content = colors.textOnColor,
  )

  BadgeKind.Primary -> BadgeColors(
    container = colors.buttonPrimary,
    content = colors.textOnColor,
  )

  BadgeKind.Neutral -> BadgeColors(
    container = colors.backgroundInverse,
    content = colors.textInverse,
  )

  BadgeKind.Success -> BadgeColors(
    container = colors.tagGreen.background,
    content = colors.tagGreen.text,
  )

  BadgeKind.Warning -> BadgeColors(
    container = colors.supportWarning,
    content = gray100,
  )
}
