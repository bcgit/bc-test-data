# KDF-1.0

Trimmed from NIST ACVP-Server, `gen-val/json-files/KDF-1.0/internalProjection.json` (commit
3adf0837732eab0f801b387692b2db2166687208): one test case for each mode, MAC, place of the counter and
`zeroLengthIv`, with the counter length and the output length varying from one to the next. NIST work,
not subject to copyright in the United States.

Left out are HMAC-SHA-1 and CMAC-TDES, and the cases whose output length or `breakLocation` is not a
whole number of bytes. That leaves no case of CMAC-AES256 with the counter in the middle of the fixed
data.

There is no `prompt.json` here, unlike in the other directories. The implementation under test
chooses the fixed input data, so its answers cannot equal `expectedResults.json`, and a tool that runs
every `prompt.json` below this folder would report a mismatch. `internalProjection.json` holds the
prompt, the answers and the fixed input data behind them; bc-fips-tools-rust's `acvp/tests/kbkdf.rs`
repeats the answers with that data. `breakLocation` and `iv` are there on every test, but mean
something only for the counter in the middle of the fixed data and in feedback mode.
