// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.MehTheme

/**
 * Visual presentation style for [PageIndicator].
 */
enum class PageIndicatorStyle {
  /** Sharp `0.dp` Carbon horizontal bars with an expanded active segment. */
  Bars,

  /** Compact circular dots. */
  Dots,

  /** Compact numeric `"current / total"` counter badge. */
  Counter,
}

private val ActiveBarWidth = 24.dp
private val InactiveBarWidth = 8.dp
private val BarHeight = 4.dp
private val DotSize = 6.dp
private val ActiveDotSize = 8.dp

/**
 * Carbon-styled mobile page indicator for carousels, onboarding flows, and `HorizontalPager`.
 */
@Composable
fun PageIndicator(
  pageCount: Int,
  currentPage: Int,
  modifier: Modifier = Modifier,
  style: PageIndicatorStyle = PageIndicatorStyle.Bars,
  onPageClick: ((Int) -> Unit)? = null,
) {
  if (pageCount <= 0) return

  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val safePage = currentPage.coerceIn(0, pageCount - 1)

  if (style == PageIndicatorStyle.Counter) {
    Box(
      modifier = modifier
        .background(colors.layer01)
        .border(width = 1.dp, color = colors.borderSubtle01)
        .semantics { contentDescription = "Page ${safePage + 1} of $pageCount" }
        .padding(horizontal = spacing.spacing03, vertical = spacing.spacing02),
      contentAlignment = Alignment.Center,
    ) {
      BasicText(
        text = "${safePage + 1} / $pageCount",
        style = MehTheme.typography.label01.copy(
          color = colors.textPrimary,
          fontWeight = FontWeight.SemiBold,
        ),
        maxLines = 1,
      )
    }
    return
  }

  Row(
    modifier = modifier.semantics {
      contentDescription = "Page ${safePage + 1} of $pageCount"
    },
    horizontalArrangement = Arrangement.spacedBy(spacing.spacing02),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    repeat(pageCount) { index ->
      val isSelected = index == safePage
      val indicatorColor = if (isSelected) colors.borderInteractive else colors.borderSubtle01
      val shape = if (style == PageIndicatorStyle.Dots) CircleShape else RectangleShape
      val width = when (style) {
        PageIndicatorStyle.Bars -> if (isSelected) ActiveBarWidth else InactiveBarWidth
        PageIndicatorStyle.Dots -> if (isSelected) ActiveDotSize else DotSize
        PageIndicatorStyle.Counter -> DotSize
      }
      val height = when (style) {
        PageIndicatorStyle.Bars -> BarHeight
        PageIndicatorStyle.Dots -> if (isSelected) ActiveDotSize else DotSize
        PageIndicatorStyle.Counter -> DotSize
      }

      Box(
        modifier = Modifier
          .size(width = width, height = height)
          .clip(shape)
          .background(indicatorColor)
          .then(
            if (onPageClick != null) {
              Modifier
                .semantics {
                  this.selected = isSelected
                  this.contentDescription = "Page ${index + 1}"
                }
                .clickable(
                  interactionSource = remember { MutableInteractionSource() },
                  indication = null,
                  role = Role.Tab,
                  onClick = { onPageClick(index) },
                )
            } else {
              Modifier
            },
          ),
      )
    }
  }
}
