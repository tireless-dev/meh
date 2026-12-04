// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.theme

import androidx.compose.runtime.Stable
import androidx.compose.ui.graphics.vector.ImageVector

@Suppress("ktlint:standard:property-naming")
interface CoreIconPack {
  val Activity: ImageVector
  val Add: ImageVector
  val Analytics: ImageVector
  val ArrowDown: ImageVector
  val ArrowRight: ImageVector
  val ArrowUp: ImageVector
  val ArrowsVertical: ImageVector
  val Calendar: ImageVector
  val CaretDown: ImageVector
  val CaretLeft: ImageVector
  val CaretRight: ImageVector
  val Checkmark: ImageVector
  val CheckmarkFilled: ImageVector
  val CheckmarkOutline: ImageVector
  val ChevronDown: ImageVector
  val ChevronLeft: ImageVector
  val ChevronRight: ImageVector
  val ChevronUp: ImageVector
  val CircleDash: ImageVector
  val Close: ImageVector
  val Copy: ImageVector
  val Dashboard: ImageVector
  val Document: ImageVector
  val Download: ImageVector
  val ErrorFilled: ImageVector
  val Filter: ImageVector
  val Folder: ImageVector
  val FolderOpen: ImageVector
  val Folders: ImageVector
  val Grid: ImageVector
  val Help: ImageVector
  val Incomplete: ImageVector
  val Information: ImageVector
  val InformationFilled: ImageVector
  val List: ImageVector
  val Menu: ImageVector
  val Notification: ImageVector
  val OverflowMenuHorizontal: ImageVector
  val OverflowMenuVertical: ImageVector
  val Search: ImageVector
  val Settings: ImageVector
  val Subtract: ImageVector
  val Switcher: ImageVector
  val TableSplit: ImageVector
  val TrashCan: ImageVector
  val Undo: ImageVector
  val UserAvatar: ImageVector
  val View: ImageVector
  val ViewOff: ImageVector
  val Warning: ImageVector
  val WarningAltFilled: ImageVector
  val WarningFilled: ImageVector

  val entries: Map<String, ImageVector>
}

@Suppress("ktlint:standard:property-naming")
object DefaultCoreIconPack : CoreIconPack {
  override val Activity: ImageVector
    get() = dev.tireless.meh.theme.icons.Activity
  override val Add: ImageVector
    get() = dev.tireless.meh.theme.icons.Add
  override val Analytics: ImageVector
    get() = dev.tireless.meh.theme.icons.Analytics
  override val ArrowDown: ImageVector
    get() = dev.tireless.meh.theme.icons.ArrowDown
  override val ArrowRight: ImageVector
    get() = dev.tireless.meh.theme.icons.ArrowRight
  override val ArrowUp: ImageVector
    get() = dev.tireless.meh.theme.icons.ArrowUp
  override val ArrowsVertical: ImageVector
    get() = dev.tireless.meh.theme.icons.ArrowsVertical
  override val Calendar: ImageVector
    get() = dev.tireless.meh.theme.icons.Calendar
  override val CaretDown: ImageVector
    get() = dev.tireless.meh.theme.icons.CaretDown
  override val CaretLeft: ImageVector
    get() = dev.tireless.meh.theme.icons.CaretLeft
  override val CaretRight: ImageVector
    get() = dev.tireless.meh.theme.icons.CaretRight
  override val Checkmark: ImageVector
    get() = dev.tireless.meh.theme.icons.Checkmark
  override val CheckmarkFilled: ImageVector
    get() = dev.tireless.meh.theme.icons.CheckmarkFilled
  override val CheckmarkOutline: ImageVector
    get() = dev.tireless.meh.theme.icons.CheckmarkOutline
  override val ChevronDown: ImageVector
    get() = dev.tireless.meh.theme.icons.ChevronDown
  override val ChevronLeft: ImageVector
    get() = dev.tireless.meh.theme.icons.ChevronLeft
  override val ChevronRight: ImageVector
    get() = dev.tireless.meh.theme.icons.ChevronRight
  override val ChevronUp: ImageVector
    get() = dev.tireless.meh.theme.icons.ChevronUp
  override val CircleDash: ImageVector
    get() = dev.tireless.meh.theme.icons.CircleDash
  override val Close: ImageVector
    get() = dev.tireless.meh.theme.icons.Close
  override val Copy: ImageVector
    get() = dev.tireless.meh.theme.icons.Copy
  override val Dashboard: ImageVector
    get() = dev.tireless.meh.theme.icons.Dashboard
  override val Document: ImageVector
    get() = dev.tireless.meh.theme.icons.Document
  override val Download: ImageVector
    get() = dev.tireless.meh.theme.icons.Download
  override val ErrorFilled: ImageVector
    get() = dev.tireless.meh.theme.icons.ErrorFilled
  override val Filter: ImageVector
    get() = dev.tireless.meh.theme.icons.Filter
  override val Folder: ImageVector
    get() = dev.tireless.meh.theme.icons.Folder
  override val FolderOpen: ImageVector
    get() = dev.tireless.meh.theme.icons.FolderOpen
  override val Folders: ImageVector
    get() = dev.tireless.meh.theme.icons.Folders
  override val Grid: ImageVector
    get() = dev.tireless.meh.theme.icons.Grid
  override val Help: ImageVector
    get() = dev.tireless.meh.theme.icons.Help
  override val Incomplete: ImageVector
    get() = dev.tireless.meh.theme.icons.Incomplete
  override val Information: ImageVector
    get() = dev.tireless.meh.theme.icons.Information
  override val InformationFilled: ImageVector
    get() = dev.tireless.meh.theme.icons.InformationFilled
  override val List: ImageVector
    get() = dev.tireless.meh.theme.icons.List
  override val Menu: ImageVector
    get() = dev.tireless.meh.theme.icons.Menu
  override val Notification: ImageVector
    get() = dev.tireless.meh.theme.icons.Notification
  override val OverflowMenuHorizontal: ImageVector
    get() = dev.tireless.meh.theme.icons.OverflowMenuHorizontal
  override val OverflowMenuVertical: ImageVector
    get() = dev.tireless.meh.theme.icons.OverflowMenuVertical
  override val Search: ImageVector
    get() = dev.tireless.meh.theme.icons.Search
  override val Settings: ImageVector
    get() = dev.tireless.meh.theme.icons.Settings
  override val Subtract: ImageVector
    get() = dev.tireless.meh.theme.icons.Subtract
  override val Switcher: ImageVector
    get() = dev.tireless.meh.theme.icons.Switcher
  override val TableSplit: ImageVector
    get() = dev.tireless.meh.theme.icons.TableSplit
  override val TrashCan: ImageVector
    get() = dev.tireless.meh.theme.icons.TrashCan
  override val Undo: ImageVector
    get() = dev.tireless.meh.theme.icons.Undo
  override val UserAvatar: ImageVector
    get() = dev.tireless.meh.theme.icons.UserAvatar
  override val View: ImageVector
    get() = dev.tireless.meh.theme.icons.View
  override val ViewOff: ImageVector
    get() = dev.tireless.meh.theme.icons.ViewOff
  override val Warning: ImageVector
    get() = dev.tireless.meh.theme.icons.Warning
  override val WarningAltFilled: ImageVector
    get() = dev.tireless.meh.theme.icons.WarningAltFilled
  override val WarningFilled: ImageVector
    get() = dev.tireless.meh.theme.icons.WarningFilled

