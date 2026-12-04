// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.MehTheme
import kotlin.math.roundToInt

/**
 * Diameter presets for [CircularProgress].
 */
enum class CircularProgressSize(
  val diameter: Dp,
  val defaultStrokeWidth: Dp,
) {
  Small(40.dp, 4.dp),
  Medium(64.dp, 6.dp),
  Large(96.dp, 8.dp),
}

/**
 * Semantic status color for [CircularProgress].
 */
enum class CircularProgressStatus {
  Active,
  Success,
  Warning,
  Error,
}

/**
 * Carbon-styled determinate circular progress gauge with centered percentage or custom readout
 * and optional [label] and [caption].
 */
@Composable
fun CircularProgress(
  progress: Float,
  modifier: Modifier = Modifier,
  size: CircularProgressSize = CircularProgressSize.Medium,
  status: CircularProgressStatus = CircularProgressStatus.Active,
  label: String? = null,
  valueText: String? = null,
  caption: String? = null,
  showValue: Boolean = true,
  strokeWidth: Dp = size.defaultStrokeWidth,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography
  val clamped = progress.coerceIn(0f, 1f)
  val percent = (clamped * 100f).roundToInt()
  val resolvedValueText = valueText ?: "$percent%"

  val indicatorColor = when (status) {
    CircularProgressStatus.Active -> colors.borderInteractive
    CircularProgressStatus.Success -> colors.supportSuccess
    CircularProgressStatus.Warning -> colors.supportWarning
    CircularProgressStatus.Error -> colors.supportError
  }
  val trackColor = colors.borderSubtle01
  val valueStyle = when (size) {
    CircularProgressSize.Small -> typography.label01
    CircularProgressSize.Medium -> typography.bodyCompact01
    CircularProgressSize.Large -> typography.heading03
  }

  Column(
    modifier = modifier.semantics(mergeDescendants = true) {
      progressBarRangeInfo = ProgressBarRangeInfo(clamped, 0f..1f)
      contentDescription = buildString {
        if (!label.isNullOrBlank()) append("$label, ")
        append(resolvedValueText)
      }
    },
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(spacing.spacing02),
  ) {
    Box(
      modifier = Modifier.size(size.diameter),
      contentAlignment = Alignment.Center,
    ) {
      Canvas(modifier = Modifier.size(size.diameter)) {
        val strokePx = strokeWidth.toPx()
        val inset = strokePx / 2f
        val arcSize = Size(
          width = (this.size.width - strokePx).coerceAtLeast(0f),
          height = (this.size.height - strokePx).coerceAtLeast(0f),
        )
        val topLeft = Offset(inset, inset)

        drawArc(
          color = trackColor,
          startAngle = -90f,
          sweepAngle = 360f,
          useCenter = false,
          topLeft = topLeft,
          size = arcSize,
          style = Stroke(width = strokePx, cap = StrokeCap.Butt),
        )
        if (clamped > 0f) {
          drawArc(
            color = indicatorColor,
            startAngle = -90f,
            sweepAngle = 360f * clamped,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = strokePx, cap = StrokeCap.Butt),
          )
        }
      }

      if (showValue) {
        BasicText(
          text = resolvedValueText,
          style = valueStyle.copy(
            color = colors.textPrimary,
            fontWeight = FontWeight.SemiBold,
          ),
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }
    }

    if (!label.isNullOrBlank()) {
      BasicText(
        text = label,
        style = typography.label01.copy(
          color = colors.textPrimary,
          fontWeight = FontWeight.SemiBold,
        ),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
    }

    if (!caption.isNullOrBlank()) {
      BasicText(
        text = caption,
        style = typography.label01.copy(color = colors.textHelper),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
    }
  }
}
