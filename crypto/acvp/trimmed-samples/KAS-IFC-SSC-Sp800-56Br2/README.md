# KAS-IFC-SSC-Sp800-56Br2

Trimmed from NIST ACVP-Server, `gen-val/json-files/KAS-IFC-SSC-Sp800-56Br2` (commit
3adf0837732eab0f801b387692b2db2166687208): the two of the four test groups of the scheme `KAS1`, whole.
The other two are of `KAS2`. NIST work, not subject to copyright in the United States.

* `prompt.json` and `expectedResults.json` have the responder's group (`VAL`). In its test case 5, whose
  answer is `false`, `z` is the changed secret twice, as NIST's generator writes it.
* `internalProjection.json` has the initiator's group (`AFT`), with the server's private keys. Its
  answers are random, so it is not in `prompt.json`; bc-fips-tools-rust's
  `acvp/tests/rsa_key_establishment.rs` uses it.
