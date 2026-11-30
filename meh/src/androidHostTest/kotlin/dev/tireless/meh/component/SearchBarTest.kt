// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import dev.tireless.meh.theme.MehTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class SearchBarTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun searchBarHandlesBackClearAndSuggestions() {
    var backClicked = false
    var pickedSuggestion: String? = null
    var latestQuery = "us-east"

    composeTestRule.setContent {
      MehTheme {
        var query by remember { mutableStateOf("us-east") }
        SearchBar(
          query = query,
          onQueryChange = {
            query = it
            latestQuery = it
          },
          onBackClick = { backClicked = true },
          suggestions = listOf("us-east-1", "us-east-2"),
          onSuggestionClick = { pickedSuggestion = it },
        )
      }
    }

    composeTestRule.onNodeWithText("us-east-1").assertIsDisplayed()
    composeTestRule.onNodeWithText("us-east-1").performClick()
    assertEquals("us-east-1", pickedSuggestion)

    composeTestRule.onNodeWithContentDescription("Clear search").performClick()
    assertEquals("", latestQuery)

    composeTestRule.onNodeWithContentDescription("Back").performClick()
    assertTrue(backClicked)
  }
}
