// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.theme

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MotionTest {

  @Test
  fun durationScaleMatchesCarbonSpec() {
    assertEquals(70, MehMotion.Fast01)
    assertEquals(110, MehMotion.Fast02)
    assertEquals(150, MehMotion.Moderate01)
    assertEquals(240, MehMotion.Moderate02)
    assertEquals(400, MehMotion.Slow01)
    assertEquals(700, MehMotion.Slow02)
  }

  @Test
  fun easingResolvesDistinctCurvesByTone() {
    assertEquals(MehMotion.ProductiveStandard, MehMotion.standardEasing(Tone.Productive))
    assertEquals(MehMotion.ExpressiveStandard, MehMotion.standardEasing(Tone.Expressive))
    assertEquals(MehMotion.ProductiveEntrance, MehMotion.entranceEasing(Tone.Productive))
    assertEquals(MehMotion.ExpressiveEntrance, MehMotion.entranceEasing(Tone.Expressive))
    assertEquals(MehMotion.ProductiveExit, MehMotion.exitEasing(Tone.Productive))
    assertEquals(MehMotion.ExpressiveExit, MehMotion.exitEasing(Tone.Expressive))
    assertNotEquals(
      MehMotion.standardEasing(Tone.Productive),
      MehMotion.standardEasing(Tone.Expressive),
    )
  }

  @Test
  fun tweenFactoriesPreserveDurationAndEasing() {
    val standard = MehMotion.standardTween<Float>(durationMillis = MehMotion.Fast02, tone = Tone.Productive)
    val entrance = MehMotion.entranceTween<Float>(durationMillis = MehMotion.Moderate02, tone = Tone.Expressive)
    val exit = MehMotion.exitTween<Float>(durationMillis = MehMotion.Moderate01, tone = Tone.Productive)

    assertEquals(110, standard.durationMillis)
    assertEquals(240, entrance.durationMillis)
    assertEquals(150, exit.durationMillis)
    assertTrue(MehMotion.ProductiveStandard.transform(0.5f) in 0f..1f)
    assertTrue(MehMotion.ExpressiveStandard.transform(0.5f) in 0f..1f)
  }
}
