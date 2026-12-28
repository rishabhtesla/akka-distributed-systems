# Chapter 10: Actor Fundamentals and Runtime

**Prerequisite:** read [Scala Mastery](https://github.com/rishabhtesla/scala-mastery) through its OOP and JVM-concurrency chapters. This project stays on Akka Typed 2.6.21 and Scala 2.13.12.

## Lesson order

1. Review the thread model: shared heap state requires synchronization, and interleavings can violate invariants.
2. Learn an actor as a stateful behavior that receives one message at a time from a mailbox. An actor is not a thread; dispatchers schedule actors on threads.
3. Define a sealed protocol and `ActorRef[Protocol]`. The receiver chooses the next `Behavior`, making state changes explicit.
4. Use `Behaviors.setup` to access `ActorContext`, log safely, and create child actors. A child is supervised by its parent.
5. Follow a message through send, mailbox, behavior, and reply. Actor confinement protects local state, not database/network side effects.
6. Read `application.conf` for logging and dispatcher selection; assign blocking work to a dedicated dispatcher rather than the default one.

The [runnable example](code/Example.scala) uses a parent and child counter. The implementation and TestKit test are linked from [CODE_INDEX](../../CODE_INDEX.md).

## Exercise

Add a `Reset` message and prove the parent cannot directly mutate the child's state. Then add a second child with a distinct protocol.

## Interview answer

An actor owns its state and processes mailbox messages sequentially. Other components communicate through its typed protocol. The runtime schedules actors on dispatcher threads, so actors are lightweight logical entities, not dedicated operating-system threads.

## Safety boundary

Logging a message does not guarantee it was processed. A restart recreates volatile state; durable state needs persistence. Remote commands still need timeout and idempotency policies.
