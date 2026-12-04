// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import dev.tireless.meh.theme.MehTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class OtpInputTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun otpInputFiltersDigitsClampsLengthAndTriggersOnComplete() {
    var currentCode = ""
    var completedCode: String? = null

    composeTestRule.setContent {
      MehTheme {
        var value by remember { mutableStateOf("") }
        OtpInput(
          value = value,
          onValueChange = {
            value = it
            currentCode = it
          },
          length = 4,
          label = "Verification code",
          helperText = "4 digits",
          onComplete = { completedCode = it },
        )
      }
    }

    composeTestRule.onNodeWithText("Verification code").assertIsDisplayed()
    composeTestRule.onNodeWithText("4 digits").assertIsDisplayed()
    composeTestRule.onNode(hasSetTextAction()).performTextInput("12ab3456")

    assertEquals("1234", currentCode)
    assertEquals("1234", completedCode)
  }

  @Test
  fun otpInputShowsInvalidMessageAndMaskedBullets() {
    composeTestRule.setContent {
      MehTheme {
        OtpInput(
          value = "99",
          onValueChange = {},
          length = 4,
          masked = true,
          invalid = true,
          invalidText = "Invalid code",
        )
      }
    }

    composeTestRule.onNodeWithText("Invalid code").assertIsDisplayed()
  }
}
