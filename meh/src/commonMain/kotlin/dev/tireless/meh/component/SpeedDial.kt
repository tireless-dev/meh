// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.Icons
import dev.tireless.meh.theme.MehTheme

/**
 * Single quick action item fanned out by a [SpeedDial].
 */
@Immutable
data class SpeedDialAction(
  val label: String,
  val icon: ImageVector,
  val onClick: () -> Unit,
  val enabled: Boolean = true,
)

/**
 * Carbon-styled expandable Floating Action Button menu that reveals labeled quick actions
 * stacked vertically above the primary trigger button.
 */
@Composable
fun SpeedDial(
  expanded: Boolean,
  onExpandedChange: (Boolean) -> Unit,
  actions: List<SpeedDialAction>,
  modifier: Modifier = Modifier,
  icon: ImageVector = Icons.Add,
  expandedIcon: ImageVector = Icons.Close,
  contentDescription: String = if (expanded) "Close actions" else "Open actions",
  kind: FabKind = FabKind.Primary,
  size: FabSize = FabSize.Medium,
  closeOnActionClick: Boolean = true,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing

  Column(
    modifier = modifier,
    horizontalAlignment = Alignment.End,
    verticalArrangement = Arrangement.spacedBy(spacing.spacing03),
  ) {
    if (expanded) {
      actions.forEach { action ->
        Row(
          horizontalArrangement = Arrangement.spacedBy(spacing.spacing03),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Box(
            modifier = Modifier
              .height(FabSize.Small.dimension)
              .shadow(
                elevation = 2.dp,
                shape = RectangleShape,
                ambientColor = colors.shadow,
                spotColor = colors.shadow,
              )
              .background(colors.backgroundInverse)
              .clickable(
                enabled = action.enabled,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                role = Role.Button,
                onClick = {
                  action.onClick()
                  if (closeOnActionClick) {
                    onExpandedChange(false)
                  }
                },
              )
              .padding(horizontal = spacing.spacing04),
            contentAlignment = Alignment.Center,
          ) {
            BasicText(
              text = action.label,
              style = MehTheme.typography.bodyCompact01.copy(
                color = if (action.enabled) colors.textInverse else colors.textOnColorDisabled,
                fontWeight = FontWeight.Medium,
              ),
              maxLines = 1,
            )
          }

          FloatingActionButton(
            icon = action.icon,
            contentDescription = action.label,
            enabled = action.enabled,
            kind = FabKind.Secondary,
            size = FabSize.Small,
            onClick = {
              action.onClick()
              if (closeOnActionClick) {
                onExpandedChange(false)
              }
            },
          )
        }
      }
    }

    FloatingActionButton(
      icon = if (expanded) expandedIcon else icon,
      contentDescription = contentDescription,
      kind = kind,
      size = size,
      onClick = { onExpandedChange(!expanded) },
    )
  }
}
