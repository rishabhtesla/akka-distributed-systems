# Chapter 06: Cluster Sharding

## Code

- [Chapter example](code/Example.scala)
- `cluster/WalletSharding.scala`
- `cluster.conf`

Cluster Sharding routes entity ID messages so one active entity owns one ID across nodes. This lets `wallet-42` preserve actor-style sequential processing even when the system scales horizontally.

The code initializes sharding. It is not a multi-node test. Rebalance, node leave and split-brain behavior require cluster testkit/runtime and remain explicit roadmap work.

## Break/fix

Create one normal actor per API request. Explain why one wallet can then have multiple concurrent owners.
