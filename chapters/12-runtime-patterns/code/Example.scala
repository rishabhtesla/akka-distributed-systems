package com.rishabh.akka.chapters

import akka.actor.typed.{ActorRef, Behavior}
import akka.actor.typed.scaladsl.Behaviors
import scala.concurrent.duration._

object TimedReplyActor {
  sealed trait Command
  final case class Start(replyTo: ActorRef[String]) extends Command
  private case object Tick extends Command

  def apply(): Behavior[Command] = Behaviors.withTimers { timers =>
    Behaviors.receiveMessage {
      case Start(replyTo) =>
        timers.startSingleTimer(Tick, Tick, 50.millis)
        waiting(replyTo)
      case Tick => Behaviors.same
    }
  }

  private def waiting(replyTo: ActorRef[String]): Behavior[Command] = Behaviors.receiveMessage {
    case Tick =>
      replyTo ! "tick"
      Behaviors.stopped
    case Start(_) => Behaviors.same
  }
}

object StashedCounter {
  sealed trait Command
  final case class Increment(amount: Int) extends Command
  final case class Read(replyTo: ActorRef[Int]) extends Command
  case object Initialize extends Command

  def apply(): Behavior[Command] = Behaviors.withStash(10) { stash =>
    def active(value: Int): Behavior[Command] = Behaviors.receiveMessage {
      case Increment(amount) => active(value + amount)
      case Read(replyTo) =>
        replyTo ! value
        Behaviors.same
      case Initialize => Behaviors.same
    }

    Behaviors.receiveMessage {
      case Initialize => stash.unstashAll(active(0))
      case command =>
        stash.stash(command)
        Behaviors.same
    }
  }
}

object RuntimePatternsExample {
  def main(args: Array[String]): Unit = {
    println("See ActorCourseSpec for deterministic timer, stash, and lifecycle tests.")
  }
}
