# Learning 09: Akka Distributed Systems

A beginner-oriented Akka Typed textbook. It teaches actor state ownership, protocols, supervision, Streams/backpressure, event sourcing, Cluster Sharding concepts, failure recovery, observability and deterministic testing.

## License/version note

This repository uses Akka 2.6.21 with Scala 2.13 because it is a common compatibility baseline for existing Akka applications. Before using Akka commercially, review the current Akka licensing terms. Apache Pekko is the Apache-licensed fork and should be evaluated for new projects where licensing requires it.

## Start here

1. [BEGINNER_GUIDE.md](BEGINNER_GUIDE.md)
2. [CODE_INDEX.md](CODE_INDEX.md)
3. [GLOSSARY.md](GLOSSARY.md)
4. [ROADMAP.md](ROADMAP.md)

```bash
./scripts/doctor
./scripts/verify-all
./scripts/run-examples
```

## Chapters

| Chapter | Main question |
|---|---|
| [01 Akka Typed](chapters/01-akka-typed/README.md) | Why does one actor own one state machine? |
| [02 Protocols and state](chapters/02-protocols-state/README.md) | How do messages make valid interactions explicit? |
| [03 Supervision](chapters/03-supervision/README.md) | Who decides restart, stop or escalation? |
| [04 Streams and backpressure](chapters/04-streams-backpressure/README.md) | How does demand prevent uncontrolled upstream production? |
| [05 Persistence](chapters/05-persistence/README.md) | How can events rebuild state after restart? |
| [06 Cluster Sharding](chapters/06-cluster-sharding/README.md) | How is one entity ID assigned one active owner? |
| [07 Failure recovery](chapters/07-failure-recovery/README.md) | When should an outcome be reconciled instead of retried? |
| [08 Observability](chapters/08-observability/README.md) | Which actor/stream signals are operationally useful? |
| [09 Testing](chapters/09-testing/README.md) | How do probes replace sleep-based actor tests? |

## Honest scope

Typed actors, supervision and Streams are executed in tests. Event-sourced behavior and sharding code compiles but multi-node cluster/rebalance and durable journal labs remain later milestones. The default journal is in-memory and loses data on restart.
