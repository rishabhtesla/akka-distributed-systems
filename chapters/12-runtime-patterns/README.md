# Chapter 12: Ask, Timers, Stash, Routers and Runtime Configuration

## Lesson order

1. Use `ask` when a caller needs a response. Set a timeout and scheduler, handle `Future` failure, and remember a timed-out actor may still process the command.
2. Use a scheduler for one-off delayed work and `Behaviors.withTimers` for actor-owned recurring/single timers. Cancel timers when behavior/lifecycle requires it.
3. Use a bounded stash only to defer messages until a precondition is met. Overflow is a failure; do not use a stash as an unbounded queue.
4. Use pool routers to distribute work to a fixed set of workers and group routers to route to existing refs. Decide how ordering and worker failure affect the contract.
5. Select dispatchers deliberately: default for nonblocking actor work; a bounded blocking dispatcher for unavoidable blocking I/O. Configure throughput and pool size from workload evidence.
6. Configure mailboxes when a queue policy is required. Default mailboxes are generally unbounded; a bounded mailbox may reject messages, so callers need a failure policy.

The code directory contains timer and stash examples. See the runtime configuration example in [`src/main/resources/application.conf`](../../src/main/resources/application.conf). Run `../../scripts/run-chapter 12-runtime-patterns`.

## Exercise

Use a timer to expire a reservation, then test cancellation. Add a bounded stash and test the overflow case. Compare a pool router to a group router using the same worker protocol.

## Interview answer

`ask` is request/reply over an asynchronous message protocol. Its timeout means the caller stopped waiting, not that the actor rolled back. A timer schedules a message; a stash defers a bounded set; a router selects workers; a dispatcher supplies execution threads.
