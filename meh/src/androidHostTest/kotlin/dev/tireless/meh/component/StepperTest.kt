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
class StepperTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun stepperIncrementsDecrementsAndClampsBounds() {
    var latestValue = 1

    composeTestRule.setContent {
      MehTheme {
        var value by remember { mutableIntStateOf(1) }
        Stepper(
          value = value,
          min = 1,
          max = 2,
          onValueChange = {
            value = it
            latestValue = it
          },
        )
      }
    }

    composeTestRule.onNodeWithText("1").assertIsDisplayed()
    composeTestRule.onNodeWithContentDescription("Decrease value").performClick()
    assertEquals(1, latestValue)

    composeTestRule.onNodeWithContentDescription("Increase value").performClick()
    assertEquals(2, latestValue)
    composeTestRule.onNodeWithContentDescription("Increase value").performClick()
    assertEquals(2, latestValue)

    composeTestRule.onNodeWithContentDescription("Decrease value").performClick()
    assertEquals(1, latestValue)
  }
}
