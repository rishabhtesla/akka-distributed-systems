package com.rishabh.akka.streams

import akka.actor.ActorSystem
import akka.stream.scaladsl.{Sink, Source}
import org.scalatest.BeforeAndAfterAll
import org.scalatest.concurrent.ScalaFutures
import org.scalatest.wordspec.AnyWordSpecLike

import scala.concurrent.duration._

class BackpressurePipelineSpec extends AnyWordSpecLike with ScalaFutures with BeforeAndAfterAll {
  implicit val system: ActorSystem = ActorSystem("BackpressurePipelineSpec")
  implicit override val patienceConfig: PatienceConfig = PatienceConfig(3.seconds, 50.millis)

  override def afterAll(): Unit = system.terminate()

  "BackpressurePipeline" should {
    "preserve one input to one transformed output" in {
      assert(Source(1 to 4).via(BackpressurePipeline.multiplyByTwo).runWith(Sink.seq).futureValue == Seq(2, 4, 6, 8))
    }
  }
}
