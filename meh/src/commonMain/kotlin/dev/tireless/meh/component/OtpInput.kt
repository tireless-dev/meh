// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.Icons
import dev.tireless.meh.theme.MehTheme

private val OtpCellWidth = 44.dp
private val OtpCellHeight = 48.dp

/**
 * Carbon-styled mobile OTP / verification code input displaying [length] discrete sharp `0.dp`
 * Carbon field cells backed by a single [BasicTextField].
 */
@Composable
fun OtpInput(
  value: String,
  onValueChange: (String) -> Unit,
  modifier: Modifier = Modifier,
  length: Int = 6,
  label: String? = null,
  helperText: String? = null,
  invalid: Boolean = false,
  invalidText: String? = null,
  masked: Boolean = false,
  digitsOnly: Boolean = true,
  enabled: Boolean = true,
  onComplete: ((String) -> Unit)? = null,
  interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography
  val isFocused by interactionSource.collectIsFocusedAsState()
  val cellCount = length.coerceIn(1, 8)
  val sanitizedValue = value.take(cellCount)

  Column(
    modifier = modifier,
    verticalArrangement = Arrangement.spacedBy(spacing.spacing02),
  ) {
    if (!label.isNullOrBlank()) {
      BasicText(
        text = label,
        style = typography.label01.copy(
          color = if (enabled) colors.textSecondary else colors.textDisabled,
        ),
      )
    }

    BasicTextField(
      value = sanitizedValue,
      onValueChange = { raw ->
        val filtered = if (digitsOnly) raw.filter { it.isDigit() } else raw
        val clamped = filtered.take(cellCount)
        onValueChange(clamped)
        if (clamped.length == cellCount && clamped != sanitizedValue) {
          onComplete?.invoke(clamped)
        }
      },
      enabled = enabled,
      singleLine = true,
      interactionSource = interactionSource,
      keyboardOptions = KeyboardOptions(
        keyboardType = if (digitsOnly) KeyboardType.NumberPassword else KeyboardType.Text,
      ),
      cursorBrush = SolidColor(colors.interactive),
      decorationBox = {
        Row(
          horizontalArrangement = Arrangement.spacedBy(spacing.spacing03),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          repeat(cellCount) { index ->
            val char = sanitizedValue.getOrNull(index)
            val isActiveCell = isFocused && enabled && (
              index == sanitizedValue.length ||
                (sanitizedValue.length == cellCount && index == cellCount - 1)
              )
            val cellBackground = if (enabled) colors.field01 else colors.field01.copy(alpha = 0.6f)
            val bottomBorderColor = when {
              !enabled -> colors.borderDisabled
              invalid -> colors.supportError
              isActiveCell -> colors.focus
              else -> colors.borderStrong01
            }

            Box(
              modifier = Modifier
                .size(width = OtpCellWidth, height = OtpCellHeight)
                .background(cellBackground)
                .then(
                  when {
                    isActiveCell -> Modifier.border(width = 2.dp, color = colors.focus)

                    invalid && enabled -> Modifier.border(width = 2.dp, color = colors.supportError)

                    else -> Modifier.drawBehind {
                      val stroke = 1.dp.toPx()
                      drawLine(
                        color = bottomBorderColor,
                        start = Offset(0f, size.height - stroke / 2f),
                        end = Offset(size.width, size.height - stroke / 2f),
                        strokeWidth = stroke,
                      )
                    }
                  },
                ),
              contentAlignment = Alignment.Center,
            ) {
              val displayChar = when {
                char == null -> ""
                masked -> "•"
                else -> char.toString()
              }
              BasicText(
                text = displayChar,
                style = typography.heading03.copy(
                  color = if (enabled) colors.textPrimary else colors.textDisabled,
                  fontWeight = FontWeight.SemiBold,
                ),
                maxLines = 1,
              )
            }
          }
        }
      },
    )

    if (invalid && !invalidText.isNullOrBlank()) {
      Row(
        horizontalArrangement = Arrangement.spacedBy(spacing.spacing02),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Icon(
          image = Icons.WarningFilled,
          size = IconSize.Small,
          tint = colors.supportError,
        )
        BasicText(
          text = invalidText,
          style = typography.label01.copy(color = colors.textError),
        )
      }
    } else if (!helperText.isNullOrBlank()) {
      BasicText(
        text = helperText,
        style = typography.label01.copy(
          color = if (enabled) colors.textHelper else colors.textDisabled,
        ),
      )
    }
  }
}
