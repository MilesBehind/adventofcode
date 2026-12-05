package de.smartsteuer.frank.adventofcode2026.day05

import de.smartsteuer.frank.adventofcode2026.day05.RhythmicFactory.part1
import de.smartsteuer.frank.adventofcode2026.day05.RhythmicFactory.part2
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

class RhythmicFactoryTest {

  private val input = listOf("[9] [*9] [/2] [1->9] [oct] [bksp]")

  @Test
  fun `part1 returns expected result`() {
    part1(input) shouldBe 4268
  }

  @Test
  fun `part2 returns expected result`() {
    part2(input) shouldBe 35_332_647
  }

}