package com.rishabh.akka.actors

import akka.actor.typed.{ActorRef, Behavior}
import akka.actor.typed.scaladsl.Behaviors

/** Small Typed protocol used by the expanded actor-foundations lessons. */
object CourseCounter {
  sealed trait Command
  final case class Add(amount: Int) extends Command
  final case class Read(replyTo: ActorRef[Int]) extends Command
  case object Stop extends Command

  def apply(): Behavior[Command] = Behaviors.setup { context =>
    context.log.info("course counter started")
    def active(value: Int): Behavior[Command] = Behaviors.receiveMessage {
      case Add(amount) => active(value + amount)
      case Read(replyTo) =>
        replyTo ! value
        Behaviors.same
      case Stop => Behaviors.stopped
    }
    active(0)
  }
}

/** Parent owns the child reference and communicates only via its protocol. */
object CourseParent {
  sealed trait Command
  final case class AddToChild(amount: Int) extends Command
  final case class ReadChild(replyTo: ActorRef[Int]) extends Command

  def apply(): Behavior[Command] = Behaviors.setup { context =>
    val child = context.spawn(CourseCounter(), "counter-child")
    Behaviors.receiveMessage {
      case AddToChild(amount) =>
        child ! CourseCounter.Add(amount)
        Behaviors.same
      case ReadChild(replyTo) =>
        child ! CourseCounter.Read(replyTo)
        Behaviors.same
    }
  }
}
