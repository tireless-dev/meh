// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.theme

import androidx.compose.ui.test.junit4.v2.createComposeRule
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class CarbonThemeTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun lightThemesInvertBackgroundAndLayer01() {
    assertFalse(CarbonTheme.White.isDark)
    assertFalse(CarbonTheme.Gray10.isDark)

    assertEquals(white, whiteColors.background)
    assertEquals(gray10, whiteColors.layer01)
    assertEquals(gray10, whiteColors.field01)

    assertEquals(gray10, gray10Colors.background)
    assertEquals(white, gray10Colors.layer01)
    assertEquals(white, gray10Colors.field01)
    assertEquals(gray10, gray10Colors.layer02)
    assertEquals(gray20, gray10Colors.borderSubtle01)
    assertEquals(gray30, gray10Colors.borderSubtle00)
  }

  @Test
  fun darkThemesShiftSurfaceRampOneStep() {
    assertTrue(CarbonTheme.Gray90.isDark)
    assertTrue(CarbonTheme.Gray100.isDark)

    assertEquals(gray90, gray90Colors.background)
    assertEquals(gray80, gray90Colors.layer01)
    assertEquals(gray70, gray90Colors.layer02)

    assertEquals(gray100, gray100Colors.background)
    assertEquals(gray90, gray100Colors.layer01)
    assertEquals(gray80, gray100Colors.layer02)
    assertEquals(gray70, gray100Colors.layer03)
    assertEquals(gray90, gray100Colors.field01)
    assertEquals(gray70, gray100Colors.borderSubtle01)
    assertEquals(gray80, gray100Colors.skeletonElement)
  }

  @Test
  fun mehThemeOverloadProvidesSelectedCarbonThemeColors() {
    var observedBackground = black
    var observedLayer01 = black

    composeTestRule.setContent {
      MehTheme(theme = CarbonTheme.Gray100) {
        observedBackground = MehTheme.colors.background
        observedLayer01 = MehTheme.colors.layer01
      }
    }

    assertEquals(gray100, observedBackground)
    assertEquals(gray90, observedLayer01)
  }
}
