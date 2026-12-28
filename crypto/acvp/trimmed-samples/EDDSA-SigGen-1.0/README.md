# EDDSA-SigGen-1.0

Trimmed from NIST ACVP-Server, `gen-val/json-files/EDDSA-SigGen-1.0/internalProjection.json`
(commit 3adf0837732eab0f801b387692b2db2166687208): the first three test cases of each group. NIST
work, not subject to copyright in the United States.

There is no `prompt.json` here, unlike in the other directories. The implementation under test
generates the keys, so its answers cannot equal `expectedResults.json`, and a tool that runs every
`prompt.json` below this folder would report a mismatch. `internalProjection.json` holds the
prompt, the answers and the private keys `d` behind them; bc-fips-tools-rust's
`acvp/tests/eddsa.rs` repeats the answers with those keys.
