# NIST ACVP sample vector sets for LMS signature generation

`LMS-sigGen-1.0` and `LMS-sigGen-SP800-208` of the NIST ACVP-Server, each as `prompt.json` (the
messages) and `expectedResults.json` (NIST's public keys and signatures, all of them valid). They
are whole, byte for byte the upstream files at commit `3adf0837732eab0f801b387692b2db2166687208`.
They are not Bouncy Castle work.

| | |
|---|---|
| Source | NIST ACVP-Server, `gen-val/json-files` |
| Upstream | <https://github.com/usnistgov/ACVP-Server/tree/master/gen-val/json-files> |
| Copyright | NIST work, not subject to copyright in the United States. |

Each set has a group of LMS_SHA256_M24_H5 with LMOTS_SHA256_N24_W1 and one of LMS_SHA256_M24_H10
with LMOTS_SHA256_N24_W2.

They are here for a verifier to check, and not in `crypto/acvp/trimmed-samples/`, because that
directory holds the sets bc-fips-tools-rust's `bc-acvp` answers. bc-rust verifies LMS signatures and
does not make them, so `bc-acvp` cannot answer these. The `LMS-sigVer-*` sets are there. Upstream's
`LMS-keyGen-1.0` holds no signatures and is in neither place.
