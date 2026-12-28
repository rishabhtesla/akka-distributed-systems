# Exercises

1. Add a `Get` request using the typed ask pattern and handle timeout separately from a domain rejection.
2. Schedule one expiration message and cancel it when the item is completed.
3. Stash a read until initialization, then unstash in order; test capacity overflow.
4. Compare `Routers.pool` and `Routers.group` for worker lifecycle/ordering.
5. Configure a blocking dispatcher and a bounded mailbox; demonstrate what happens when the mailbox is full.
