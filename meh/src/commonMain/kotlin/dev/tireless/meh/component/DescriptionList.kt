// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.Icons
import dev.tireless.meh.theme.MehTheme

/**
 * Layout direction for rows in a [DescriptionList].
 */
enum class DescriptionListLayout {
  /** Term on the left, description value right-aligned on the same row. */
  Horizontal,

  /** Term label stacked directly above the description value. */
  Stacked,
}

/**
 * Single key-value entry in a [DescriptionList].
 */
data class DescriptionItem(
  val term: String,
  val description: String,
  val supportingText: String? = null,
  val onCopyClick: (() -> Unit)? = null,
  val trailing: (@Composable () -> Unit)? = null,
)

/**
 * Carbon-styled read-only key-value description list (`$layer-01`, `1.dp` border, sharp `0.dp`
 * geometry) for order summaries, account profiles, and resource metadata screens.
 */
@Composable
fun DescriptionList(
  items: List<DescriptionItem>,
  modifier: Modifier = Modifier,
  title: String? = null,
  layout: DescriptionListLayout = DescriptionListLayout.Horizontal,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography

  Column(
    modifier = modifier
      .fillMaxWidth()
      .background(colors.layer01)
      .border(width = 1.dp, color = colors.borderSubtle01),
  ) {
    if (!title.isNullOrBlank()) {
      BasicText(
        text = title,
        style = typography.headingCompact01.copy(
          color = colors.textPrimary,
          fontWeight = FontWeight.SemiBold,
        ),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier
          .fillMaxWidth()
          .background(colors.layerAccent01)
          .semantics { heading() }
          .padding(horizontal = spacing.spacing05, vertical = spacing.spacing03),
      )
      HorizontalDivider()
    }

    items.forEachIndexed { index, item ->
      if (index > 0) {
        HorizontalDivider()
      }
      when (layout) {
        DescriptionListLayout.Horizontal -> HorizontalDescriptionRow(item = item)
        DescriptionListLayout.Stacked -> StackedDescriptionRow(item = item)
      }
    }
  }
}

@Composable
private fun HorizontalDescriptionRow(item: DescriptionItem) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography

  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = spacing.spacing05, vertical = spacing.spacing04),
    horizontalArrangement = Arrangement.spacedBy(spacing.spacing04),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    BasicText(
      text = item.term,
      style = typography.label01.copy(color = colors.textSecondary),
      maxLines = 2,
      overflow = TextOverflow.Ellipsis,
      modifier = Modifier.weight(0.45f),
    )

    Row(
      modifier = Modifier.weight(0.55f),
      horizontalArrangement = Arrangement.End,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Column(
        modifier = Modifier.weight(1f, fill = false),
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(spacing.spacing01),
      ) {
        BasicText(
          text = item.description,
          style = typography.bodyCompact01.copy(
            color = colors.textPrimary,
            textAlign = TextAlign.End,
          ),
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )
        if (!item.supportingText.isNullOrBlank()) {
          BasicText(
            text = item.supportingText,
            style = typography.label01.copy(
              color = colors.textHelper,
              textAlign = TextAlign.End,
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }

      if (item.onCopyClick != null) {
        IconButton(
          onClick = item.onCopyClick,
          icon = Icons.Copy,
          label = "Copy ${item.term}",
          kind = ButtonKind.Ghost,
          size = ControlSize.Small,
          modifier = Modifier.padding(start = spacing.spacing02),
        )
      }

      if (item.trailing != null) {
        Row(modifier = Modifier.padding(start = spacing.spacing02)) {
          item.trailing.invoke()
        }
      }
    }
  }
}

@Composable
private fun StackedDescriptionRow(item: DescriptionItem) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography

  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = spacing.spacing05, vertical = spacing.spacing04),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Column(
      modifier = Modifier.weight(1f),
      verticalArrangement = Arrangement.spacedBy(spacing.spacing01),
    ) {
      BasicText(
        text = item.term,
        style = typography.label01.copy(color = colors.textSecondary),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
      BasicText(
        text = item.description,
        style = typography.bodyCompact01.copy(color = colors.textPrimary),
        maxLines = 3,
        overflow = TextOverflow.Ellipsis,
      )
      if (!item.supportingText.isNullOrBlank()) {
        BasicText(
          text = item.supportingText,
          style = typography.label01.copy(color = colors.textHelper),
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )
      }
    }

    if (item.onCopyClick != null) {
      IconButton(
        onClick = item.onCopyClick,
        icon = Icons.Copy,
        label = "Copy ${item.term}",
        kind = ButtonKind.Ghost,
        size = ControlSize.Small,
        modifier = Modifier.padding(start = spacing.spacing03),
      )
    }

    if (item.trailing != null) {
      Row(modifier = Modifier.padding(start = spacing.spacing03)) {
        item.trailing.invoke()
      }
    }
  }
}
