package com.rishabh.akka.chapters

import akka.actor.typed.{ActorRef, Behavior, SupervisorStrategy}
import akka.actor.typed.scaladsl.Behaviors
import com.rishabh.akka.actors.UnstableWorker
import scala.concurrent.duration._

object TypedOrderStateMachine {
  sealed trait State
  case object Created extends State
  case object Reserved extends State
  case object Approved extends State
  final case class Rejected(reason: String) extends State

  sealed trait Command
  final case class Reserve(replyTo: ActorRef[State]) extends Command
  final case class Approve(replyTo: ActorRef[State]) extends Command

  def created(): Behavior[Command] = Behaviors.receiveMessage {
    case Reserve(replyTo) =>
      replyTo ! Reserved
      reserved()
    case Approve(replyTo) =>
      replyTo ! Rejected("cannot approve before reservation")
      Behaviors.same
  }

  private def reserved(): Behavior[Command] = Behaviors.receiveMessage {
    case Approve(replyTo) =>
      replyTo ! Approved
      Behaviors.stopped
    case Reserve(replyTo) =>
      replyTo ! Rejected("already reserved")
      Behaviors.same
  }
}

object BackoffWorkerExample {
  def supervised: Behavior[UnstableWorker.Command] =
    Behaviors.supervise(UnstableWorker()).onFailure[IllegalStateException](
      SupervisorStrategy.restartWithBackoff(200.millis, 2.seconds, 0.2)
    )
}

object StateMachinesBackoffExample {
  def main(args: Array[String]): Unit = {
    println("Typed state transitions and restart-with-backoff are compiler-checked examples.")
  }
}
