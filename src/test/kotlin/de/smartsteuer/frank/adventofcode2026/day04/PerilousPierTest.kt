package de.smartsteuer.frank.adventofcode2026.day04

import de.smartsteuer.frank.adventofcode2026.day04.PerilousPier.Barcode
import de.smartsteuer.frank.adventofcode2026.day04.PerilousPier.part1
import de.smartsteuer.frank.adventofcode2026.day04.PerilousPier.part2
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

class PerilousPierTest {

  private val input = listOf(
    "rgbrgbrgbr",
    "?rv",
    "o??v???y",
    "??bg?v??",
    "??b?????",
    "???"
  )

  private val input2 = listOf(
    "rro??",
    "?g",
    "?g???",
    "??r?????",
    "??g?",
    "??",
    "yy?v?o",
    "???v",
    "b?g??",
    "?y??v?or",
    "????r?o",
    "??",
    "?????",
    "?r??v?r",
  )

  @Test
  fun `part1 returns expected result`() {
    part1(input) shouldBe 16
  }

  @Test
  fun `part2 returns expected result`() {
    part2(input2) shouldBe 16
  }

  @Test
  fun `pattern can be found for barcode`() {
    Barcode("rgbrgbrgbr").findPattern() shouldBe "rgb"
    Barcode("?rv"       ).findPattern() shouldBe "vr"
    Barcode("o??v???y"  ).findPattern() shouldBe "o?yv?"
    Barcode("??bg?v??"  ).findPattern() shouldBe "?vbg"
    Barcode("??b?????"  ).findPattern() shouldBe "b"
    Barcode("???"       ).findPattern() shouldBe "?"
  }
}