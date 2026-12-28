# Beginner Guide: How Akka Works

## Actor mental model

An actor is not a thread. It is a state machine that processes one message at a time from its mailbox.

```text
message -> mailbox -> actor behavior -> next behavior/state
```

Because one actor handles one message at a time, its internal state is not shared directly with callers. Callers communicate only through typed messages.

## First source order

1. `WalletActor.scala` and `WalletActorSpec.scala` for typed protocols and state ownership.
2. `CourseActors.scala` and `ActorCourseSpec.scala` for parent/child communication.
3. `TimerAndStashActors.scala` for timers and deferred messages.
4. `UnstableWorker.scala` and `SupervisionSpec.scala` for restart semantics.
5. `BackpressurePipeline.scala` for stream demand.
6. `PersistentWallet.scala` and `WalletSharding.scala` for persistence and distributed ownership.
7. [COURSE_COVERAGE.md](COURSE_COVERAGE.md) for the supplied Akka course-topic map.

## Key terms

- **Protocol:** all messages an actor accepts.
- **Behavior:** how actor handles current messages.
- **ActorRef:** typed address for sending one protocol's messages.
- **Mailbox:** queue of messages waiting for actor processing.
- **Supervision:** parent policy for child failure.
- **Backpressure:** downstream demand limits upstream production.
- **Persistence:** events saved and replayed to rebuild state.
- **Sharding:** one entity ID maps to one active actor across cluster nodes.

## Important warnings

- Actor confinement removes shared-memory races inside an actor. It does not make remote requests idempotent.
- Restart resets memory state unless persistence rebuilds it.
- A stream is not automatically durable messaging.
- A local actor test is not proof of multi-node cluster recovery.
