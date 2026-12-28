# KTS-IFC-Sp800-56Br2

Trimmed from NIST ACVP-Server, `gen-val/json-files/KTS-IFC-Sp800-56Br2/internalProjection.json`
(commit 3adf0837732eab0f801b387692b2db2166687208): the two of the four test groups that use SHA2-512,
whole, one for each role. The other two use SHA-1. NIST work, not subject to copyright in the United
States.

There is no `prompt.json` here, unlike in the other directories. The groups are of the scheme
`KTS-OAEP-Party_V-confirmation`, and bc-rust has no key confirmation, so a tool that runs every
`prompt.json` below this folder would refuse them. bc-fips-tools-rust's
`acvp/tests/rsa_key_establishment.rs` uses the transport of the key alone (`iutC` or `serverC`, and
`dkm`), which is the same in `KTS-OAEP-basic`.
