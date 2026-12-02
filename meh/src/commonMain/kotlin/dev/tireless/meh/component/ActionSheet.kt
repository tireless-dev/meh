// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.MehTheme
import dev.tireless.meh.theme.dp

/**
 * Single selectable action row in an [ActionSheet] or [ActionSheetSurface].
 */
@Immutable
data class ActionSheetAction(
  val label: String,
  val onClick: () -> Unit,
  val icon: ImageVector? = null,
  val description: String? = null,
  val danger: Boolean = false,
  val enabled: Boolean = true,
)

private val ActionSheetMaxWidth = 600.dp
private val ActionSheetHandleWidth = 32.dp
private val ActionSheetHandleHeight = 4.dp

/**
 * Carbon-styled bottom-anchored contextual action list with sharp `0.dp` geometry, `$layer-01`
 * surface, `48.dp` touch rows, Carbon danger hover/active treatment, and an optional flush cancel
 * action.
 */
@Composable
fun ActionSheetSurface(
  actions: List<ActionSheetAction>,
  onDismissRequest: () -> Unit,
  modifier: Modifier = Modifier,
  title: String? = null,
  description: String? = null,
  cancelLabel: String? = "Cancel",
  showDragHandle: Boolean = true,
  dismissOnActionClick: Boolean = true,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography
  val hasHeader = !title.isNullOrBlank() || !description.isNullOrBlank()

  Column(
    modifier = modifier
      .widthIn(max = ActionSheetMaxWidth)
      .fillMaxWidth()
      .background(colors.layer01)
      .drawBehind {
        val stroke = 1.dp.toPx()
        drawLine(
          color = colors.borderSubtle01,
          start = Offset(0f, stroke / 2f),
          end = Offset(size.width, stroke / 2f),
          strokeWidth = stroke,
        )
      },
  ) {
    if (showDragHandle) {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .padding(top = spacing.spacing03, bottom = spacing.spacing02),
        contentAlignment = Alignment.Center,
      ) {
        Box(
          modifier = Modifier
            .size(width = ActionSheetHandleWidth, height = ActionSheetHandleHeight)
            .background(colors.borderStrong01),
        )
      }
    }

    if (hasHeader) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .drawBehind {
            val stroke = 1.dp.toPx()
            drawLine(
              color = colors.borderSubtle01,
              start = Offset(0f, size.height - stroke / 2f),
              end = Offset(size.width, size.height - stroke / 2f),
              strokeWidth = stroke,
            )
          }
          .padding(
            horizontal = spacing.spacing05,
            vertical = spacing.spacing04,
          ),
        verticalArrangement = Arrangement.spacedBy(spacing.spacing01),
      ) {
        if (!title.isNullOrBlank()) {
          BasicText(
            text = title,
            style = typography.headingCompact02.copy(color = colors.textPrimary),
            modifier = Modifier.semantics { heading() },
          )
        }
        if (!description.isNullOrBlank()) {
          BasicText(
            text = description,
            style = typography.label01.copy(color = colors.textSecondary),
          )
        }
      }
    }

    actions.forEachIndexed { index, action ->
      ActionSheetRow(
        action = action,
        showTopDivider = index > 0,
        onClick = {
          action.onClick()
          if (dismissOnActionClick) {
            onDismissRequest()
          }
        },
      )
    }

    if (!cancelLabel.isNullOrBlank()) {
      ActionSheetCancelRow(
        label = cancelLabel,
        onClick = onDismissRequest,
      )
    }
  }
}

/**
 * Modal Carbon-styled [ActionSheet] displayed over a dimmed `$overlay` backdrop.
 */
@Composable
fun ActionSheet(
  actions: List<ActionSheetAction>,
  onDismissRequest: () -> Unit,
  modifier: Modifier = Modifier,
  title: String? = null,
  description: String? = null,
  cancelLabel: String? = "Cancel",
  showDragHandle: Boolean = true,
  dismissOnScrimClick: Boolean = true,
  dismissOnActionClick: Boolean = true,
  properties: DialogProperties = DialogProperties(usePlatformDefaultWidth = false),
) {
  Dialog(
    onDismissRequest = onDismissRequest,
    properties = properties,
  ) {
    Box(
      modifier = modifier
        .fillMaxSize()
        .background(MehTheme.colors.overlay),
      contentAlignment = Alignment.BottomCenter,
    ) {
      if (dismissOnScrimClick) {
        Box(
          modifier = Modifier
            .fillMaxSize()
            .semantics { contentDescription = "Dismiss action sheet" }
            .clickable(
              interactionSource = remember { MutableInteractionSource() },
              indication = null,
              role = Role.Button,
              onClick = onDismissRequest,
            ),
        )
      }

      ActionSheetSurface(
        actions = actions,
        onDismissRequest = onDismissRequest,
        title = title,
        description = description,
        cancelLabel = cancelLabel,
        showDragHandle = showDragHandle,
        dismissOnActionClick = dismissOnActionClick,
      )
    }
  }
}

