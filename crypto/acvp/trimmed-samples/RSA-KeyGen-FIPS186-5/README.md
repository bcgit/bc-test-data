# RSA-KeyGen-FIPS186-5

Trimmed from NIST ACVP-Server, `gen-val/json-files/RSA-KeyGen-FIPS186-5/internalProjection.json`
(commit 3adf0837732eab0f801b387692b2db2166687208): the test group of the probable primes of FIPS 186-5
Appendix A.1.3. NIST work, not subject to copyright in the United States.

There is no `prompt.json` here, unlike in the other directories. The implementation under test
generates the keys, so its answers cannot equal `expectedResults.json`, and a tool that runs every
`prompt.json` below this folder would report a mismatch. bc-fips-tools-rust's `acvp/tests/rsa.rs`
compares the form of its own answers with these.
