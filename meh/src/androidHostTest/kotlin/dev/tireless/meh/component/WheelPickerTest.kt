// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.v2.createComposeRule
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
class WheelPickerTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun wheelPickerSelectsTappedItem() {
    var selected = 1
    val items = listOf("us-east-1", "us-west-2", "eu-central-1", "ap-northeast-1")

    composeTestRule.setContent {
      MehTheme {
        var current by remember { mutableIntStateOf(1) }
        WheelPicker(
          items = items,
          selectedIndex = current,
          onSelectedIndexChange = {
            current = it
            selected = it
          },
          visibleItemCount = 5,
        )
      }
    }

    composeTestRule.onNodeWithText("us-west-2").assertIsSelected()
    composeTestRule.onNodeWithText("eu-central-1").performClick()
    composeTestRule.onNodeWithText("eu-central-1").assertIsSelected()
    assertEquals(2, selected)
  }
}
