# Supplied Akka course coverage

This map combines the Akka actor course with the existing distributed-systems lessons. The course uses Akka Typed 2.6.21 / Scala 2.13.12; it does not mix Classic APIs into the Typed build. Scala syntax and JVM thread prerequisites link to the sibling [Scala Mastery](https://github.com/rishabhtesla/scala-mastery) project.

| Supplied subject | Chapter(s) | Coverage note |
|---|---|---|
| Course orientation, Scala recap, advanced Scala recap, multithreading recap | [10 Actor fundamentals](chapters/10-actor-fundamentals/README.md), Scala Mastery chapters 08–12 | Refreshes the Scala/JVM model before introducing actors. |
| Standard thread-model difficulties and actor model | [10 Actor fundamentals](chapters/10-actor-fundamentals/README.md) | Compares shared memory with actor-owned state. |
| Actor messages, protocols, behavior, changing behavior, runtime, child actors | [01 Akka Typed](chapters/01-akka-typed/README.md), [02 Protocols and state](chapters/02-protocols-state/README.md), [10 Actor fundamentals](chapters/10-actor-fundamentals/README.md) | Typed protocols and next-behavior transitions are compiler-checked. |
| Actor exercises, logging, and configuration | [10 Actor fundamentals](chapters/10-actor-fundamentals/README.md) | Child actor example and local dispatcher config; logging excludes sensitive payloads. |
| TestKit, TestProbes, timed assertions, log interception, synchronous testing | [09 Testing](chapters/09-testing/README.md), [11 TestKit and lifecycle](chapters/11-testkit-and-lifecycle/README.md) | Tests use probes/deadlines; log interception is optional when logs are part of the contract. |
| Start, stop, watch, actor lifecycle | [11 TestKit and lifecycle](chapters/11-testkit-and-lifecycle/README.md) | Includes deterministic termination test. |
| Supervision and optional Backoff Supervisor | [03 Supervision](chapters/03-supervision/README.md), [13 State machines and backoff](chapters/13-state-machines-backoff/README.md) | Typed restart and backoff; persistent state is treated separately. |
| Schedulers and timers | [12 Runtime patterns](chapters/12-runtime-patterns/README.md) | Uses actor-owned timers and tests a bounded response. |
| Routers, dispatchers, and mailboxes | [12 Runtime patterns](chapters/12-runtime-patterns/README.md) | Explains pool/group routing, blocking dispatcher isolation, queue limits and overload behavior. |
| Stashing and Ask pattern | [12 Runtime patterns](chapters/12-runtime-patterns/README.md) | Bounded stash; ask timeout is not cancellation or rollback. |
| Optional finite state machines | [13 State machines and backoff](chapters/13-state-machines-backoff/README.md) | Models the state-machine concept with Typed behaviors; Classic FSM is called out as a separate API. |
| Akka Streams, persistence, sharding, recovery and observability | [04–08 existing chapters](README.md#chapters) | Existing runnable foundation is preserved; multi-node/durable operations remain separately marked. |

The actor code examples compile in the SBT build. The course matrix distinguishes written lesson coverage from infrastructure-heavy multi-node and durable-journal labs.
