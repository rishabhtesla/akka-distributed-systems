# Chapter 08: Observability

Useful Akka signals include:

- Actor restart/stop counts.
- Mailbox depth or queue delay, with care for metric cardinality.
- Stream throughput, buffer pressure and failures.
- Persistence recovery duration/event count.
- Shard count, rebalance duration and unreachable nodes.

Entity IDs belong in structured logs/traces, not metric labels. Actor path/entity type is often a bounded metric dimension; individual wallet ID is not.

## Break/fix

Use entity ID as metrics tag. Explain unbounded series/cardinality risk.