@Composable
private fun ActionSheetRow(
  action: ActionSheetAction,
  showTopDivider: Boolean,
  onClick: () -> Unit,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val interactionSource = remember { MutableInteractionSource() }
  val hovered by interactionSource.collectIsHoveredAsState()
  val pressed by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()

  val isDangerActive = action.danger && action.enabled && (hovered || pressed)
  val containerColor = when {
    !action.enabled -> Color.Transparent
    action.danger && pressed -> colors.buttonDangerActive
    action.danger && hovered -> colors.buttonDangerHover
    pressed -> colors.layerActive01
    hovered -> colors.layerHover01
    else -> Color.Transparent
  }
  val labelColor = when {
    !action.enabled -> colors.textDisabled
    isDangerActive -> colors.textOnColor
    action.danger -> colors.textError
    else -> colors.textPrimary
  }
  val descriptionColor = when {
    !action.enabled -> colors.textDisabled
    isDangerActive -> colors.textOnColor
    else -> colors.textSecondary
  }
  val iconTint = when {
    !action.enabled -> colors.iconDisabled
    isDangerActive -> colors.iconOnColor
    action.danger -> colors.supportError
    else -> colors.iconPrimary
  }

  Row(
    modifier = Modifier
      .fillMaxWidth()
      .defaultMinSize(minHeight = ControlSize.Large.dp)
      .background(containerColor)
      .drawBehind {
        if (showTopDivider) {
          val stroke = 1.dp.toPx()
          drawLine(
            color = colors.borderSubtle01,
            start = Offset(0f, stroke / 2f),
            end = Offset(size.width, stroke / 2f),
            strokeWidth = stroke,
          )
        }
      }
      .then(
        if (focused && action.enabled) {
          Modifier.focusBorder(
            focusColor = colors.focus,
            focusInsetColor = null,
          )
        } else {
          Modifier
        },
      )
      .clickable(
        enabled = action.enabled,
        interactionSource = interactionSource,
        indication = null,
        role = Role.Button,
        onClick = onClick,
      )
      .padding(horizontal = spacing.spacing05, vertical = spacing.spacing04),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(spacing.spacing04),
  ) {
    if (action.icon != null) {
      Icon(
        image = action.icon,
        size = IconSize.Expressive,
        tint = iconTint,
      )
    }

    Column(
      modifier = Modifier.weight(1f),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing01),
    ) {
      BasicText(
        text = action.label,
        style = MehTheme.typography.bodyCompact01.copy(color = labelColor),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
      if (!action.description.isNullOrBlank()) {
        BasicText(
          text = action.description,
          style = MehTheme.typography.label01.copy(color = descriptionColor),
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )
      }
    }
  }
}

@Composable
private fun ActionSheetCancelRow(
  label: String,
  onClick: () -> Unit,
) {
  val colors = MehTheme.colors
  val interactionSource = remember { MutableInteractionSource() }
  val hovered by interactionSource.collectIsHoveredAsState()
  val pressed by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()

  val containerColor = when {
    pressed -> colors.buttonSecondaryActive
    hovered -> colors.buttonSecondaryHover
    else -> colors.buttonSecondary
  }

  Box(
    modifier = Modifier
      .fillMaxWidth()
      .height(ControlSize.Large.dp)
      .background(containerColor)
      .then(
        if (focused) {
          Modifier.focusBorder(
            focusColor = colors.focus,
            focusInsetColor = colors.focusInset,
          )
        } else {
          Modifier
        },
      )
      .clickable(
        interactionSource = interactionSource,
        indication = null,
        role = Role.Button,
        onClick = onClick,
      ),
    contentAlignment = Alignment.Center,
  ) {
    BasicText(
      text = label,
      style = MehTheme.typography.bodyCompact01.copy(
        color = colors.textOnColor,
        fontWeight = FontWeight.SemiBold,
      ),
      maxLines = 1,
    )
  }
}
