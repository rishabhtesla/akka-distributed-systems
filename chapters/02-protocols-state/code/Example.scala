package com.rishabh.akka.chapters

import akka.actor.typed.ActorSystem
import akka.actor.typed.scaladsl.Behaviors

/** Chapter 02: protocol messages define what callers may ask an actor to do. */
object ProtocolExample {
  sealed trait Command
  final case class Add(value: Int) extends Command
  final case class Read(replyTo: akka.actor.typed.ActorRef[Int]) extends Command

  def counter(total: Int): akka.actor.typed.Behavior[Command] = Behaviors.receiveMessage {
    case Add(value) =>
      // Returning a new behavior makes next state explicit; actor code does not
      // expose a shared mutable counter to arbitrary caller threads.
      counter(total + value)
    case Read(replyTo) =>
      replyTo ! total
      Behaviors.same
  }

  def main(args: Array[String]): Unit = {
    val system = ActorSystem(counter(0), "protocol-example")
    system ! Add(5)
    println("sent Add(5); state remains actor-owned")
    system.terminate()
  }
}
