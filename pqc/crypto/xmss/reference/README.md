# XMSS and XMSS^MT known answers from the reference implementation

`xmss_kat.txt` holds known answers written by the XMSS reference implementation,
`https://github.com/XMSS/xmss-reference`, at commit `171ccbd`. `xmss_kat.c` is the driver that wrote
them, and its comment gives the build command. It uses the straightforward `xmss_core.c`.

The reference implementation follows RFC 8391 and NIST SP 800-208:
- It derives WOTS+ private keys as `PRF_keygen(SK_SEED, PUB_SEED || ADRS)` (SP 800-208 sec. 6.2).
- It hashes the n = 24 parameter sets with a `toByte(x, 4)` prefix (`padding_len = 4`; SP 800-208
  sec. 5.2 and 5.4).

BC 1.87 and earlier did neither, so these values could not be reproduced before the fix.

Each block covers one parameter set:

| Field | Contents |
|---|---|
| `type` | `XMSS` or `XMSSMT` |
| `oid` | the RFC 8391 / SP 800-208 parameter set identifier |
| `seed` | the 3n byte key generation seed, the bytes 0, 1, 2, ..., read as `SK_SEED \|\| SK_PRF \|\| PUB_SEED` |
| `pk` | the public key without its OID, `root \|\| PUB_SEED` |
| `sig0`, `sig1`, `sig2` | the signatures over the ASCII message `SP 800-208 known answer` at indices 0, 1 and 2 |

Parameter sets:
- XMSS: 0x01 (SHA2_10_256), 0x04 (SHA2_10_512), 0x07 (SHAKE_10_256), 0x0a (SHAKE_10_512),
  0x0d (SHA2_10_192), 0x10 (SHAKE256_10_256), 0x13 (SHAKE256_10_192).
- XMSS^MT: 0x01 (SHA2_20/2_256), 0x21 (SHA2_20/2_192), 0x31 (SHAKE256_20/2_192).

BC's key pair generators read their seeds in the same order, so a generator given the seed through a
fixed `SecureRandom` must produce the same public key and the same signatures.
