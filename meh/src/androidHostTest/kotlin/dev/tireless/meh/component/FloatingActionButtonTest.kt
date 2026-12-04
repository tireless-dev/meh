// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.layout.Column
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
class FloatingActionButtonTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun floatingActionButtonHandlesClickDisabledAndCollapsedExtended() {
    var primaryClicks = 0
    var disabledClicks = 0
    var extendedClicks = 0
    var collapsedClicks = 0

    composeTestRule.setContent {
      MehTheme {
        Column {
          FloatingActionButton(
            icon = MehTheme.icons.Add,
            contentDescription = "Create record",
            onClick = { primaryClicks++ },
          )
          FloatingActionButton(
            icon = MehTheme.icons.Add,
            contentDescription = "Disabled action",
            enabled = false,
            kind = FabKind.Tertiary,
            onClick = { disabledClicks++ },
          )
          ExtendedFloatingActionButton(
            text = "Compose",
            icon = MehTheme.icons.Add,
            kind = FabKind.Secondary,
            onClick = { extendedClicks++ },
          )
          ExtendedFloatingActionButton(
            text = "Collapsed action",
            icon = MehTheme.icons.Filter,
            expanded = false,
            kind = FabKind.Danger,
            onClick = { collapsedClicks++ },
          )
        }
      }
    }

    composeTestRule.onNodeWithContentDescription("Create record").performClick()
    composeTestRule.onNodeWithContentDescription("Disabled action").performClick()
    composeTestRule.onNodeWithText("Compose").performClick()
    composeTestRule.onNodeWithContentDescription("Collapsed action").performClick()

    assertEquals(1, primaryClicks)
    assertEquals(0, disabledClicks)
    assertEquals(1, extendedClicks)
    assertEquals(1, collapsedClicks)
  }
}
