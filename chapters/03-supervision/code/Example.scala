package com.rishabh.akka.chapters

import akka.actor.typed.{ActorSystem, SupervisorStrategy}
import akka.actor.typed.scaladsl.Behaviors
import com.rishabh.akka.actors.UnstableWorker

/** Chapter 03: a parent policy decides what controlled actor failure means. */
object SupervisionExample {
  def main(args: Array[String]): Unit = {
    val behavior = Behaviors.supervise(UnstableWorker()).onFailure[IllegalStateException](SupervisorStrategy.restart)
    val system = ActorSystem(behavior, "supervision-example")
    system ! UnstableWorker.FailNow
    // Restart recreates actor behavior; non-persistent state resets.
    println("sent controlled failure; restart policy is owned by parent")
    system.terminate()
  }
}
