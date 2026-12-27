# Solution Notes

Use a bounded queue/set or persist events for unbounded recovery. Protocol responses should make duplicate, rejection and success distinguishable so callers can choose retry/reconciliation behavior.
