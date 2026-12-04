// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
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
class ColorSwatchPickerTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun selectsSwatchAndUpdatesReadout() {
    var selectedId by mutableStateOf("blue-60")
    val swatches = listOf(
      ColorSwatch(id = "blue-60", color = Color(0xFF0F62FE), label = "Blue 60"),
      ColorSwatch(id = "yellow-30", color = Color(0xFFF1C21B), label = "Yellow 30"),
      ColorSwatch(id = "locked", color = Color(0xFF525252), label = "Locked", enabled = false),
    )

    composeTestRule.setContent {
      MehTheme {
        ColorSwatchPicker(
          swatches = swatches,
          selectedId = selectedId,
          onSelect = { selectedId = it.id },
          label = "Accent",
          columns = 2,
        )
      }
    }

    composeTestRule.onNodeWithText("Accent").assertIsDisplayed()
    composeTestRule.onNodeWithText("Blue 60").assertIsDisplayed()
    composeTestRule.onNodeWithContentDescription("Blue 60").assertIsSelected()

    composeTestRule.onNodeWithContentDescription("Yellow 30").performClick()
    assertEquals("yellow-30", selectedId)
    composeTestRule.onNodeWithText("Yellow 30").assertIsDisplayed()

    composeTestRule.onNodeWithContentDescription("Locked").performClick()
    assertEquals("yellow-30", selectedId)
  }
}
