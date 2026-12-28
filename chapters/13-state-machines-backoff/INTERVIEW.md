# Interview Revision

- An FSM has explicit states, events, transitions, and invalid-transition behavior.
- Akka Typed models state changes by returning a new `Behavior`; Akka Classic FSM APIs are a separate API family.
- Restart-with-backoff limits restart storms but does not persist memory or repair a permanent fault.
- Supervision policy belongs to a parent; the child behavior should not silently decide its own recovery policy.
