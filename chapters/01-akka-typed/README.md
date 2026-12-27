# Chapter 01: Akka Typed

## Code

- [Chapter example](code/Example.scala)
- `src/main/scala/.../actors/WalletActor.scala`
- `WalletActorSpec.scala`

Akka Typed gives every ActorRef a message protocol. `WalletActor` accepts only Credit and GetBalance commands, so invalid messages fail at compile time rather than becoming stringly typed runtime cases.

Actor state belongs to one behavior. The actor processes mailbox messages sequentially, which removes direct shared-state races inside this actor.

## Break/fix

Expose a mutable balance object outside WalletActor. Explain why actor confinement is lost.
