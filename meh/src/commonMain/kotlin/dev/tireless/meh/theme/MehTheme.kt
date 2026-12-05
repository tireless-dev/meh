// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.font.FontFamily
import dev.tireless.meh.theme.Typography as MehTypography

enum class Tone {
  Productive,
  Expressive,
}

/**
 * The four official Carbon Design System v11 themes: two light ([White], [Gray10]) and two dark
 * ([Gray90], [Gray100]).
 */
enum class CarbonTheme(
  val colors: Colors,
  val isDark: Boolean,
) {
  White(whiteColors, isDark = false),
  Gray10(gray10Colors, isDark = false),
  Gray90(gray90Colors, isDark = true),
  Gray100(gray100Colors, isDark = true),
}

object MehTheme {
  val colors: Colors
    @Composable @ReadOnlyComposable
    get() = LocalColors.current

  val spacing: Spacing
    @Composable @ReadOnlyComposable
    get() = LocalSpacing.current

  val sizes: Size
    @Composable @ReadOnlyComposable
    get() = LocalSizes.current

  val fontFamily: FontFamily
    @Composable @ReadOnlyComposable
    get() = LocalFontFamily.current

  val typography: MehTypography
    @Composable @ReadOnlyComposable
    get() = MehTypography

  val icons: CoreIconPack
    @Composable @ReadOnlyComposable
    get() = LocalIcons.current

  val tone: Tone
    @Composable @ReadOnlyComposable
    get() = LocalTone.current

  val motion: MehMotion
    @Composable @ReadOnlyComposable
    get() = MehMotion
}

internal val LocalColors = staticCompositionLocalOf { whiteColors }
internal val LocalSpacing = staticCompositionLocalOf { Spacing }
internal val LocalSizes = staticCompositionLocalOf { Size }
internal val LocalFontFamily = staticCompositionLocalOf<FontFamily> { FontFamily.Default }
internal val LocalIcons = staticCompositionLocalOf<CoreIconPack> { Icons }
internal val LocalTone = staticCompositionLocalOf { Tone.Productive }

@Composable
fun MehTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  colors: Colors = if (darkTheme) gray90Colors else whiteColors,
  spacing: Spacing = Spacing,
  sizes: Size = Size,
  fontFamily: FontFamily = FontFamily.Default,
  icons: CoreIconPack = Icons,
  tone: Tone = Tone.Productive,
  content: @Composable () -> Unit,
) {
  CompositionLocalProvider(
    LocalColors provides colors,
    LocalSpacing provides spacing,
    LocalSizes provides sizes,
    LocalFontFamily provides fontFamily,
    LocalIcons provides icons,
    LocalTone provides tone,
    content = content,
  )
}

/**
 * Applies one of the four official Carbon Design System v11 [CarbonTheme] presets ([CarbonTheme.White],
 * [CarbonTheme.Gray10], [CarbonTheme.Gray90], or [CarbonTheme.Gray100]).
 */
@Composable
fun MehTheme(
  theme: CarbonTheme,
  spacing: Spacing = Spacing,
  sizes: Size = Size,
  fontFamily: FontFamily = FontFamily.Default,
  icons: CoreIconPack = Icons,
  tone: Tone = Tone.Productive,
  content: @Composable () -> Unit,
) {
  MehTheme(
    darkTheme = theme.isDark,
    colors = theme.colors,
    spacing = spacing,
    sizes = sizes,
    fontFamily = fontFamily,
    icons = icons,
    tone = tone,
    content = content,
  )
}
