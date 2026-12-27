# Solution Notes

Keep retry count/deadline bounded. Reconciliation asks the authoritative remote system for operation ID outcome. Event replay restores local state; it does not determine remote side effect status without an integration record.
