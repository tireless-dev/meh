// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.MehTheme
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Carbon-styled interactive or read-only star [Rating] control with custom vector star geometry
 * and Carbon warning/border tokens.
 */
@Composable
fun Rating(
  value: Int,
  modifier: Modifier = Modifier,
  onValueChange: ((Int) -> Unit)? = null,
  maxRating: Int = 5,
  enabled: Boolean = true,
  starSize: Dp = 24.dp,
  showValueLabel: Boolean = false,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val safeMax = maxRating.coerceIn(1, 10)
  val safeValue = value.coerceIn(0, safeMax)
  val interactive = onValueChange != null && enabled

  val activeColor = if (enabled) colors.supportWarning else colors.iconDisabled
  val inactiveColor = if (enabled) colors.borderStrong01 else colors.borderDisabled

  Row(
    modifier = modifier,
    horizontalArrangement = Arrangement.spacedBy(spacing.spacing01),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    repeat(safeMax) { index ->
      val score = index + 1
      val isFilled = score <= safeValue
      val touchSize = if (interactive) (starSize + 12.dp).coerceAtLeast(36.dp) else starSize

      Box(
        modifier = Modifier
          .size(touchSize)
          .then(
            if (interactive) {
              Modifier
                .semantics {
                  this.contentDescription = "Rate $score of $safeMax"
                  this.selected = isFilled
                }
                .clickable(
                  interactionSource = remember { MutableInteractionSource() },
                  indication = null,
                  role = Role.RadioButton,
                  onClick = { onValueChange(score) },
                )
            } else {
              Modifier
            },
          ),
        contentAlignment = Alignment.Center,
      ) {
        StarGlyph(
          filled = isFilled,
          activeColor = activeColor,
          inactiveColor = inactiveColor,
          modifier = Modifier.size(starSize),
        )
      }
    }

    if (showValueLabel) {
      BasicText(
        text = "$safeValue / $safeMax",
        style = MehTheme.typography.label01.copy(
          color = if (enabled) colors.textSecondary else colors.textDisabled,
          fontWeight = FontWeight.SemiBold,
        ),
        modifier = Modifier.padding(start = spacing.spacing02),
      )
    }
  }
}

@Composable
private fun StarGlyph(
  filled: Boolean,
  activeColor: Color,
  inactiveColor: Color,
  modifier: Modifier = Modifier,
) {
  Canvas(modifier = modifier) {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val outerRadius = minOf(cx, cy) * 0.92f
    val innerRadius = outerRadius * 0.42f
    val path = Path()

    for (i in 0 until 10) {
      val radius = if (i % 2 == 0) outerRadius else innerRadius
      val angle = -PI / 2.0 + i * PI / 5.0
      val x = cx + (radius * cos(angle)).toFloat()
      val y = cy + (radius * sin(angle)).toFloat()
      if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()

    if (filled) {
      drawPath(path = path, color = activeColor, style = Fill)
    } else {
      drawPath(
        path = path,
        color = inactiveColor,
        style = Stroke(width = 1.5.dp.toPx()),
      )
    }
  }
}
