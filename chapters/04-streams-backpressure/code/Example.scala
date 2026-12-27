package com.rishabh.akka.chapters

import akka.actor.ActorSystem
import akka.stream.scaladsl.{Sink, Source}
import com.rishabh.akka.streams.BackpressurePipeline

import scala.concurrent.Await
import scala.concurrent.duration._

/** Chapter 04: a small materialized stream pipeline. */
object StreamsExample {
  def main(args: Array[String]): Unit = {
    implicit val system: ActorSystem = ActorSystem("streams-example")
    val result = Source(1 to 4).via(BackpressurePipeline.multiplyByTwo).runWith(Sink.seq)
    println(Await.result(result, 2.seconds))
    system.terminate()
  }
}
