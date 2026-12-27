# Solution Notes

Events must be immutable facts. State transition function must be deterministic because replay invokes it repeatedly. Snapshot is optimization; event journal remains source of truth unless retention policy says otherwise.
