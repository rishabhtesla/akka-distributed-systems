# Chapter 03: Supervision

Supervision belongs to a parent. The child reports/throws a failure; parent policy chooses restart, stop, resume or escalation.

The test proves restart resets UnstableWorker counter. This is correct for transient stateless worker behavior but dangerous for important state unless persistence rebuilds it.

## Break/fix

Use restart for a non-persistent payment actor and explain why accepted operations disappear after failure.
