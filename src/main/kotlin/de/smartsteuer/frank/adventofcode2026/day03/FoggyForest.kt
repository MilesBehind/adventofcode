package de.smartsteuer.frank.adventofcode2026.day03

import de.smartsteuer.frank.adventofcode2026.Day
import de.smartsteuer.frank.adventofcode2026.lines

fun main() {
  FoggyForest.execute(lines("/adventofcode2026/day03/forest.txt"))
}

object FoggyForest: Day<Int> {

  override fun part1(input: List<String>): Int =
    parseForest(input).findSquares().size

  override fun part2(input: List<String>): Int =
    parseForest(input).findRotatedSquares().size

  data class Forest(val trees: Set<Pos>) {
    private val rowsToTrees: Map<Int, List<Pos>> = trees.groupBy { pos -> pos.y }

    fun findSquares(): List<List<Pos>> =
      trees.flatMap { tree ->
        val treesToTheRight = (rowsToTrees[tree.y] ?: emptyList()).filter { treeCandidate -> treeCandidate.x > tree.x }
        treesToTheRight.map { rightTree ->
          val size = rightTree.x - tree.x + 1
          tree.square(size - 1, 0)
        }
      }
      .filter { square ->
        square.all { pos -> pos in trees }
      }

    fun findRotatedSquares(): List<List<Pos>> =
      trees.flatMap { tree ->
        val candidateRows = tree.y..(tree.y + tree.x)
        val candidateTrees = candidateRows.flatMap { row -> rowsToTrees[row] ?: emptyList() }.filter { treeCandidate -> treeCandidate.x > tree.x }
        candidateTrees.map { secondTree ->
          val dx = secondTree.x - tree.x
          val dy = secondTree.y - tree.y
          tree.square(dx, dy)
        }
        .filter { square ->
          square.all { pos -> pos in trees }
        }
    }
  }

  data class Pos(val x: Int, val y: Int) {
    fun square(dx: Int, dy: Int): List<Pos> =
      listOf(this, Pos(x + dx, y + dy), Pos(x - dy, y + dx), Pos(x + dx - dy, y + dx + dy))

    override fun toString(): String = "$x/$y"
  }

  internal fun parseForest(input: List<String>): Forest =
    input.flatMapIndexed { y, line ->
      line.mapIndexed { x, marker ->
        if (marker == '#') Pos(x, y) else null
      }
    }.filterNotNull().let { treePositions ->
      Forest(trees = treePositions.toSet())
    }
}
