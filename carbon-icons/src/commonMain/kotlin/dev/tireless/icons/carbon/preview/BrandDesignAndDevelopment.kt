// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon.preview

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Preview(
  name = "Icon Pack - Brand / Design and development",
  showBackground = true,
  widthDp = PREVIEW_WIDTH_DP,
  heightDp = PREVIEW_HEIGHT_DP,
)
@Composable
internal fun IconPackBrandDesignAndDevelopmentPreview() {
  IconSubcategoryPreview(
    categoryName = "Brand",
    subcategoryName = "Design and development",
  )
}
