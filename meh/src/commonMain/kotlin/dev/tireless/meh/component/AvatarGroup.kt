// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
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
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.MehTheme

/**
 * Entry rendered inside an [AvatarGroup].
 */
@Immutable
data class AvatarGroupItem(
  val initials: String? = null,
  val icon: ImageVector? = null,
  val color: AvatarColor = AvatarColor.Blue,
  val contentDescription: String? = null,
)

/**
 * Overlapping stack of circular Carbon [Avatar] items with cutout rings and an automatic `"+N"`
 * overflow badge when [items] exceeds [maxVisible].
 */
@Composable
fun AvatarGroup(
  items: List<AvatarGroupItem>,
  modifier: Modifier = Modifier,
  maxVisible: Int = 4,
  size: AvatarSize = AvatarSize.Medium,
  overlap: Dp = 8.dp,
  ringColor: Color = Color.Unspecified,
) {
  if (items.isEmpty()) return

  val colors = MehTheme.colors
  val resolvedRing = if (ringColor.isSpecified) ringColor else colors.background
  val visibleCount = maxVisible.coerceAtLeast(1)
  val visibleItems = items.take(visibleCount)
  val overflowCount = (items.size - visibleItems.size).coerceAtLeast(0)

  Row(
    modifier = modifier,
    horizontalArrangement = Arrangement.spacedBy(-overlap),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    visibleItems.forEach { item ->
      Box(
        modifier = Modifier
          .clip(CircleShape)
          .background(resolvedRing)
          .padding(2.dp),
      ) {
        Avatar(
          initials = item.initials,
          icon = item.icon,
          size = size,
          color = item.color,
          contentDescription = item.contentDescription,
        )
      }
    }

    if (overflowCount > 0) {
      val overflowLabel = "+$overflowCount"
      Box(
        modifier = Modifier
          .clip(CircleShape)
          .background(resolvedRing)
          .padding(2.dp),
      ) {
        Box(
          modifier = Modifier
            .size(size.dimension)
            .clip(CircleShape)
            .background(colors.tagGray.background)
            .border(width = 1.dp, color = colors.tagGray.border, shape = CircleShape)
            .semantics { contentDescription = "$overflowCount more" },
          contentAlignment = Alignment.Center,
        ) {
          BasicText(
            text = overflowLabel,
            style = MehTheme.typography.label01.copy(
              color = colors.tagGray.text,
              fontWeight = FontWeight.SemiBold,
            ),
            maxLines = 1,
          )
        }
      }
    }
  }
}
