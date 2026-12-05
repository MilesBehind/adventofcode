package de.smartsteuer.frank.adventofcode2026.day02

import de.smartsteuer.frank.adventofcode2026.day02.FulminatingFarmland.distance
import de.smartsteuer.frank.adventofcode2026.day02.FulminatingFarmland.distanceBetween
import de.smartsteuer.frank.adventofcode2026.day02.FulminatingFarmland.maximumDistanceTarget
import de.smartsteuer.frank.adventofcode2026.day02.FulminatingFarmland.part1
import de.smartsteuer.frank.adventofcode2026.day02.FulminatingFarmland.part2
import de.smartsteuer.frank.adventofcode2026.day02.FulminatingFarmland.removeTarget
import de.smartsteuer.frank.adventofcode2026.day02.FulminatingFarmland.targetsToCounts
import de.smartsteuer.frank.adventofcode2026.day02.FulminatingFarmland.targetsToPositions
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

class FulminatingFarmlandTest {
  private val inputsToDistancesForPart1 = mapOf(
    "obbvb" to 16, "roygbv" to 11, "vbgyor" to 30, "vvvvvv" to 35
  )
  private val inputsToDistancesForPart2 = mapOf(
    "rybryb" to 32, "vrvbvg" to 33, "groovyyoyo" to 55, "roygbvroygbvroygbv" to 103
  )

  @Test
  fun `part1 returns expected result`() {
    inputsToDistancesForPart1.forEach { (input, expectedDistance) ->
      part1(listOf(input)) shouldBe expectedDistance
    }
  }

  @Test
  fun `part2 returns expected result`() {
    inputsToDistancesForPart2.forEach { (input, expectedDistance) ->
      part2(listOf(input)) shouldBe expectedDistance
    }
  }

  @Test
  fun `targets to counts are correct`() {
    targetsToCounts("vrvbvg") shouldBe mapOf('v' to 3, 'r' to 1, 'b' to 1, 'g' to 1)
  }

  @Test
  fun `targets to positions computes correct values`() {
    targetsToPositions() shouldBe mapOf(
      'r' to 0, 'o' to 1, 'y' to 2, 'g' to 3, 'b' to 4, 'v' to 5
    )
  }

  @Test
  fun `distances between targets are computed correctly`() {
    distanceBetween('r', 'r') shouldBe 6
    distanceBetween('r', 'o') shouldBe 1
    distanceBetween('r', 'y') shouldBe 2
    distanceBetween('r', 'g') shouldBe 3
    distanceBetween('r', 'b') shouldBe 4
    distanceBetween('r', 'v') shouldBe 5

    distanceBetween('o', 'r') shouldBe 5
    distanceBetween('o', 'o') shouldBe 6
    distanceBetween('o', 'y') shouldBe 1
    distanceBetween('o', 'g') shouldBe 2
    distanceBetween('o', 'b') shouldBe 3
    distanceBetween('o', 'v') shouldBe 4

    distanceBetween('y', 'r') shouldBe 4
    distanceBetween('y', 'o') shouldBe 5
    distanceBetween('y', 'y') shouldBe 6
    distanceBetween('y', 'g') shouldBe 1
    distanceBetween('y', 'b') shouldBe 2
    distanceBetween('y', 'v') shouldBe 3

    distanceBetween('g', 'r') shouldBe 3
    distanceBetween('g', 'o') shouldBe 4
    distanceBetween('g', 'y') shouldBe 5
    distanceBetween('g', 'g') shouldBe 6
    distanceBetween('g', 'b') shouldBe 1
    distanceBetween('g', 'v') shouldBe 2

    distanceBetween('b', 'r') shouldBe 2
    distanceBetween('b', 'o') shouldBe 3
    distanceBetween('b', 'y') shouldBe 4
    distanceBetween('b', 'g') shouldBe 5
    distanceBetween('b', 'b') shouldBe 6
    distanceBetween('b', 'v') shouldBe 1

    distanceBetween('v', 'r') shouldBe 1
    distanceBetween('v', 'o') shouldBe 2
    distanceBetween('v', 'y') shouldBe 3
    distanceBetween('v', 'g') shouldBe 4
    distanceBetween('v', 'b') shouldBe 5
    distanceBetween('v', 'v') shouldBe 6
  }

