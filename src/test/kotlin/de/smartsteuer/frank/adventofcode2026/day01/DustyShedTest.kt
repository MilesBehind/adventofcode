package de.smartsteuer.frank.adventofcode2026.day01

import de.smartsteuer.frank.adventofcode2026.day01.DustyShed.part1
import de.smartsteuer.frank.adventofcode2026.day01.DustyShed.part2
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

class DustyShedTest {
  private val input = listOf(
    "57",
    "57",
    "55",
    "57",
    "76",
    "78",
    "57",
    "45",
    "43",
    "78",
    "43",
    "76",
    "43",
    "78",
    "57",
    "45",
    "57",
    "76",
    "43",
    "43",
    "76",
  )


  @Test
  fun `part1 returns expected result`() {
    part1(input) shouldBe 186_276
  }

  @Test
  fun `part2 returns expected result`() {
    part2(input) shouldBe 193_050
  }
}