  override val entries: Map<String, ImageVector> by lazy {
    mapOf(
      "Activity" to Activity,
      "Add" to Add,
      "Analytics" to Analytics,
      "ArrowDown" to ArrowDown,
      "ArrowRight" to ArrowRight,
      "ArrowUp" to ArrowUp,
      "ArrowsVertical" to ArrowsVertical,
      "Calendar" to Calendar,
      "CaretDown" to CaretDown,
      "CaretLeft" to CaretLeft,
      "CaretRight" to CaretRight,
      "Checkmark" to Checkmark,
      "CheckmarkFilled" to CheckmarkFilled,
      "CheckmarkOutline" to CheckmarkOutline,
      "ChevronDown" to ChevronDown,
      "ChevronLeft" to ChevronLeft,
      "ChevronRight" to ChevronRight,
      "ChevronUp" to ChevronUp,
      "CircleDash" to CircleDash,
      "Close" to Close,
      "Copy" to Copy,
      "Dashboard" to Dashboard,
      "Document" to Document,
      "Download" to Download,
      "ErrorFilled" to ErrorFilled,
      "Filter" to Filter,
      "Folder" to Folder,
      "FolderOpen" to FolderOpen,
      "Folders" to Folders,
      "Grid" to Grid,
      "Help" to Help,
      "Incomplete" to Incomplete,
      "Information" to Information,
      "InformationFilled" to InformationFilled,
      "List" to List,
      "Menu" to Menu,
      "Notification" to Notification,
      "OverflowMenuHorizontal" to OverflowMenuHorizontal,
      "OverflowMenuVertical" to OverflowMenuVertical,
      "Search" to Search,
      "Settings" to Settings,
      "Subtract" to Subtract,
      "Switcher" to Switcher,
      "TableSplit" to TableSplit,
      "TrashCan" to TrashCan,
      "Undo" to Undo,
      "UserAvatar" to UserAvatar,
      "View" to View,
      "ViewOff" to ViewOff,
      "Warning" to Warning,
      "WarningAltFilled" to WarningAltFilled,
      "WarningFilled" to WarningFilled,
    )
  }
}

@Stable
object Icons : CoreIconPack by DefaultCoreIconPack
