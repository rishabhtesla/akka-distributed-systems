# Chapter 05: Persistence

## Code

- [Chapter example](code/Example.scala)
- `persistence/PersistentWallet.scala`
- `application.conf`

Event sourcing persists facts such as `Credited`, then rebuilds state by replay. PersistentWallet also persists processed operation IDs through event replay, making duplicate handling recoverable when journal is durable.

The default journal is in-memory for local compilation and loses state on process restart. This is intentionally documented. A durable journal and persistence testkit are next milestones.

## Break/fix

Persist only balance snapshot but not operation IDs. Explain why duplicate credits can return after restart.
