// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.sample

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.tireless.icons.carbon.CarbonIcons
import dev.tireless.meh.component.Tag
import dev.tireless.meh.component.TagType
import dev.tireless.meh.component.Text
import dev.tireless.meh.theme.MehTheme

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ShowcasePage(
  title: String,
  subtitle: String,
  modifier: Modifier = Modifier,
  isMobileExtension: Boolean = false,
  content: @Composable ColumnScope.() -> Unit,
) {
  val scrollState = rememberScrollState()
  Column(
    modifier =
      modifier
        .fillMaxSize()
        .verticalScroll(scrollState)
        .padding(MehTheme.spacing.spacing06),
    verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing06),
  ) {
    Column(
      modifier = Modifier.widthIn(max = 1040.dp).fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02),
    ) {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02),
        itemVerticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = title,
          style = MehTheme.typography.heading04,
          color = MehTheme.colors.textPrimary,
        )
        if (isMobileExtension) {
          Tag(
            text = "Mobile extension",
            type = TagType.CoolGray,
            icon = CarbonIcons.ApplicationMobile,
          )
        }
      }
      Text(
        text = subtitle,
        style = MehTheme.typography.body01,
        color = MehTheme.colors.textSecondary,
      )
    }

    Column(
      modifier = Modifier.widthIn(max = 1040.dp).fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing06),
      content = content,
    )
  }
}

@Composable
fun ShowcaseSection(
  title: String,
  modifier: Modifier = Modifier,
  description: String? = null,
  content: @Composable ColumnScope.() -> Unit,
) {
  Column(
    modifier =
      modifier
        .fillMaxWidth()
        .background(MehTheme.colors.layer01)
        .border(1.dp, MehTheme.colors.borderSubtle01)
        .padding(MehTheme.spacing.spacing05),
    verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
  ) {
    Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing01)) {
      Text(
        text = title,
        style = MehTheme.typography.headingCompact02,
        color = MehTheme.colors.textPrimary,
      )
      if (!description.isNullOrBlank()) {
        Text(
          text = description,
          style = MehTheme.typography.label01,
          color = MehTheme.colors.textSecondary,
        )
      }
    }
    content()
  }
}
