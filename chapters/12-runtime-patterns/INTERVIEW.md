# Interview Revision

- `ask` returns a Future and can time out; timeout is not cancellation or rollback.
- `Behaviors.withTimers` ties timer lifecycle to actor behavior and avoids leaking scheduler tasks.
- Stash is a bounded, temporary deferral mechanism; it is not durable storage.
- Pool and group routers differ in worker ownership and membership.
- Dispatchers control execution resources; mailboxes control queued messages. A bounded queue needs an overload policy.
