package com.rishabh.akka.chapters

/** Chapter 09: tests use ActorTestKit probes instead of sleep-based assertions. */
object TestingExample {
  def main(args: Array[String]): Unit = {
    println("See WalletActorSpec: probes assert messages deterministically without Thread.sleep.")
  }
}
