// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import dev.tireless.meh.theme.MehTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class CalendarStripTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  private val sampleDays = listOf(
    CalendarStripDay(id = "mon", dayOfWeek = "Mon", dayOfMonth = "24", hasEvent = true),
    CalendarStripDay(id = "tue", dayOfWeek = "Tue", dayOfMonth = "25", isToday = true),
    CalendarStripDay(id = "wed", dayOfWeek = "Wed", dayOfMonth = "26"),
    CalendarStripDay(id = "sat", dayOfWeek = "Sat", dayOfMonth = "29", enabled = false),
  )

  @Test
  fun selectsEnabledDayAndIgnoresDisabledDay() {
    var selected by mutableStateOf("mon")
    var prevClicks = 0
    var nextClicks = 0

    composeTestRule.setContent {
      MehTheme {
        CalendarStrip(
          days = sampleDays,
          selectedDayId = selected,
          onDaySelect = { selected = it.id },
          monthLabel = "November 2026",
          onPreviousClick = { prevClicks++ },
          onNextClick = { nextClicks++ },
        )
      }
    }

    composeTestRule.onNodeWithText("November 2026").assertIsDisplayed()
    composeTestRule.onNodeWithContentDescription("Mon 24").assertIsSelected()

    composeTestRule.onNodeWithContentDescription("Wed 26").performClick()
    assertEquals("wed", selected)

    composeTestRule.onNodeWithContentDescription("Sat 29").performClick()
    assertEquals("wed", selected)

    composeTestRule.onNodeWithContentDescription("Previous week").performClick()
    composeTestRule.onNodeWithContentDescription("Next week").performClick()
    assertEquals(1, prevClicks)
    assertEquals(1, nextClicks)
  }
}
