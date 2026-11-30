// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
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
class SnackbarTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun snackbarHostShowsMessagePerformsActionAndDismisses() {
    var result: SnackbarResult? = null

    composeTestRule.setContent {
      MehTheme {
        val hostState = remember { SnackbarHostState() }
        LaunchedEffect(Unit) {
          result = hostState.showSnackbar(
            message = "Cluster archived",
            actionLabel = "Undo",
            withDismissAction = true,
            duration = SnackbarDuration.Indefinite,
          )
        }
        SnackbarHost(hostState = hostState)
      }
    }

    composeTestRule.onNodeWithText("Cluster archived").assertIsDisplayed()
    composeTestRule.onNodeWithText("Undo").performClick()
    composeTestRule.waitForIdle()
    assertEquals(SnackbarResult.ActionPerformed, result)
    composeTestRule.onNodeWithText("Cluster archived").assertDoesNotExist()
  }

  @Test
  fun snackbarHostDismissButtonReturnsDismissed() {
    var result: SnackbarResult? = null

    composeTestRule.setContent {
      MehTheme {
        val hostState = remember { SnackbarHostState() }
        LaunchedEffect(Unit) {
          result = hostState.showSnackbar(
            message = "Offline mode",
            withDismissAction = true,
            duration = SnackbarDuration.Indefinite,
          )
        }
        SnackbarHost(hostState = hostState)
      }
    }

    composeTestRule.onNodeWithContentDescription("Dismiss snackbar").performClick()
    composeTestRule.waitForIdle()
    assertEquals(SnackbarResult.Dismissed, result)
  }
}
