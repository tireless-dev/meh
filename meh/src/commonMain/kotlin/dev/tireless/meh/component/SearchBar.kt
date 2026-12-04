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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.Icons
import dev.tireless.meh.theme.MehTheme

private val MobileSearchBarHeight = 56.dp
private val SearchBarIconTouchSize = 48.dp

/**
 * Carbon-styled full-width mobile Search Bar (`56.dp` height, sharp `0.dp` geometry) with
 * optional back navigation button, live clear button, and optional recent/suggested query list.
 */
@Composable
fun SearchBar(
  query: String,
  onQueryChange: (String) -> Unit,
  modifier: Modifier = Modifier,
  placeholder: String = "Search",
  enabled: Boolean = true,
  onBackClick: (() -> Unit)? = null,
  onSearch: ((String) -> Unit)? = null,
  suggestions: List<String> = emptyList(),
  onSuggestionClick: ((String) -> Unit)? = null,
  interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography
  val isFocused by interactionSource.collectIsFocusedAsState()

  Column(modifier = modifier.fillMaxWidth()) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .height(MobileSearchBarHeight)
        .background(colors.field01)
        .then(
          if (isFocused && enabled) {
            Modifier.border(width = 2.dp, color = colors.focus)
          } else {
            Modifier.drawBehind {
              val stroke = 1.dp.toPx()
              drawLine(
                color = if (enabled) colors.borderStrong01 else colors.borderDisabled,
                start = Offset(0f, size.height - stroke / 2f),
                end = Offset(size.width, size.height - stroke / 2f),
                strokeWidth = stroke,
              )
            }
          },
        )
        .padding(horizontal = spacing.spacing02),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      if (onBackClick != null) {
        Box(
          modifier = Modifier
            .size(SearchBarIconTouchSize)
            .semantics { contentDescription = "Back" }
            .clickable(
              enabled = enabled,
              interactionSource = remember { MutableInteractionSource() },
              indication = null,
              role = Role.Button,
              onClick = onBackClick,
            ),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            image = Icons.ChevronLeft,
            size = IconSize.Expressive,
            tint = if (enabled) colors.iconPrimary else colors.iconDisabled,
          )
        }
      } else {
        Box(
          modifier = Modifier.size(SearchBarIconTouchSize),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            image = Icons.Search,
            size = IconSize.Expressive,
            tint = if (enabled) colors.iconSecondary else colors.iconDisabled,
          )
        }
      }

      Box(
        modifier = Modifier
          .weight(1f)
          .padding(horizontal = spacing.spacing02),
        contentAlignment = Alignment.CenterStart,
      ) {
        if (query.isEmpty()) {
          BasicText(
            text = placeholder,
            style = typography.bodyCompact01.copy(
              color = if (enabled) colors.textPlaceholder else colors.textDisabled,
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
        BasicTextField(
          value = query,
          onValueChange = onQueryChange,
          enabled = enabled,
          singleLine = true,
          textStyle = typography.bodyCompact01.copy(
            color = if (enabled) colors.textPrimary else colors.textDisabled,
          ),
          cursorBrush = SolidColor(colors.interactive),
          interactionSource = interactionSource,
          keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
          keyboardActions = KeyboardActions(onSearch = { onSearch?.invoke(query) }),
          modifier = Modifier.fillMaxWidth(),
        )
      }

      if (query.isNotEmpty() && enabled) {
        Box(
          modifier = Modifier
            .size(SearchBarIconTouchSize)
            .semantics { contentDescription = "Clear search" }
            .clickable(
              interactionSource = remember { MutableInteractionSource() },
              indication = null,
              role = Role.Button,
              onClick = { onQueryChange("") },
            ),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            image = Icons.Close,
            size = IconSize.Small,
            tint = colors.iconPrimary,
          )
        }
      }
    }

    if (suggestions.isNotEmpty()) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .background(colors.layer01)
          .border(width = 1.dp, color = colors.borderSubtle01),
      ) {
        suggestions.forEachIndexed { index, suggestion ->
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .height(48.dp)
              .clickable(
                enabled = enabled && onSuggestionClick != null,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                role = Role.Button,
                onClick = { onSuggestionClick?.invoke(suggestion) },
              )
              .padding(horizontal = spacing.spacing05),
            horizontalArrangement = Arrangement.spacedBy(spacing.spacing04),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              image = Icons.Search,
              size = IconSize.Small,
              tint = colors.iconSecondary,
            )
            BasicText(
              text = suggestion,
              style = typography.bodyCompact01.copy(color = colors.textPrimary),
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
              modifier = Modifier.weight(1f),
            )
          }
          if (index < suggestions.lastIndex) {
            HorizontalDivider(emphasis = DividerEmphasis.Layer)
          }
        }
      }
    }
  }
}
