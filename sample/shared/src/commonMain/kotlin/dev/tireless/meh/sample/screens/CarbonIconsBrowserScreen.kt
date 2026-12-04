// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.sample.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tireless.icons.carbon.CarbonIcons
import dev.tireless.icons.carbon.iconCatalog
import dev.tireless.meh.component.CodeSnippet
import dev.tireless.meh.component.CodeSnippetVariant
import dev.tireless.meh.component.ContentSwitcher
import dev.tireless.meh.component.Dropdown
import dev.tireless.meh.component.Icon
import dev.tireless.meh.component.Modal
import dev.tireless.meh.component.Search
import dev.tireless.meh.component.Tag
import dev.tireless.meh.component.TagType
import dev.tireless.meh.component.Text
import dev.tireless.meh.sample.SampleRoute
import dev.tireless.meh.theme.MehTheme
import dev.tireless.meh.theme.ModalSize

private data class CatalogIconEntry(
  val name: String,
  val category: String,
  val subcategory: String,
  val image: ImageVector,
)

private const val ALL_CATEGORIES = "All categories"
private const val ALL_SUBCATEGORIES = "All subcategories"

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CarbonIconsBrowserScreen(modifier: Modifier = Modifier) {
  val allEntries =
    remember {
      val map = CarbonIcons.entries
      val categorizedNames = HashSet<String>(map.size)
      val list = ArrayList<CatalogIconEntry>(map.size)
      iconCatalog.forEach { category ->
        category.subcategories.forEach { subcategory ->
          subcategory.iconNames.forEach { name ->
            val icon = map[name]
            if (icon != null && categorizedNames.add(name)) {
              list.add(
                CatalogIconEntry(
                  name = name,
                  category = category.name,
                  subcategory = subcategory.name,
                  image = icon,
                ),
              )
            }
          }
        }
      }
      map.forEach { (name, icon) ->
        if (categorizedNames.add(name)) {
          list.add(
            CatalogIconEntry(
              name = name,
              category = "Other",
              subcategory = "Uncategorized",
              image = icon,
            ),
          )
        }
      }
      list.sortBy { it.name }
      list
    }

  val categoryOptions =
    remember {
      listOf(ALL_CATEGORIES) + iconCatalog.map { it.name }
    }

  var searchQuery by remember { mutableStateOf("") }
  var selectedCategory by remember { mutableStateOf(ALL_CATEGORIES) }
  var selectedSubcategory by remember { mutableStateOf(ALL_SUBCATEGORIES) }
  var sizeIndex by remember { mutableIntStateOf(2) }
  var inspectedIcon by remember { mutableStateOf<CatalogIconEntry?>(null) }

  val sizeOptions = listOf(16.dp, 20.dp, 24.dp, 32.dp)
  val previewSize = sizeOptions[sizeIndex]

  val subcategoryOptions =
    remember(selectedCategory) {
      if (selectedCategory == ALL_CATEGORIES) {
        listOf(ALL_SUBCATEGORIES)
      } else {
        val subs =
          iconCatalog
            .firstOrNull { it.name == selectedCategory }
            ?.subcategories
            ?.map { it.name }
            .orEmpty()
        listOf(ALL_SUBCATEGORIES) + subs
      }
    }

  val filteredEntries =
    remember(allEntries, searchQuery, selectedCategory, selectedSubcategory) {
      val q = searchQuery.trim()
      allEntries.filter { entry ->
        val matchesCategory =
          selectedCategory == ALL_CATEGORIES || entry.category == selectedCategory
        val matchesSubcategory =
          selectedSubcategory == ALL_SUBCATEGORIES || entry.subcategory == selectedSubcategory
        val matchesQuery =
          q.isEmpty() ||
            entry.name.contains(q, ignoreCase = true) ||
            entry.category.contains(q, ignoreCase = true) ||
            entry.subcategory.contains(q, ignoreCase = true)
        matchesCategory && matchesSubcategory && matchesQuery
      }
    }

  Column(
    modifier =
      modifier
        .fillMaxSize()
        .padding(MehTheme.spacing.spacing06),
    verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing05),
  ) {
    Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02)) {
      Text(
        text = SampleRoute.CarbonIconsBrowser.title,
        style = MehTheme.typography.heading04,
        color = MehTheme.colors.textPrimary,
      )
      Text(
        text = "Showing ${filteredEntries.size} of ${allEntries.size} icons · Click any icon to inspect usage.",
        style = MehTheme.typography.body01,
        color = MehTheme.colors.textSecondary,
      )
    }

    Column(
      modifier =
        Modifier
          .fillMaxWidth()
          .background(MehTheme.colors.layer01)
          .border(1.dp, MehTheme.colors.borderSubtle01)
          .padding(MehTheme.spacing.spacing04),
      verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
    ) {
      Search(
        value = searchQuery,
        onValueChange = { searchQuery = it },
        onClear = { searchQuery = "" },
        placeholder = "Search ${allEntries.size} icons by name or category...",
      )

      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        itemVerticalAlignment = Alignment.Bottom,
      ) {
        Dropdown(
          selectedOption = selectedCategory,
          options = categoryOptions,
          onOptionSelect = {
            selectedCategory = it
            selectedSubcategory = ALL_SUBCATEGORIES
          },
          label = "Category",
          modifier = Modifier.width(220.dp),
        )

        if (subcategoryOptions.size > 1) {
          Dropdown(
            selectedOption = selectedSubcategory,
            options = subcategoryOptions,
            onOptionSelect = { selectedSubcategory = it },
            label = "Subcategory",
            modifier = Modifier.width(220.dp),
          )
        }

        Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02)) {
          Text(
            text = "Preview size",
            style = MehTheme.typography.label01,
            color = MehTheme.colors.textSecondary,
          )
          ContentSwitcher(
            selectedIndex = sizeIndex,
            options = listOf("16dp", "20dp", "24dp", "32dp"),
            onOptionSelect = { sizeIndex = it },
            modifier = Modifier.width(260.dp),
          )
        }
      }
    }

    if (filteredEntries.isEmpty()) {
      Box(
        modifier =
          Modifier
            .weight(1f)
            .fillMaxWidth()
            .background(MehTheme.colors.layer01)
            .border(1.dp, MehTheme.colors.borderSubtle01),
        contentAlignment = Alignment.Center,
      ) {
        Text(
          text = "No icons match \"$searchQuery\".",
          style = MehTheme.typography.body01,
          color = MehTheme.colors.textSecondary,
        )
      }
    } else {
      LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 116.dp),
        modifier = Modifier.weight(1f).fillMaxWidth(),
        contentPadding = PaddingValues(bottom = MehTheme.spacing.spacing06),
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
      ) {
        items(
          items = filteredEntries,
          key = { it.name },
        ) { entry ->
          IconGridTile(
            entry = entry,
            iconSize = previewSize,
            onClick = { inspectedIcon = entry },
          )
        }
      }
    }
  }

  inspectedIcon?.let { entry ->
    Modal(
      label = "${entry.category} / ${entry.subcategory}",
      title = entry.name,
      passive = true,
      size = ModalSize.Medium,
      onDismissRequest = { inspectedIcon = null },
    ) {
      Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04)) {
        Row(
          modifier =
            Modifier
              .fillMaxWidth()
              .background(MehTheme.colors.background)
              .border(1.dp, MehTheme.colors.borderSubtle01)
              .padding(MehTheme.spacing.spacing05),
          horizontalArrangement = Arrangement.SpaceEvenly,
          verticalAlignment = Alignment.Bottom,
        ) {
          listOf(16.dp, 20.dp, 24.dp, 32.dp, 48.dp).forEach { sz ->
            Column(
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02),
            ) {
              Icon(
                image = entry.image,
                contentDescription = entry.name,
                tint = MehTheme.colors.iconPrimary,
                modifier = Modifier.size(sz),
              )
              Text(
                text = "${sz.value.toInt()}dp",
                style = MehTheme.typography.code01,
                color = MehTheme.colors.textSecondary,
              )
            }
          }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02)) {
          Tag(text = entry.category, type = TagType.Blue)
          Tag(text = entry.subcategory, type = TagType.Gray)
        }

        CodeSnippet(
          code =
            """
            import dev.tireless.icons.carbon.CarbonIcons
            import dev.tireless.meh.component.Icon

            Icon(
              image = CarbonIcons.${entry.name},
              contentDescription = "${entry.name}",
            )
            """.trimIndent(),
          variant = CodeSnippetVariant.Multiline,
        )
      }
    }
  }
}

