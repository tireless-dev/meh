// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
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
class RatingTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun ratingUpdatesSelectedScoreAndLabel() {
    var selectedScore = 2

    composeTestRule.setContent {
      MehTheme {
        var score by remember { mutableIntStateOf(2) }
        Rating(
          value = score,
          onValueChange = {
            score = it
            selectedScore = it
          },
          maxRating = 5,
          showValueLabel = true,
        )
      }
    }

    composeTestRule.onNodeWithText("2 / 5").assertIsDisplayed()
    composeTestRule.onNodeWithContentDescription("Rate 4 of 5").performClick()
    assertEquals(4, selectedScore)
    composeTestRule.onNodeWithText("4 / 5").assertIsDisplayed()
  }
}
