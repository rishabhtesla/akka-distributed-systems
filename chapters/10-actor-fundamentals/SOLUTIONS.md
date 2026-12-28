# Solution Notes

The parent should send commands through each child's `ActorRef`; it must not hold or mutate the child's internal state. A protocol is the complete set of accepted commands and replies. Use distinct protocol types when children have different responsibilities.

A dispatcher is an execution resource shared by actors. Blocking an actor can occupy a dispatcher thread and delay unrelated actors, so isolate unavoidable blocking calls and bound that pool.
