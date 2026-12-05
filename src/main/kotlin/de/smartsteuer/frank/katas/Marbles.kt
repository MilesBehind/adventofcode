package de.smartsteuer.frank.katas

private enum class MarbleColor { BLACK, WHITE }

private data class Marble(val color: MarbleColor)

private fun createRandomMarble() =
  Marble(MarbleColor.entries.toTypedArray().random())

@Suppress("SameParameterValue")
private fun createMarbleLists(count: Int): List<List<Marble>> =
  (1..count).map {
    (listOf(createRandomMarble()) + Marble(MarbleColor.WHITE)).shuffled()
  }

fun main() {
  val marbleLists = createMarbleLists(1_000_000)
  val listsWithFirstWhiteMarble = marbleLists.filter { it.first().color == MarbleColor.WHITE }
  println("marble lists with first marble is white: ${listsWithFirstWhiteMarble.size}")
  val listsWithLastWhiteMarble = listsWithFirstWhiteMarble.filter { it.drop(1).first().color == MarbleColor.WHITE }
  println("marble lists with second marble is white: ${listsWithLastWhiteMarble.size}")
}

// w -> ww (50%) -> w1 (100%) -> w2 (100%) 0.5 * 1 * 1 = 0.5
// s -> sw (25%) -> w1 (0%)
//      ws (25%) -> w1 (100%) -> w2 (0%) 0.25 * 1 * 0
// experiment: 2/3

