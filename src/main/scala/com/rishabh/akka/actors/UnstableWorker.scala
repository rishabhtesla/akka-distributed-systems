package com.rishabh.akka.actors

import akka.actor.typed.{ActorRef, Behavior}
import akka.actor.typed.scaladsl.Behaviors

/** Demonstrates that supervision restarts actor state unless it is persisted externally. */
object UnstableWorker {
  sealed trait Command
  final case class Increment(replyTo: ActorRef[Int]) extends Command
  case object FailNow extends Command

  def apply(): Behavior[Command] = running(0)

  private def running(count: Int): Behavior[Command] = Behaviors.receiveMessage {
    case Increment(replyTo) =>
      val next = count + 1
      replyTo ! next
      running(next)
    case FailNow =>
      // Supervision policy belongs outside this behavior. The actor describes
      // failure; its parent decides restart, stop, resume, or escalation.
      throw new IllegalStateException("controlled failure")
  }
}