@Composable
private fun IconGridTile(
  entry: CatalogIconEntry,
  iconSize: Dp,
  onClick: () -> Unit,
) {
  val interactionSource = remember { MutableInteractionSource() }
  val isHovered by interactionSource.collectIsHoveredAsState()
  val bgColor = if (isHovered) MehTheme.colors.layerHover01 else MehTheme.colors.layer01
  val borderColor = if (isHovered) MehTheme.colors.borderInteractive else MehTheme.colors.borderSubtle01

  Column(
    modifier =
      Modifier
        .fillMaxWidth()
        .height(100.dp)
        .background(bgColor)
        .border(1.dp, borderColor)
        .hoverable(interactionSource)
        .clickable(
          interactionSource = interactionSource,
          indication = null,
          onClick = onClick,
        ).padding(MehTheme.spacing.spacing03),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center,
  ) {
    Icon(
      image = entry.image,
      contentDescription = entry.name,
      tint = MehTheme.colors.iconPrimary,
      modifier = Modifier.size(iconSize),
    )
    Spacer(Modifier.height(MehTheme.spacing.spacing03))
    BasicText(
      text = entry.name,
      style =
        MehTheme.typography.label01.copy(
          color = MehTheme.colors.textSecondary,
          textAlign = TextAlign.Center,
        ),
      maxLines = 2,
      overflow = TextOverflow.Ellipsis,
    )
  }
}
