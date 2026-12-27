# Akka Glossary

## Actor confinement

Only one actor processes its own mutable state. Other actors cannot directly modify it.

## Supervision

A parent strategy deciding what happens after child failure: restart, stop, resume or escalate.

## Backpressure

Downstream demand controls upstream emission, preventing an unbounded producer from overwhelming a slower consumer.

## Event sourcing

Persist domain events and rebuild current state by replaying them.

## Cluster Sharding

Route messages for one entity ID to one active entity actor across cluster nodes.

## Split brain

Cluster partition where both sides believe they are alive. Resolution policy must prevent conflicting owners.
