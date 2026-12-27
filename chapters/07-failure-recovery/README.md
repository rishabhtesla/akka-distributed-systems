# Chapter 07: Failure and Recovery

Actor restart, durable replay, retry and reconciliation solve different failures.

| Failure | Safe response |
|---|---|
| Pure local transient bug | supervision restart may work |
| Actor state must survive | persistent event journal/replay |
| Idempotent remote timeout | bounded retry with operation ID |
| Ambiguous non-idempotent timeout | reconciliation |
| Cluster node leave | sharding relocation + persistence |

The chapter example makes ambiguity explicit. Never treat timeout as proof that remote work failed.
