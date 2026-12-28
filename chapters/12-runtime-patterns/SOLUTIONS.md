# Solution Notes

Ask uses a temporary reply ref and returns a Future. Choose an explicit timeout; on timeout, query status or use an idempotency key before retrying a command. A single timer is preferable to manually scheduling and managing raw scheduler handles inside an actor.

A stash is local, bounded actor state. Keep initialization order explicit and define overflow behavior. Pool routers create/manage workers; group routers route among refs supplied elsewhere. Dispatcher and mailbox settings affect throughput and overload behavior and must be tested under the intended load.
