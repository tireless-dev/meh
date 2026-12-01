// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.Icons
import dev.tireless.meh.theme.MehTheme

/**
 * Single color option inside a [ColorSwatchPicker].
 */
@Immutable
data class ColorSwatch(
  val id: String,
  val color: Color,
  val label: String,
  val enabled: Boolean = true,
)

/**
 * Curated Carbon Design System v11 color swatch palette for [ColorSwatchPicker].
 */
object ColorSwatchDefaults {
  val CarbonPalette: List<ColorSwatch> = listOf(
    ColorSwatch(id = "blue-60", color = Color(0xFF0F62FE), label = "Blue 60"),
    ColorSwatch(id = "cyan-50", color = Color(0xFF1192E8), label = "Cyan 50"),
    ColorSwatch(id = "teal-50", color = Color(0xFF009D9A), label = "Teal 50"),
    ColorSwatch(id = "green-50", color = Color(0xFF24A148), label = "Green 50"),
    ColorSwatch(id = "purple-60", color = Color(0xFF8A3FFC), label = "Purple 60"),
    ColorSwatch(id = "magenta-50", color = Color(0xFFEE5396), label = "Magenta 50"),
    ColorSwatch(id = "red-60", color = Color(0xFFDA1E28), label = "Red 60"),
    ColorSwatch(id = "orange-40", color = Color(0xFFFF832B), label = "Orange 40"),
    ColorSwatch(id = "yellow-30", color = Color(0xFFF1C21B), label = "Yellow 30"),
    ColorSwatch(id = "gray-70", color = Color(0xFF525252), label = "Gray 70"),
  )
}

/**
 * Carbon-styled sharp `0.dp` color swatch grid for picking label, tag, category, or theme colors.
 */
@Composable
fun ColorSwatchPicker(
  swatches: List<ColorSwatch>,
  selectedId: String,
  onSelect: (ColorSwatch) -> Unit,
  modifier: Modifier = Modifier,
  label: String? = null,
  columns: Int = 5,
  swatchSize: Dp = 40.dp,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography
  val safeColumns = columns.coerceAtLeast(1)
  val selectedSwatch = swatches.firstOrNull { it.id == selectedId }
  val rows = swatches.chunked(safeColumns)

  Column(
    modifier = modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(spacing.spacing03),
  ) {
    if (!label.isNullOrBlank() || selectedSwatch != null) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        BasicText(
          text = label.orEmpty(),
          style = typography.label01.copy(color = colors.textSecondary),
          maxLines = 1,
        )
        if (selectedSwatch != null) {
          BasicText(
            text = selectedSwatch.label,
            style = typography.label01.copy(
              color = colors.textPrimary,
              fontWeight = FontWeight.SemiBold,
            ),
            maxLines = 1,
          )
        }
      }
    }

    Column(verticalArrangement = Arrangement.spacedBy(spacing.spacing03)) {
      rows.forEach { rowItems ->
        Row(
          horizontalArrangement = Arrangement.spacedBy(spacing.spacing03),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          rowItems.forEach { swatch ->
            val isSelected = swatch.id == selectedId
            val interactionSource = remember(swatch.id) { MutableInteractionSource() }
            val isFocused by interactionSource.collectIsFocusedAsState()
            val checkTint = if (swatch.color.luminance() > 0.5f) Color(0xFF161616) else Color.White

            Box(
              modifier = Modifier
                .size(swatchSize)
                .then(
                  when {
                    isSelected ->
                      Modifier
                        .border(width = 2.dp, color = colors.focus)
                        .padding(3.dp)

                    isFocused && swatch.enabled -> Modifier.focusBorder(
                      focusColor = colors.focus,
                      focusInsetColor = colors.focusInset,
                    )

                    else -> Modifier.border(width = 1.dp, color = colors.borderSubtle01)
                  },
                )
                .background(if (swatch.enabled) swatch.color else swatch.color.copy(alpha = 0.35f))
                .semantics {
                  this.selected = isSelected
                  contentDescription = swatch.label
                }
                .clickable(
                  enabled = swatch.enabled,
                  role = Role.RadioButton,
                  interactionSource = interactionSource,
                  indication = null,
                  onClick = { onSelect(swatch) },
                ),
              contentAlignment = Alignment.Center,
            ) {
              if (isSelected) {
                Icon(
                  image = Icons.Checkmark,
                  size = IconSize.Small,
                  tint = checkTint,
                )
              }
            }
          }
          repeat(safeColumns - rowItems.size) {
            Spacer(modifier = Modifier.size(swatchSize))
          }
        }
      }
    }
  }
}
