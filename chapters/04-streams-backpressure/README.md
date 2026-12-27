# Chapter 04: Streams and Backpressure

## Code

- [Chapter example](code/Example.scala)
- `streams/BackpressurePipeline.scala`
- `BackpressurePipelineSpec.scala`

Akka Streams are graphs of stages. Downstream demand drives upstream emission. A slow sink does not require manually sleeping a producer; demand and buffers define flow.

`multiplyByTwo` is a stateless Flow. The test verifies transformation. Later chapters add async boundaries, materialized values, bounded buffers and overflow strategies.

## Break/fix

Use an unbounded queue around a slow consumer. Explain memory growth and latency collapse.
