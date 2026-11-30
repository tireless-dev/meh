// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.Colors
import dev.tireless.meh.theme.MehTheme

/**
 * Semantic state of a [TimelineEntry] node.
 */
enum class TimelineStatus {
  Completed,
  Current,
  Warning,
  Error,
  Pending,
}

/**
 * Data model for a single chronological event in a [Timeline].
 */
@Immutable
data class TimelineEntry(
  val title: String,
  val timestamp: String? = null,
  val description: String? = null,
  val status: TimelineStatus = TimelineStatus.Completed,
)

private val TimelineNodeSize = 10.dp
private val TimelineRailColumnWidth = 20.dp

/**
 * Carbon-styled vertical mobile timeline for deployment histories, order tracking, and audit
 * feeds, using sharp `0.dp` status nodes and `1.dp` hairline connectors.
 */
@Composable
fun Timeline(
  entries: List<TimelineEntry>,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier.fillMaxWidth()) {
    entries.forEachIndexed { index, entry ->
      TimelineItem(
        entry = entry,
        isLast = index == entries.lastIndex,
      )
    }
  }
}

/**
 * Individual row in a [Timeline], usable directly when custom [trailingContent] is needed.
 */
@Composable
fun TimelineItem(
  entry: TimelineEntry,
  isLast: Boolean,
  modifier: Modifier = Modifier,
  trailingContent: (@Composable () -> Unit)? = null,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography
  val nodeColor = resolveTimelineNodeColor(entry.status, colors)

  Row(
    modifier = modifier
      .fillMaxWidth()
      .height(IntrinsicSize.Min),
    horizontalArrangement = Arrangement.spacedBy(spacing.spacing04),
  ) {
    Column(
      modifier = Modifier
        .width(TimelineRailColumnWidth)
        .fillMaxHeight(),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Box(
        modifier = Modifier
          .padding(top = 4.dp)
          .size(TimelineNodeSize)
          .then(
            if (entry.status == TimelineStatus.Pending) {
              Modifier
                .background(colors.background)
                .border(width = 2.dp, color = nodeColor)
            } else {
              Modifier.background(nodeColor)
            },
          ),
      )

      if (!isLast) {
        Box(
          modifier = Modifier
            .weight(1f)
            .width(1.dp)
            .padding(top = spacing.spacing02)
            .background(colors.borderSubtle01),
        )
      }
    }

    Column(
      modifier = Modifier
        .weight(1f)
        .padding(bottom = if (isLast) 0.dp else spacing.spacing05),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing01),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        BasicText(
          text = entry.title,
          style = typography.bodyCompact01.copy(
            color = if (entry.status == TimelineStatus.Pending) colors.textSecondary else colors.textPrimary,
            fontWeight = if (entry.status == TimelineStatus.Current) FontWeight.SemiBold else FontWeight.Medium,
          ),
          modifier = Modifier.weight(1f),
        )

        if (!entry.timestamp.isNullOrBlank()) {
          BasicText(
            text = entry.timestamp,
            style = typography.label01.copy(color = colors.textHelper),
            maxLines = 1,
          )
        }
      }

      if (!entry.description.isNullOrBlank()) {
        BasicText(
          text = entry.description,
          style = typography.label01.copy(color = colors.textSecondary),
        )
      }

      if (trailingContent != null) {
        Box(modifier = Modifier.padding(top = spacing.spacing02)) {
          trailingContent()
        }
      }
    }
  }
}

private fun resolveTimelineNodeColor(
  status: TimelineStatus,
  colors: Colors,
): Color = when (status) {
  TimelineStatus.Completed -> colors.supportSuccess
  TimelineStatus.Current -> colors.borderInteractive
  TimelineStatus.Warning -> colors.supportWarning
  TimelineStatus.Error -> colors.supportError
  TimelineStatus.Pending -> colors.borderStrong01
}
