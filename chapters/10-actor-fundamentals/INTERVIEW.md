# Interview Revision

- An actor processes one message at a time, so its own state can be confined without locks.
- An `ActorRef[T]` is a typed capability to send messages of protocol `T`; it is not direct access to the actor's state.
- A dispatcher schedules actors on threads. Many actors share dispatcher threads.
- Parent-child lifecycle and supervision are related: the parent owns policy for child failures.
- Actor confinement does not make a remote side effect atomic or idempotent.
