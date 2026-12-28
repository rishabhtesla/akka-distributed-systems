# Exercises

1. Add a typed `Reset` command and test the state transition.
2. Create a parent that spawns two children and routes separate protocol messages to each.
3. Add a startup log and a stop log. Ensure neither logs credentials or full sensitive payloads.
4. Configure a blocking dispatcher and explain why it is separate from the default dispatcher.
5. Break actor confinement by sharing a mutable field with a caller; explain and repair the ownership violation.
