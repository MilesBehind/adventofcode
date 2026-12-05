package de.smartsteuer.frank.adventofcode2026.day01

import de.smartsteuer.frank.adventofcode2026.Day
import de.smartsteuer.frank.adventofcode2026.lines

fun main() {
  DustyShed.execute(lines("/adventofcode2026/day01/container-ids.txt"))
}

object DustyShed: Day<Int> {
  override fun part1(input: List<String>): Int =
    findMostCommonIds(parseContainerIds(input)).fold(1) { acc, id -> acc * id }

  override fun part2(input: List<String>): Int =
    findLeastCommonIds(parseContainerIds(input)).fold(1) { acc, id -> acc * id }

  internal fun findMostCommonIds(ids: List<Int>): List<Int> =
    ids
      .groupBy { it }
      .values
      .sortedByDescending { it.count() }
      .map { it.first() }
      .take(3)

  internal fun findLeastCommonIds(ids: List<Int>): List<Int> =
    ids
      .groupBy { it }
      .values
      .sortedBy { it.count() }
      .map { it.first() }
      .take(3)

  internal fun parseContainerIds(input: List<String>): List<Int> =
    input.map { it.toInt() }
}
