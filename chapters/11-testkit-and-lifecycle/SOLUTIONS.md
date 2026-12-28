# Solution Notes

Use one probe per protocol type. Send the command, then assert the exact response. `within` sets a maximum test duration; `expectMessage` still waits for the actual protocol event. For termination, call `probe.watch(ref)`, send the actor's Stop command, then `probe.expectTerminated(ref)`.
