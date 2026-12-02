// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.theme

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.TweenSpec
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Immutable

/**
 * Carbon Design System v11 motion tokens: duration scale (`fast-01` through `slow-02`) and
 * productive/expressive cubic-bezier easing curves.
 *
 * Reference: https://carbondesignsystem.com/elements/motion/overview/
 */
@Immutable
@Suppress("ktlint:standard:property-naming")
object MehMotion {
  /** Micro-interactions such as button state or toggle (`70ms`). */
  const val Fast01: Int = 70

  /** Micro-interactions such as hover, focus, and fade (`110ms`). */
  const val Fast02: Int = 110

  /** Micro-interactions, small expansions, and short-distance moves (`150ms`). */
  const val Moderate01: Int = 150

  /** System communication, expansion, snackbars, and bottom sheets (`240ms`). */
  const val Moderate02: Int = 240

  /** Large expansions, drawers, and important system notifications (`400ms`). */
  const val Slow01: Int = 400

  /** Background dimming and full-screen transitions (`700ms`). */
  const val Slow02: Int = 700

  /** Carbon productive standard easing: `cubic-bezier(0.2, 0, 0.38, 0.9)`. */
  val ProductiveStandard: Easing = CubicBezierEasing(0.2f, 0f, 0.38f, 0.9f)

  /** Carbon productive entrance easing: `cubic-bezier(0, 0, 0.38, 0.9)`. */
  val ProductiveEntrance: Easing = CubicBezierEasing(0f, 0f, 0.38f, 0.9f)

  /** Carbon productive exit easing: `cubic-bezier(0.2, 0, 1, 0.9)`. */
  val ProductiveExit: Easing = CubicBezierEasing(0.2f, 0f, 1f, 0.9f)

  /** Carbon expressive standard easing: `cubic-bezier(0.4, 0.14, 0.3, 1)`. */
  val ExpressiveStandard: Easing = CubicBezierEasing(0.4f, 0.14f, 0.3f, 1f)

  /** Carbon expressive entrance easing: `cubic-bezier(0, 0, 0.3, 1)`. */
  val ExpressiveEntrance: Easing = CubicBezierEasing(0f, 0f, 0.3f, 1f)

  /** Carbon expressive exit easing: `cubic-bezier(0.4, 0.14, 1, 1)`. */
  val ExpressiveExit: Easing = CubicBezierEasing(0.4f, 0.14f, 1f, 1f)

  /** Resolves Carbon standard easing for the active [tone]. */
  fun standardEasing(tone: Tone = Tone.Productive): Easing = when (tone) {
    Tone.Productive -> ProductiveStandard
    Tone.Expressive -> ExpressiveStandard
  }

  /** Resolves Carbon entrance easing for the active [tone]. */
  fun entranceEasing(tone: Tone = Tone.Productive): Easing = when (tone) {
    Tone.Productive -> ProductiveEntrance
    Tone.Expressive -> ExpressiveEntrance
  }

  /** Resolves Carbon exit easing for the active [tone]. */
  fun exitEasing(tone: Tone = Tone.Productive): Easing = when (tone) {
    Tone.Productive -> ProductiveExit
    Tone.Expressive -> ExpressiveExit
  }

  /** Creates a standard Carbon [TweenSpec] honoring [durationMillis] and [tone]. */
  fun <T> standardTween(
    durationMillis: Int = Moderate01,
    tone: Tone = Tone.Productive,
    delayMillis: Int = 0,
  ): TweenSpec<T> = tween(
    durationMillis = durationMillis,
    delayMillis = delayMillis,
    easing = standardEasing(tone),
  )

  /** Creates an entrance Carbon [TweenSpec] honoring [durationMillis] and [tone]. */
  fun <T> entranceTween(
    durationMillis: Int = Moderate02,
    tone: Tone = Tone.Productive,
    delayMillis: Int = 0,
  ): TweenSpec<T> = tween(
    durationMillis = durationMillis,
    delayMillis = delayMillis,
    easing = entranceEasing(tone),
  )

  /** Creates an exit Carbon [TweenSpec] honoring [durationMillis] and [tone]. */
  fun <T> exitTween(
    durationMillis: Int = Moderate01,
    tone: Tone = Tone.Productive,
    delayMillis: Int = 0,
  ): TweenSpec<T> = tween(
    durationMillis = durationMillis,
    delayMillis = delayMillis,
    easing = exitEasing(tone),
  )
}
