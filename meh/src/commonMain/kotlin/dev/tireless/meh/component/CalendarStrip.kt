// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.Icons
import dev.tireless.meh.theme.MehTheme

/**
 * Single day cell displayed inside a [CalendarStrip].
 */
@Immutable
data class CalendarStripDay(
  val id: String,
  val dayOfWeek: String,
  val dayOfMonth: String,
  val isToday: Boolean = false,
  val hasEvent: Boolean = false,
  val enabled: Boolean = true,
)

private val CalendarCellMinHeight = 64.dp
private val EventDotSize = 4.dp

/**
 * Carbon-styled horizontal 7-day calendar strip for lightweight date selection in mobile
 * scheduling, booking, and timeline views.
 */
@Composable
fun CalendarStrip(
  days: List<CalendarStripDay>,
  selectedDayId: String,
  onDaySelect: (CalendarStripDay) -> Unit,
  modifier: Modifier = Modifier,
  monthLabel: String? = null,
  onPreviousClick: (() -> Unit)? = null,
  onNextClick: (() -> Unit)? = null,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography

  Column(
    modifier = modifier
      .fillMaxWidth()
      .background(colors.layer01)
      .border(width = 1.dp, color = colors.borderSubtle01),
  ) {
    if (!monthLabel.isNullOrBlank() || onPreviousClick != null || onNextClick != null) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = spacing.spacing04, vertical = spacing.spacing02),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        BasicText(
          text = monthLabel.orEmpty(),
          style = typography.headingCompact01.copy(
            color = colors.textPrimary,
            fontWeight = FontWeight.SemiBold,
          ),
          maxLines = 1,
        )
        if (onPreviousClick != null || onNextClick != null) {
          Row(
            horizontalArrangement = Arrangement.spacedBy(spacing.spacing01),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            if (onPreviousClick != null) {
              IconButton(
                onClick = onPreviousClick,
                icon = Icons.ChevronLeft,
                label = "Previous week",
                kind = ButtonKind.Ghost,
                size = ControlSize.Small,
              )
            }
            if (onNextClick != null) {
              IconButton(
                onClick = onNextClick,
                icon = Icons.ChevronRight,
                label = "Next week",
                kind = ButtonKind.Ghost,
                size = ControlSize.Small,
              )
            }
          }
        }
      }
      HorizontalDivider()
    }

    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(spacing.spacing02),
      horizontalArrangement = Arrangement.spacedBy(spacing.spacing01),
    ) {
      days.forEach { day ->
        val isSelected = day.id == selectedDayId
        val interactionSource = remember(day.id) { MutableInteractionSource() }
        val isFocused by interactionSource.collectIsFocusedAsState()
        val backgroundColor = when {
          isSelected -> colors.interactive
          else -> colors.layer01
        }
        val weekdayColor = when {
          !day.enabled -> colors.textDisabled
          isSelected -> colors.textOnColor
          else -> colors.textSecondary
        }
        val dayNumberColor = when {
          !day.enabled -> colors.textDisabled
          isSelected -> colors.textOnColor
          day.isToday -> colors.linkPrimary
          else -> colors.textPrimary
        }
        val dotColor = when {
          !day.enabled -> colors.iconDisabled
          isSelected -> colors.textOnColor
          else -> colors.borderInteractive
        }

        Column(
          modifier = Modifier
            .weight(1f)
            .defaultMinSize(minHeight = CalendarCellMinHeight)
            .background(backgroundColor)
            .then(
              when {
                isFocused && day.enabled -> Modifier.focusBorder(
                  focusColor = colors.focus,
                  focusInsetColor = colors.focusInset,
                )

                !isSelected && day.isToday -> Modifier.border(width = 1.dp, color = colors.borderInteractive)

                else -> Modifier
              },
            )
            .semantics {
              this.selected = isSelected
              contentDescription = "${day.dayOfWeek} ${day.dayOfMonth}"
            }
            .clickable(
              enabled = day.enabled,
              role = Role.Tab,
              interactionSource = interactionSource,
              indication = null,
              onClick = { onDaySelect(day) },
            )
            .padding(vertical = spacing.spacing02),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.Center,
        ) {
          BasicText(
            text = day.dayOfWeek,
            style = typography.label01.copy(color = weekdayColor),
            maxLines = 1,
          )
          Spacer(modifier = Modifier.height(spacing.spacing01))
          BasicText(
            text = day.dayOfMonth,
            style = typography.bodyCompact02.copy(
              color = dayNumberColor,
              fontWeight = if (isSelected || day.isToday) FontWeight.SemiBold else FontWeight.Normal,
            ),
            maxLines = 1,
          )
          Spacer(modifier = Modifier.height(spacing.spacing01))
          Box(
            modifier = Modifier
              .size(EventDotSize)
              .clip(CircleShape)
              .background(if (day.hasEvent) dotColor else backgroundColor),
          )
        }
      }
    }
  }
}
