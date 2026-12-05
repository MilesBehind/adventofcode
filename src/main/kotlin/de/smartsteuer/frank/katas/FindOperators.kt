package de.smartsteuer.frank.katas

fun main() {
  val operators = listOf(Addition, Subtraction, Multiplication, Division)
  val operands = listOf(6, 3, 2, 4, 2)  // 6 + 3 / 2 + 4 + 2 = 10
  val result = 10

  findOperators(operators, operands, result)?.let { (op1, op2, op3, op4) ->
    println("Found operators: $op1, $op2, $op3, $op4")
  } ?: println("No combination of operators found to achieve the result.")
}

fun findOperators(availableOperators: List<Operator>, operands: List<Int>, expectedResult: Int): List<Operator>? {
  if (operands.size != 5) throw IllegalArgumentException("Exactly 5 operands are required.")
  if (availableOperators.size < 4) throw IllegalArgumentException("At least 4 operators are required.")

  for (op1 in availableOperators) {
    for (op2 in availableOperators) {
      for (op3 in availableOperators) {
        for (op4 in availableOperators) {
          val result = op4.apply(
            op3.apply(
              op2.apply(
                op1.apply(operands[0], operands[1]),
                operands[2]
              ),
              operands[3]
            ),
            operands[4]
          )
          if (result == expectedResult) {
            return listOf(op1, op2, op3, op4)
          }
        }
      }
    }
  }
  return null
}

sealed interface Operator {
  fun apply(left: Int, right: Int): Int
}

object Addition : Operator {
  override fun apply(left: Int, right: Int): Int = left + right
  override fun toString(): String = "+"
}

object Subtraction : Operator {
  override fun apply(left: Int, right: Int): Int = left - right
  override fun toString(): String = "-"
}

object Multiplication : Operator {
  override fun apply(left: Int, right: Int): Int = left * right
  override fun toString(): String = "*"
}

object Division : Operator {
  override fun apply(left: Int, right: Int): Int = left / right
  override fun toString(): String = "/"
}