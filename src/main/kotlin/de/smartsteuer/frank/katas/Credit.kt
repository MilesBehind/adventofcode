package de.smartsteuer.frank.katas

import de.smartsteuer.frank.katas.Credit.computeAllPaymentsUsingFixedRepayment

fun main() {
  val fixedRepayments = computeAllPaymentsUsingFixedRepayment(10_000.euro, 191.euro, InterestRate(0.11)).toList()
  fixedRepayments.forEach { println(it) }
  println("${fixedRepayments.size} payments generated")

  val fixedPayments = Credit.computeAllPaymentsUsingFixedMonthlyPayment(10_000.euro, 191.euro, InterestRate(0.11)).toList()
  fixedPayments.forEach { println(it) }
  println("${fixedPayments.size} payments generated")
  println("sum of all repayments: ${fixedPayments.map { it.repaymentAmount }.fold(Euro.ZERO) { acc, euro -> acc + euro }}")
  println("sum of all interests:  ${fixedPayments.map { it.interestAmount }.fold(Euro.ZERO) { acc, euro -> acc + euro }}")
}

val Int.euro: Euro get () = Euro(this * 100)

data class Euro(val cents: Int) : Comparable<Euro> {
  companion object {
    val ZERO = Euro(0)
    val ONE  = Euro(100)
  }
  constructor(euro: Int, cents: Int = 0) : this(euro * 100 + cents)
  override fun compareTo(other: Euro): Int = cents - other.cents
  operator fun plus(other: Euro): Euro = Euro(cents + other.cents)
  operator fun minus(other: Euro): Euro = Euro(cents - other.cents)
  operator fun times(factor: Int): Euro = Euro(cents * factor)
  operator fun div(factor: Int): Euro = Euro(cents / factor)
  operator fun unaryMinus(): Euro = Euro(-cents)
  override fun toString(): String = "${cents / 100},${(cents % 100).toString().padEnd(2, '0')} €"
}

data class InterestRate(val rate: Double) {
  fun amountPerYear(credit: Euro): Euro = Euro((credit.cents * rate).toInt())
  fun amountPerMonth(credit: Euro): Euro = Euro((credit.cents * rate / 12).toInt())
}

data class CreditPayment(val remainingCreditBeforePayment: Euro, val repaymentAmount: Euro, val interestAmount: Euro)

object Credit {
  fun computeAllPaymentsUsingFixedRepayment(creditAmount: Euro, repaymentPerMonth: Euro, interestRate: InterestRate): Sequence<CreditPayment> =
    generateSequence(CreditPayment(creditAmount, repaymentPerMonth, interestRate.amountPerMonth(creditAmount))) { lastCreditPayment ->
      val amountAfterPayment = lastCreditPayment.remainingCreditBeforePayment - lastCreditPayment.repaymentAmount
      if (amountAfterPayment <= Euro.ZERO) null else CreditPayment(amountAfterPayment,
                                                                   repaymentPerMonth.coerceAtMost(amountAfterPayment),
                                                                   interestRate.amountPerMonth(amountAfterPayment))
    }

  fun computeAllPaymentsUsingFixedMonthlyPayment(creditAmount: Euro, paymentPerMonth: Euro, interestRate: InterestRate): Sequence<CreditPayment> =
    interestRate.amountPerMonth(creditAmount).let { firstInterestAmount ->
      generateSequence(CreditPayment(creditAmount, paymentPerMonth - firstInterestAmount, firstInterestAmount)) { lastCreditPayment ->
        val amountAfterPayment = lastCreditPayment.remainingCreditBeforePayment - lastCreditPayment.repaymentAmount
        val nextInterestAmount = interestRate.amountPerMonth(amountAfterPayment)
        if (amountAfterPayment <= Euro.ZERO) null else CreditPayment(amountAfterPayment,
                                                                     (paymentPerMonth - nextInterestAmount).coerceAtMost(amountAfterPayment),
                                                                     nextInterestAmount)
      }
    }
}