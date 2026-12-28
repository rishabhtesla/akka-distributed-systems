# Chapter 13: State Machines and Backoff Supervision

## Typed actor state machines

A finite-state machine has a state set, accepted events, transition function, and invariants. In Akka Typed, model it as behaviors and sealed commands/replies: a transition returns the next behavior. Keep state transitions explicit and reject messages invalid in the current state.

The source course's optional FSM lessons often use Akka Classic's FSM API. This repository uses Akka Typed, so learn the state-machine idea with behaviors rather than mixing Classic and Typed APIs in one build.

## Backoff supervision

Restarting immediately can create a tight failure loop. Typed `SupervisorStrategy.restartWithBackoff` adds a bounded increasing delay and jitter. Use it only for failures that are plausibly transient; permanent configuration/data failures need a different response. Persistence is still required if state must survive actor restart.

Run `../../scripts/run-chapter 13-state-machines-backoff`. The existing [supervision chapter](../03-supervision/README.md) demonstrates restart semantics.

## Exercise

Model an order as `Created -> Reserved -> Approved` with a terminal `Rejected` state. Reject invalid transitions. Supervise an unstable child with a backoff range and test that it restarts without a hot loop.

## Interview answer

A typed state machine makes legal states and transitions visible in the behavior. Backoff limits restart pressure; it does not fix the cause or persist actor state.
