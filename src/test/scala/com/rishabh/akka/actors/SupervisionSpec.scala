package com.rishabh.akka.actors

import akka.actor.testkit.typed.scaladsl.ScalaTestWithActorTestKit
import akka.actor.typed.SupervisorStrategy
import akka.actor.typed.scaladsl.Behaviors
import org.scalatest.wordspec.AnyWordSpecLike

class SupervisionSpec extends ScalaTestWithActorTestKit with AnyWordSpecLike {
  "Supervision" should {
    "restart an actor and therefore reset non-persistent state" in {
      val worker = spawn(Behaviors.supervise(UnstableWorker()).onFailure[IllegalStateException](SupervisorStrategy.restart))
      val probe = createTestProbe[Int]()

      worker ! UnstableWorker.Increment(probe.ref)
      probe.expectMessage(1)
      worker ! UnstableWorker.FailNow
      worker ! UnstableWorker.Increment(probe.ref)

      // Restart constructs UnstableWorker from its initial behavior, so count is
      // zero again. Persistence is required when state must survive restart.
      probe.expectMessage(1)
    }
  }
}
