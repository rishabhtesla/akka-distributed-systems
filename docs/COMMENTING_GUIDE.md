# Commenting Guide

Comments explain ownership, message ordering, failure policy and persistence semantics.

Good:

```scala
// A duplicate operation ID returns the original state rather than applying the
// credit twice after a caller retries an uncertain request.
```

Avoid explaining obvious actor syntax. Explain why the actor should own a state transition or why a restart loses state.
