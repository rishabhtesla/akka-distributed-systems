package com.rishabh.akka.streams

import akka.NotUsed
import akka.stream.scaladsl.Flow

/**
 * Akka Streams expresses demand propagation: downstream pulls elements and the
 * upstream is not allowed to emit beyond configured buffers/demand.
 */
object BackpressurePipeline {
  def multiplyByTwo: Flow[Int, Int, NotUsed] =
    Flow[Int].map { value =>
      // This stage is stateless and synchronous, so it preserves one input to
      // one output. A slow downstream automatically slows upstream demand.
      value * 2
    }
}
