// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import dev.tireless.meh.component.CalendarStrip
import dev.tireless.meh.component.CalendarStripDay
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun CalendarStripPreview() {
  PreviewTheme {
    val spacing = MehTheme.spacing
    val days = listOf(
      CalendarStripDay(id = "mon", dayOfWeek = "Mon", dayOfMonth = "24", hasEvent = true),
      CalendarStripDay(id = "tue", dayOfWeek = "Tue", dayOfMonth = "25", isToday = true, hasEvent = true),
      CalendarStripDay(id = "wed", dayOfWeek = "Wed", dayOfMonth = "26"),
      CalendarStripDay(id = "thu", dayOfWeek = "Thu", dayOfMonth = "27", hasEvent = true),
      CalendarStripDay(id = "fri", dayOfWeek = "Fri", dayOfMonth = "28"),
      CalendarStripDay(id = "sat", dayOfWeek = "Sat", dayOfMonth = "29", enabled = false),
      CalendarStripDay(id = "sun", dayOfWeek = "Sun", dayOfMonth = "30", enabled = false),
    )

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing05),
    ) {
      CalendarStrip(
        days = days,
        selectedDayId = "thu",
        onDaySelect = {},
        monthLabel = "November 2026",
        onPreviousClick = {},
        onNextClick = {},
      )
      CalendarStrip(
        days = days,
        selectedDayId = "tue",
        onDaySelect = {},
      )
    }
  }
}
