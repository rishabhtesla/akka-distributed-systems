# Interview Revision

- `TestProbe[T]` is a typed actor-like endpoint for deterministic test messaging.
- Prefer message-based synchronization to `Thread.sleep`.
- `BehaviorTestKit` tests synchronous effects; actor TestKit exercises real scheduling and lifecycle.
- `watch` observes termination. It does not assert that a replacement actor is automatically created.
- Timed assertions bound a test; they do not turn a race into a guarantee.
