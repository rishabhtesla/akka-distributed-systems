package com.rishabh.akka.chapters

import akka.actor.typed.ActorSystem
import com.rishabh.akka.persistence.PersistentWallet

/** Chapter 05: starts an event-sourced behavior using local in-memory journal settings. */
object PersistenceExample {
  def main(args: Array[String]): Unit = {
    val system = ActorSystem(PersistentWallet("wallet-1"), "persistence-example")
    system ! PersistentWallet.Credit("operation-1", BigDecimal(10), system.ignoreRef)
    println("sent persisted credit; configure a durable journal before claiming restart durability")
    system.terminate()
  }
}
