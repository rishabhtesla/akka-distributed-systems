package com.rishabh.akka.actors

import akka.actor.testkit.typed.scaladsl.ScalaTestWithActorTestKit
import akka.actor.typed.Terminated
import org.scalatest.wordspec.AnyWordSpecLike
import scala.concurrent.duration._

class ActorCourseSpec extends ScalaTestWithActorTestKit with AnyWordSpecLike {
  "parent and child actors" should {
    "communicate through typed messages and preserve sender order" in {
      val parent = spawn(CourseParent())
      val probe = createTestProbe[Int]()

      parent ! CourseParent.AddToChild(7)
      parent ! CourseParent.ReadChild(probe.ref)
      probe.expectMessage(7)
    }
  }

  "timer and stash actors" should {
    "deliver a scheduled message within a bounded assertion" in {
      val timer = spawn(TimedReplyActor())
      val probe = createTestProbe[String]()
      timer ! TimedReplyActor.Start(probe.ref)
      probe.within(1.second) {
        probe.expectMessage("tick")
      }
    }

    "replay stashed commands after initialization" in {
      val actor = spawn(StashedCounter())
      val probe = createTestProbe[Int]()
      actor ! StashedCounter.Increment(4)
      actor ! StashedCounter.Read(probe.ref)
      actor ! StashedCounter.Initialize
      probe.expectMessage(4)
    }

    "stop and report actor termination" in {
      val actor = spawn(CourseCounter())
      val probe = createTestProbe[Terminated]()
      actor ! CourseCounter.Stop
      probe.expectTerminated(actor)
    }
  }
}
