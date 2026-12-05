package de.smartsteuer.frank.adventofcode2026.day02

import de.smartsteuer.frank.adventofcode2026.Day
import de.smartsteuer.frank.adventofcode2026.lines
import kotlin.compareTo

fun main() {
  FulminatingFarmland.execute(lines("/adventofcode2026/day02/program.txt"))
}

object FulminatingFarmland: Day<Int> {
  private const val WAYPOINTS = "roygbv"

  override fun part1(input: List<String>): Int =
    input.first().fold(0) { position, target ->
      position + (distance(position, target))
    }

  override fun part2(input: List<String>): Int {
    tailrec fun sumOfDistances(remainingTargetCounts: Map<Char, Int>, position: Int): Int {
      if (remainingTargetCounts.none { it.value > 0 }) return position
      val target = maximumDistanceTarget(remainingTargetCounts, position) ?: return position
      val distance = distance(position, target)
      return sumOfDistances(remainingTargetCounts.removeTarget(target), position + distance)
    }
    return sumOfDistances(targetsToCounts(input.first()), 0)
  }

  internal fun targetsToCounts(program: String): Map<Char, Int> =
    program.groupingBy { it }.eachCount()

  internal fun targetsToPositions(): Map<Char, Int> =
    WAYPOINTS.indices.associateBy { WAYPOINTS[it] }

  internal fun distance(position: Int, target: Char): Int =
    distanceBetween(WAYPOINTS[position % WAYPOINTS.length], target)

  internal fun distanceBetween(from: Char, to: Char): Int =
    (targetsToPositions().getValue(to) - targetsToPositions().getValue(from)).let { if (it <= 0) it + WAYPOINTS.length else it }

  internal fun maximumDistanceTarget(remainingTargetCounts: Map<Char, Int>, position: Int): Char? =
    remainingTargetCounts.filter { it.value > 0 }.maxByOrNull { distance(position, it.key) }?.key

  internal fun Map<Char, Int>.removeTarget(target: Char): Map<Char, Int> =
    this.toMutableMap().apply { this[target] = this.getValue(target) - 1 }
}
