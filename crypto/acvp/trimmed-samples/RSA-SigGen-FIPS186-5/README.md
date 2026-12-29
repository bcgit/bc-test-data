# RSA-SigGen-FIPS186-5

Trimmed from NIST ACVP-Server, `gen-val/json-files/RSA-SigGen-FIPS186-5/internalProjection.json`
(commit 3adf0837732eab0f801b387692b2db2166687208): the ten test groups, whole, whose combination of
signature type, modulus size, hash, mask generation function and salt length bc-fips-tools-rust
supports. NIST work, not subject to copyright in the United States.

There is no `prompt.json` here, unlike in the other directories. The implementation under test
generates the keys, so its answers cannot equal `expectedResults.json`, and a tool that runs every
`prompt.json` below this folder would report a mismatch. NIST does not publish the private keys;
bc-fips-tools-rust's `acvp/tests/rsa.rs` verifies the signatures with the public ones.
