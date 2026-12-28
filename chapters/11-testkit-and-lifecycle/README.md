# Chapter 11: TestKit, Probes and Actor Lifecycle

**Goal:** test actor messages and lifecycle without sleeps or timing assumptions.

## Lesson order

1. `ActorTestKit` creates a test system and spawns a behavior. A `TestProbe[T]` acts as a deterministic sender/receiver for protocol `T`.
2. Use `expectMessage`, `expectMessageType`, and `expectNoMessage` to assert protocol behavior. Put time bounds around asynchronous assertions.
3. Use `BehaviorTestKit` for synchronous behavior effects where no real actor runtime is needed; use actor TestKit for scheduling, supervision and interactions.
4. Use `watch` and `expectTerminated` to test stop behavior. A stopped actor's `ActorRef` should not be treated as a restartable service endpoint.
5. Test child creation through parent messages; do not inspect private child state.
6. Intercept logs only when the log event is part of the requirement. Do not make every test depend on incidental wording.

Run `sbt test` and inspect [ActorCourseSpec](../../src/test/scala/com/rishabh/akka/actors/ActorCourseSpec.scala). Existing `WalletActorSpec` and `SupervisionSpec` remain the first examples.

## Exercise

Add a probe-based test for a timer message and a lifecycle test for a child. Remove `Thread.sleep` from any test you add.

## Interview answer

Test probes provide explicit synchronization through messages and deadlines. Timed assertions bound failure time; they do not make an unreliable test deterministic if it still depends on sleeping.
