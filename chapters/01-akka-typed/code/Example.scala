package com.rishabh.akka.chapters

import akka.actor.typed.ActorSystem
import com.rishabh.akka.actors.WalletActor

/** Chapter 01 runnable actor example. */
object TypedActorExample {
  def main(args: Array[String]): Unit = {
    val system = ActorSystem(WalletActor(), "typed-wallet-example")
    // An ActorSystem is the root supervisor and runtime for actors.
    system ! WalletActor.Credit("operation-1", BigDecimal(10), system.ignoreRef)
    println("sent one typed command; inspect WalletActor.scala for state transition")
    system.terminate()
  }
}
