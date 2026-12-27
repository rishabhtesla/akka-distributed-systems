package com.rishabh.akka.chapters

import akka.actor.typed.ActorSystem
import com.rishabh.akka.cluster.WalletSharding

/** Chapter 06: cluster-sharding bootstrap; requires cluster provider configuration. */
object ShardingExample {
  def main(args: Array[String]): Unit = {
    println("Run this only with cluster.conf and a multi-node setup; see WalletSharding.scala")
    // The source is intentionally not started with local provider because cluster
    // behavior needs a real cluster runtime, not a misleading local simulation.
  }
}
