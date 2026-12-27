# Chapter 02: Protocols and State

A protocol is a sealed command hierarchy. Replies use a separate sealed hierarchy. This makes request/reply behavior visible before code runs.

`WalletActor` carries state by returning a next behavior. The invariant is balance equals sum of accepted unique credits. Duplicate operation IDs return existing balance without repeating effect.

## Break/fix

Remove processed operation IDs. Send same Credit twice and observe retry becomes duplicate business effect.
