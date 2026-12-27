# Solution Notes

Entity ID must be stable business identity. Persistence ID should include entity type plus ID. Passivation frees memory for inactive entities but commands must reactivate safely. Multi-node tests prove ownership/rebalance rather than local compilation.
