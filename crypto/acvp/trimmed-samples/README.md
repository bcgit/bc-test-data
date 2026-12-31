# Trimmed NIST ACVP sample vector sets

Each directory holds one ACVP vector set as `prompt.json` (the request) and
`expectedResults.json` (NIST's answers), in the layout of the ACVP-Server
`gen-val/json-files` directory. bc-fips-tools-rust's `cargo test` runs them (`acvp/tests/samples.rs`
and the fixture tests next to it) and so can `bc-acvp samples <dir>`.

They are not Bouncy Castle work.

## Attribution

| | |
|---|---|
| Source | NIST ACVP-Server, `gen-val/json-files` |
| Upstream | <https://github.com/usnistgov/ACVP-Server/tree/master/gen-val/json-files> |
| Copyright | NIST work, not subject to copyright in the United States. |

## How they differ from upstream

* **Trimmed.** Most test groups keep only a few test cases, so the whole set runs in seconds under
  `cargo test`. Large data tests (LDT), which hash 1 to 8 GiB per case, are skipped by
  the tests; run them with `bc-acvp samples` on the untrimmed upstream files.
* **The two `LMS-sigVer-*` sets are whole**, byte for byte the upstream files at commit
  `3adf0837732eab0f801b387692b2db2166687208`. Each has a group of LMS_SHA256_M24_H5 with
  LMOTS_SHA256_N24_W1 and one of LMS_SHA256_M24_H10 with LMOTS_SHA256_N24_W2. Upstream's
  `LMS-sigGen-*` sets are in `pqc/crypto/lms/acvp/`: `bc-acvp` has to answer every set here, and
  bc-rust verifies LMS signatures and does not make them.
* **Directory names** are the upstream ones (`<algorithm>-<revision>`, e.g. `SHA2-256-1.0`). A
  directory with an extra suffix holds groups the upstream sample for that algorithm lacks:

  | Directory | Contents | From |
  |---|---|---|
  | `ACVP-AES-CTR-1.0-counter` | CTR counter tests | `crypto/aes_tdes_vectors/AES/ACVP-AES-CTR.4014537` |
  | `ACVP-AES-GCM-1.0-tags` | GCM AAD-only and truncated-tag cases | `crypto/aes_tdes_vectors/GCM/ACVP-AES-GCM.4014542` |
  | `ACVP-AES-KW-1.0-inverse`, `ACVP-AES-KWP-1.0-inverse` | KW / KWP with `kwCipher` `"inverse"` | bc-fips-tools-rust demo-server session |
  | `cSHAKE-*-1.0-hex` | cSHAKE with hex customization strings | bc-fips-tools-rust demo-server session |
  | `KMAC-*-1.0-live` | KMAC with byte-oriented keys and messages | bc-fips-tools-rust demo-server session |

  These are trimmed copies of ACVP sessions NIST graded `passed`, with the server's request as
  `prompt.json` and the accepted answers as `expectedResults.json`. They are not NIST-published
  samples.

## Why a subdirectory

The parent `crypto/acvp/` holds untrimmed sets (XTS, KDF, PBKDF, KDA OneStep). Keeping these in
their own directory lets a test run every set below it without picking those up.
