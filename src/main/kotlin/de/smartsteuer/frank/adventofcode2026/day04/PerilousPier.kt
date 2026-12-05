package de.smartsteuer.frank.adventofcode2026.day04

import de.smartsteuer.frank.adventofcode2026.Day
import de.smartsteuer.frank.adventofcode2026.lines

fun main() {
  PerilousPier.execute(lines("/adventofcode2026/day04/barcodes.txt"))
}

object PerilousPier: Day<Int> {

  override fun part1(input: List<String>): Int =
    input.map { Barcode(it).findPattern() }.sumOf { it.length }

  override fun part2(input: List<String>): Int =
    Barcode(input.joinToString(separator = "")).findPattern().length

  class Barcode(val barcode: String) {

    fun findPattern(): String {
      (1..barcode.length).forEach { length ->
        println("Trying length $length for barcode $barcode")
        val pattern = CharArray(length) { '?' }
        barcode.forEachIndexed { index, char ->
          val existingChar = pattern[index % length]
          if (char != '?') {
            if (existingChar == char || existingChar == '?') pattern[index % length] = char else return@forEach
          }
        }
        return pattern.joinToString("")
      }
      return ""
    }
  }
}
