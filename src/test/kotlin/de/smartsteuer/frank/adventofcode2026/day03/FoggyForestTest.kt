package de.smartsteuer.frank.adventofcode2026.day03

import de.smartsteuer.frank.adventofcode2026.day03.FoggyForest.part1
import de.smartsteuer.frank.adventofcode2026.day03.FoggyForest.part2
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

class FoggyForestTest {

  private val inputsToSquareCounts = mapOf(
    // --------- 1 square ---------
    listOf(
      "#...#",
      ".....",
      ".....",
      ".....",
      "#...#"
    ) to 1,
    listOf(
      ".#..#",
      ".....",
      ".....",
      ".#..#",
      "....."
    ) to 1,
    listOf(
      ".....",
      ".....",
      ".##..",
      ".##..",
      "....."
    ) to 1,
    listOf(
      "#.###",
      ".##.#",
      "##.##",
      ".#.#.",
      ".##.#"
    ) to 1,
    // --------- 2 squares ---------
    listOf(
      "#..#",
      ".##.",
      ".##.",
      "#..#",
    ) to 2,
    listOf(
      "#...#",
      ".....",
      "..#.#",
      ".....",
      "#.#.#"
    ) to 2,
    listOf(
      "#...#..",
      ".......",
      "..#...#",
      ".......",
      "#...#..",
      ".......",
      "..#...#"
    ) to 2,
    listOf(
      ".##..",
      ".##.#",
      ".....",
      "#.##.",
      "..##."
    ) to 2,
    // --------- 5 squares ---------
    listOf(
      "#.#.#",
      ".....",
      "#.#.#",
      ".....",
      "#.#.#"
    ) to 5,
    // --------- 30 squares ---------
    listOf(
      "#####",
      "#####",
      "#####",
      "#####",
      "#####"
    ) to 30,
  )

  @Test
  fun `part1 returns expected result`() {
    inputsToSquareCounts.toList().forEachIndexed { index, (input, expectedCount) ->
      println("checking input #$index")
      part1(input) shouldBe expectedCount
    }
  }

  private val inputsToRotatedSquareCounts = mapOf(
    // --------- 1 square ---------
    listOf(
      "#...#",
      ".....",
      ".....",
      ".....",
      "#...#"
    ) to 1,
    listOf(
      ".#...",
      "....#",
      ".....",
      "#....",
      "...#."
    ) to 1,
    listOf(
      "..#..",
      ".....",
      "#...#",
      ".....",
      "..#.."
    ) to 1,
    listOf(
      "....#..",
      ".......",
      "#......",
      ".......",
      "......#",
      ".......",
      "..#....",
    ) to 1,
    // --------- 6 squares ---------
    listOf(
      "#..#..#",
      ".......",
      ".......",
      "#..#..#",
      ".......",
      ".......",
      "#..#..#",
    ) to 6,
    listOf(
      "..#....",
      "....#..",
      ".#....#",
      "...#...",
      "#....#.",
      "..#....",
      "....#..",
    ) to 6,
    // --------- 5 squares ---------
    listOf(
      "#.###",
      ".##.#",
      "##.##",
      ".#.#.",
      ".##.#",
    ) to 5,
    // --------- 196 squares ---------
    listOf(
      "#######",
      "#######",
      "#######",
      "#######",
      "#######",
      "#######",
      "#######",
    ) to 196,
  )

  @Test
  fun `part2 returns expected result`() {
    inputsToRotatedSquareCounts.toList().forEachIndexed { index, (input, expectedCount) ->
      println("checking input #$index")
      part2(input) shouldBe expectedCount
    }
  }
}