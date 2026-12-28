# Solution Notes

Represent each state with a separate behavior or an explicit ADT plus a transition function. Tests should assert both emitted replies and the next accepted command set. For a transient worker, use a minimum/maximum delay and random factor; stop or escalate for failures that cannot recover by restarting.
