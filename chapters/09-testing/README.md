# Chapter 09: Testing Akka

## Code

- `WalletActorSpec.scala`
- `SupervisionSpec.scala`
- `BackpressurePipelineSpec.scala`

ActorTestKit probes send and expect typed messages deterministically. Do not use `Thread.sleep` to wait for an actor: it creates timing-sensitive tests and hides failures.

Stream tests materialize a finite source and assert output. Later work adds persistence testkit and multi-node cluster testkit.

## Break/fix

Replace probe.expectMessage with sleep then assertion. Run repeatedly and explain nondeterminism.
