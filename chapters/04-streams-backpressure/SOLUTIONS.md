# Solution Notes

Use mapAsync for I/O stages and make parallelism explicit. Buffer only where needed and select overflow policy based on whether loss, rejection or backpressure is acceptable.
