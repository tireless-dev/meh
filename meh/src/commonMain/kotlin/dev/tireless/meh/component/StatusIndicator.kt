// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.Icons
import dev.tireless.meh.theme.MehTheme

/**
 * Semantic status variants for [StatusIndicator].
 */
enum class StatusIndicatorKind {
  Active,
  Info,
  Warning,
  Error,
  Paused,
  Offline,
}

/**
 * Size presets for [StatusIndicator].
 */
enum class StatusIndicatorSize(
  val dotSize: Dp,
) {
  Small(8.dp),
  Medium(10.dp),
}

/**
 * Carbon-styled status indicator pairing a semantic dot or status icon with a concise [label]
 * and optional [subtext] for service health, jobs, and device connectivity.
 */
@Composable
fun StatusIndicator(
  label: String,
  kind: StatusIndicatorKind,
  modifier: Modifier = Modifier,
  size: StatusIndicatorSize = StatusIndicatorSize.Medium,
  showIcon: Boolean = false,
  subtext: String? = null,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography

  val indicatorColor = when (kind) {
    StatusIndicatorKind.Active -> colors.supportSuccess
    StatusIndicatorKind.Info -> colors.supportInfo
    StatusIndicatorKind.Warning -> colors.supportWarning
    StatusIndicatorKind.Error -> colors.supportError
    StatusIndicatorKind.Paused -> colors.textSecondary
    StatusIndicatorKind.Offline -> colors.iconDisabled
  }

  val labelStyle = when (size) {
    StatusIndicatorSize.Small -> typography.label01
    StatusIndicatorSize.Medium -> typography.bodyCompact01
  }

  Row(
    modifier = modifier.semantics(mergeDescendants = true) {
      contentDescription = "$label, ${kind.name}"
    },
    horizontalArrangement = Arrangement.spacedBy(spacing.spacing02),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    if (showIcon) {
      val icon = when (kind) {
        StatusIndicatorKind.Active -> Icons.CheckmarkFilled
        StatusIndicatorKind.Info -> Icons.InformationFilled
        StatusIndicatorKind.Warning -> Icons.WarningFilled
        StatusIndicatorKind.Error -> Icons.ErrorFilled
        StatusIndicatorKind.Paused -> Icons.Incomplete
        StatusIndicatorKind.Offline -> Icons.CircleDash
      }
      Icon(
        image = icon,
        size = IconSize.Small,
        tint = indicatorColor,
      )
    } else {
      Box(
        modifier = Modifier
          .size(size.dotSize)
          .clip(CircleShape)
          .background(indicatorColor),
      )
    }

    Column(verticalArrangement = Arrangement.spacedBy(spacing.spacing01)) {
      BasicText(
        text = label,
        style = labelStyle.copy(
          color = if (kind == StatusIndicatorKind.Offline) colors.textSecondary else colors.textPrimary,
        ),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
      if (!subtext.isNullOrBlank()) {
        BasicText(
          text = subtext,
          style = typography.label01.copy(color = colors.textHelper),
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }
    }
  }
}
