// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.preview

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.tireless.icons.carbon.CarbonIcons
import dev.tireless.icons.carbon.iconCatalog

internal data class IconPreviewEntry(
  val name: String,
  val image: ImageVector,
)

internal const val ICONS_PER_ROW = 16
internal const val PREVIEW_ROWS = 32
internal const val PREVIEW_WIDTH_DP = 800
internal const val PREVIEW_HEIGHT_DP = 4000
internal const val MAX_PREVIEW_ICONS = ICONS_PER_ROW * PREVIEW_ROWS

private const val ICON_COLUMN_WIDTH_DP = 48

internal fun iconEntriesFor(
  categoryName: String,
  subcategoryName: String,
): List<IconPreviewEntry> {
  val subcategory =
    iconCatalog
      .firstOrNull { it.name == categoryName }
      ?.subcategories
      ?.firstOrNull { it.name == subcategoryName }
      ?: return emptyList()

  val iconMap = CarbonIcons.entries

  return subcategory.iconNames.mapNotNull { name ->
    iconMap[name]?.let { icon -> IconPreviewEntry(name = name, image = icon) }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun IconSubcategoryPreview(
  categoryName: String,
  subcategoryName: String,
) {
  val entries = iconEntriesFor(categoryName, subcategoryName)
  if (entries.isEmpty()) return

  val limitedEntries = entries.take(MAX_PREVIEW_ICONS)
  val title = "$categoryName / $subcategoryName"

  Column(
    modifier =
      Modifier
        .fillMaxWidth()
        .verticalScroll(rememberScrollState())
        .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    BasicText(
      text = title,
      style =
        TextStyle(
          color = Color(0xFF161616),
          fontSize = 20.sp,
          textAlign = TextAlign.Center,
        ),
    )

    FlowRow(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(16.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
      maxItemsInEachRow = ICONS_PER_ROW,
    ) {
      limitedEntries.forEach { entry ->
        Column(
          modifier = Modifier.width(ICON_COLUMN_WIDTH_DP.dp),
          verticalArrangement = Arrangement.spacedBy(4.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
        ) {
          Image(
            painter = rememberVectorPainter(entry.image),
            contentDescription = entry.name,
            modifier = Modifier.size(20.dp),
            colorFilter = ColorFilter.tint(Color(0xFF161616)),
          )
          BasicText(
            text = entry.name,
            style =
              TextStyle(
                color = Color(0xFF525252),
                fontSize = 10.sp,
                textAlign = TextAlign.Center,
              ),
          )
        }
      }
    }
  }
}