  @Test
  fun `distances from position to target is computed correctly`() {
    distance(0, 'r') shouldBe 6
    distance(0, 'o') shouldBe 1
    distance(0, 'y') shouldBe 2
    distance(0, 'g') shouldBe 3
    distance(0, 'b') shouldBe 4
    distance(0, 'v') shouldBe 5

    distance(1, 'r') shouldBe 5
    distance(1, 'o') shouldBe 6
    distance(1, 'y') shouldBe 1
    distance(1, 'g') shouldBe 2
    distance(1, 'b') shouldBe 3
    distance(1, 'v') shouldBe 4

    distance(2, 'r') shouldBe 4
    distance(2, 'o') shouldBe 5
    distance(2, 'y') shouldBe 6
    distance(2, 'g') shouldBe 1
    distance(2, 'b') shouldBe 2
    distance(2, 'v') shouldBe 3

    distance(3, 'r') shouldBe 3
    distance(3, 'o') shouldBe 4
    distance(3, 'y') shouldBe 5
    distance(3, 'g') shouldBe 6
    distance(3, 'b') shouldBe 1
    distance(3, 'v') shouldBe 2

    distance(4, 'r') shouldBe 2
    distance(4, 'o') shouldBe 3
    distance(4, 'y') shouldBe 4
    distance(4, 'g') shouldBe 5
    distance(4, 'b') shouldBe 6
    distance(4, 'v') shouldBe 1

    distance(5, 'r') shouldBe 1
    distance(5, 'o') shouldBe 2
    distance(5, 'y') shouldBe 3
    distance(5, 'g') shouldBe 4
    distance(5, 'b') shouldBe 5
    distance(5, 'v') shouldBe 6

    distance(6, 'r') shouldBe 6
    distance(6, 'o') shouldBe 1
    distance(6, 'y') shouldBe 2
    distance(6, 'g') shouldBe 3
    distance(6, 'b') shouldBe 4
    distance(6, 'v') shouldBe 5

    distance(7, 'r') shouldBe 5
    distance(7, 'o') shouldBe 6
    distance(7, 'y') shouldBe 1
    distance(7, 'g') shouldBe 2
    distance(7, 'b') shouldBe 3
    distance(7, 'v') shouldBe 4
  }

  @Test
  fun `targets can be removed from map`() {
    val targetsToCounts = mapOf('r' to 3, 'o' to 2, 'y' to 1)
    targetsToCounts
      .removeTarget('r') shouldBe mapOf('r' to 2, 'o' to 2, 'y' to 1)
    targetsToCounts
      .removeTarget('r')
      .removeTarget('o') shouldBe mapOf('r' to 2, 'o' to 1, 'y' to 1)
    targetsToCounts
      .removeTarget('r')
      .removeTarget('o')
      .removeTarget('y') shouldBe mapOf('r' to 2, 'o' to 1, 'y' to 0)
    targetsToCounts
      .removeTarget('r')
      .removeTarget('o')
      .removeTarget('y')
      .removeTarget('r') shouldBe mapOf('r' to 1, 'o' to 1, 'y' to 0)
    targetsToCounts
      .removeTarget('r')
      .removeTarget('o')
      .removeTarget('y')
      .removeTarget('r')
      .removeTarget('o') shouldBe mapOf('r' to 1, 'o' to 0, 'y' to 0)
    targetsToCounts
      .removeTarget('r')
      .removeTarget('o')
      .removeTarget('y')
      .removeTarget('r')
      .removeTarget('o')
      .removeTarget('r') shouldBe mapOf('r' to 0, 'o' to 0, 'y' to 0)
  }

  @Test
  fun `maximum distance targets can be computed correctly`() {
    maximumDistanceTarget(mapOf('r' to 2, 'y' to 2, 'b' to 2),  0) shouldBe 'r'
    maximumDistanceTarget(mapOf('r' to 1, 'y' to 2, 'b' to 2),  6) shouldBe 'r'
    maximumDistanceTarget(mapOf('r' to 0, 'y' to 2, 'b' to 2), 12) shouldBe 'b'
    maximumDistanceTarget(mapOf('r' to 0, 'y' to 2, 'b' to 1), 16) shouldBe 'b'
    maximumDistanceTarget(mapOf('r' to 0, 'y' to 2, 'b' to 0), 22) shouldBe 'y'
    maximumDistanceTarget(mapOf('r' to 0, 'y' to 1, 'b' to 0), 26) shouldBe 'y'
  }
}
