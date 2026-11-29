// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.sample

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() =
  application {
    Window(
      onCloseRequest = ::exitApplication,
      title = "meh & Carbon Icons Showcase",
      state = rememberWindowState(width = 1280.dp, height = 840.dp),
    ) {
      SampleApp()
    }
  }
