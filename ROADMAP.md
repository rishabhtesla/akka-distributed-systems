# Akka Roadmap

## Written course coverage

- [x] Scala/JVM thread-model prerequisite and actor-model explanation
- [x] Typed protocols, behavior changes, child actors, logging and configuration
- [x] TestKit, probes, timed assertions, synchronous behavior tests, stop/watch/lifecycle
- [x] Ask/timeouts, timers, stash, routers, dispatchers, and mailboxes
- [x] Supervision, typed state machines, and restart-with-backoff
- [x] Existing Streams/backpressure, persistence, sharding, failure recovery, and observability chapters
- [x] Exercises, solutions, interview answers, and five-minute reviews

See [COURSE_COVERAGE.md](COURSE_COVERAGE.md) for the full source-topic crosswalk.

## Runnable foundation

- [x] Typed actor protocol and actor-owned state
- [x] Duplicate operation ID handling
- [x] Supervision restart semantics
- [x] Akka Streams flow and test
- [x] Child actor, single timer, bounded stash, and lifecycle examples/tests
- [x] Event-sourced behavior source
- [x] Cluster Sharding bootstrap source
- [x] Actor/stream TestKit examples

## Runnable labs still to build

- [ ] Ask-pattern success/timeout tests and idempotent command retry lab
- [ ] Pool/group router and custom dispatcher/mailbox examples
- [ ] TestKit log interception and BehaviorTestKit examples
- [ ] Persistence testkit, durable journal, and snapshot strategy
- [ ] Multi-node cluster testkit, shard rebalance, and network partition/split-brain lab
- [ ] OpenTelemetry/Metrics integration
- [ ] Apache Pekko migration comparison

The typed state-machine chapter explains the optional FSM topic without mixing Akka Classic FSM APIs into the Typed build. Akka 2.6.21 is retained; review current licensing terms before commercial use.
