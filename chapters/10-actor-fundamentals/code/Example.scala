package com.rishabh.akka.chapters

import akka.actor.typed.{ActorRef, ActorSystem, Behavior}
import akka.actor.typed.scaladsl.Behaviors

object CourseCounter {
  sealed trait Command
  final case class Add(amount: Int) extends Command
  final case class Read(replyTo: ActorRef[Int]) extends Command
  case object Stop extends Command

  def apply(): Behavior[Command] = Behaviors.setup { context =>
    context.log.info("counter actor started")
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

object ActorFundamentalsExample {
  def main(args: Array[String]): Unit = {
    val system: ActorSystem[CourseCounter.Command] = ActorSystem(CourseCounter(), "course-counter")
    system ! CourseCounter.Add(1)
    system ! CourseCounter.Stop
    system.terminate()
    println("Typed protocol and behavior are compiler-checked; see ActorCourseSpec for deterministic assertions.")
  }
}
