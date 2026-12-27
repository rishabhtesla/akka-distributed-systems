package com.rishabh.akka.chapters

/** Chapter 08: names and IDs should make actor behavior observable in logs/metrics. */
object ObservabilityExample {
  final case class ActorMetric(actorType: String, entityId: String, mailboxDepth: Int)

  def main(args: Array[String]): Unit = {
    // Entity IDs belong in logs/traces. Avoid unbounded entity IDs as metric labels
    // in production metrics systems because high cardinality exhausts resources.
    println(ActorMetric("PersistentWallet", "wallet-42", mailboxDepth = 0))
  }
}
