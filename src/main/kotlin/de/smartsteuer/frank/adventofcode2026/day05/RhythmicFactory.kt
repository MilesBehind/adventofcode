package de.smartsteuer.frank.adventofcode2026.day05

import de.smartsteuer.frank.adventofcode2026.Day
import de.smartsteuer.frank.adventofcode2026.lines

fun main() {
  RhythmicFactory.execute(lines("/adventofcode2026/day05/buttons.txt"))
}

object RhythmicFactory: Day<Int> {

  override fun part1(input: List<String>): Int =
    parseButtons(input).findUniqueOutputs(maximumButtonPresses = 3).sum()

  override fun part2(input: List<String>): Int =
    parseButtons(input).findUniqueOutputs(maximumButtonPresses = 1_000).sum()

  sealed interface Button {
    fun apply(input: Int): Int

    fun applyLimited(input: Int): Int =
      apply(input).let { if (it > 9999) input else it }

    data class Append(val value: Int): Button {
      override fun apply(input: Int): Int = input * 10 + value
    }

    data class Multiply(val value: Int): Button {
      override fun apply(input: Int): Int = input * value
    }

    data class Divide(val value: Int): Button {
      override fun apply(input: Int): Int = input / value
    }

    data class Replace(val old: Int, val new: Int): Button {
      override fun apply(input: Int): Int = input.toString().replace(old.toString(), new.toString()).toInt()
    }

    data object Octal: Button {
      override fun apply(input: Int): Int = input.toString(radix = 8).toInt()
    }

    data object Backspace: Button {
      override fun apply(input: Int): Int =
        input.toString().let { inputAsString -> if (inputAsString.length <= 1) 0 else inputAsString.dropLast(1).toInt() }
    }
  }

  data class Microwave(val buttons: List<Button>) {
    fun findUniqueOutputs(maximumButtonPresses: Int): Set<Int> {
      tailrec fun exploreStates(states: Set<Int>, remainingPresses: Int): Set<Int> {
        if (remainingPresses == 0) return states
        val newStates = states.flatMapTo(mutableSetOf()) { state ->
          buttons.map { button -> button.applyLimited(state) }
        }
        if (newStates.size == states.size) return states
        return exploreStates(newStates, remainingPresses - 1)
      }
      return exploreStates(mutableSetOf(0), maximumButtonPresses)
    }
  }

  internal fun parseButtons(input: List<String>): Microwave =
    input.first().split(" ").let { buttonSpecs ->
      Microwave(buttonSpecs.map { buttonSpec ->
        when {
          buttonSpec.startsWith("[*") -> Button.Multiply(buttonSpec[2].digitToInt())
          buttonSpec.startsWith("[/") -> Button.Divide(buttonSpec[2].digitToInt())
          buttonSpec.contains("->")   -> Button.Replace(buttonSpec[1].digitToInt(), buttonSpec[4].digitToInt())
          buttonSpec == "[oct]"       -> Button.Octal
          buttonSpec == "[bksp]"      -> Button.Backspace
          else                        -> Button.Append(buttonSpec[1].digitToInt())
        }
      })
    }
}
