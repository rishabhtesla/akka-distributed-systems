package com.rishabh.akka.chapters

/** Chapter 07: failure state model used before choosing restart or reconciliation. */
object FailureRecoveryExample {
  sealed trait Outcome
  case object Recovered extends Outcome
  case object RequiresReconciliation extends Outcome

  def afterTimeout(remoteMayHaveCommitted: Boolean): Outcome =
    // A timeout cannot prove remote failure. When remote commit is possible,
    // reconciliation is safer than blindly retrying a non-idempotent command.
    if (remoteMayHaveCommitted) RequiresReconciliation else Recovered

  def main(args: Array[String]): Unit = println(afterTimeout(remoteMayHaveCommitted = true))
}
