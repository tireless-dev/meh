// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.preview.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.tireless.meh.component.SwipeAction
import dev.tireless.meh.component.SwipeActionKind
import dev.tireless.meh.component.SwipeRevealState
import dev.tireless.meh.component.SwipeToAction
import dev.tireless.meh.preview.PreviewTheme
import dev.tireless.meh.theme.MehTheme

@Preview(name = "Light", widthDp = 420)
@Preview(name = "Dark", widthDp = 420, uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Composable
internal fun SwipeToActionPreview() {
  PreviewTheme {
    val colors = MehTheme.colors
    val spacing = MehTheme.spacing
    val icons = MehTheme.icons
    val sectionStyle = MehTheme.typography.heading01.copy(color = colors.textPrimary)

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing05),
    ) {
      BasicText(text = "End Actions Revealed", style = sectionStyle)
      SwipeToAction(
        initialReveal = SwipeRevealState.EndRevealed,
        endActions = listOf(
          SwipeAction(label = "Copy", icon = icons.Copy, kind = SwipeActionKind.Secondary, onClick = {}),
          SwipeAction(label = "Delete", icon = icons.TrashCan, kind = SwipeActionKind.Danger, onClick = {}),
        ),
        modifier = Modifier.border(1.dp, colors.borderSubtle01),
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .background(colors.layer01)
            .padding(spacing.spacing05),
          verticalArrangement = Arrangement.spacedBy(spacing.spacing01),
        ) {
          BasicText(
            text = "prod-us-east-1",
            style = MehTheme.typography.headingCompact01.copy(color = colors.textPrimary),
          )
          BasicText(
            text = "4 nodes • Healthy",
            style = MehTheme.typography.label01.copy(color = colors.textSecondary),
          )
        }
      }

      BasicText(text = "Start Action Revealed", style = sectionStyle)
      SwipeToAction(
        initialReveal = SwipeRevealState.StartRevealed,
        startActions = listOf(
          SwipeAction(label = "Export", icon = icons.Download, kind = SwipeActionKind.Primary, onClick = {}),
        ),
        modifier = Modifier.border(1.dp, colors.borderSubtle01),
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .background(colors.layer01)
            .padding(spacing.spacing05),
          verticalArrangement = Arrangement.spacedBy(spacing.spacing01),
        ) {
          BasicText(
            text = "staging-eu-west-1",
            style = MehTheme.typography.headingCompact01.copy(color = colors.textPrimary),
          )
          BasicText(
            text = "2 nodes • Deploying",
            style = MehTheme.typography.label01.copy(color = colors.textSecondary),
          )
        }
      }
    }
  }
}
