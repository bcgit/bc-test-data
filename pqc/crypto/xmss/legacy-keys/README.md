# XMSS and XMSS^MT keys written by BC 1.84, 1.85 and 1.87

Keys and signatures written by released bcprov jars (`bcprov-jdk18on` 1.84, 1.85 and 1.87, as
published on Maven Central) through the BCPQC provider. `GenXMSSLegacyKeys.java` wrote them, and
its comment gives the commands.

Up to and including 1.87, BC did not follow NIST SP 800-208 in two ways:
- **Key derivation, all parameter sets.** Every key derived its WOTS+ private keys as
  `PRF(PRF(SK_SEED, ADRS), toByte(i, 32))`, not as `PRF_keygen(SK_SEED, PUB_SEED || ADRS)`
  (SP 800-208 sec. 6.2). A verifier never sees this.
- **Hash prefix, n = 24 sets only.** From 1.85, when the SHA-256/192 and SHAKE256/192 sets were
  added, the keyed hash functions F, H, H_msg and PRF were prefixed with `toByte(x, 24)`, not
  `toByte(x, 4)` (SP 800-208 sec. 5.2 and 5.4). No other implementation verifies these signatures.

Later releases must keep signing with these keys as those releases did. The files here are what
tests check that against.

For each release, `<release>/<parameter set>/` holds:

| File | Contents |
|---|---|
| `pub.der` | X.509 SubjectPublicKeyInfo |
| `sig0.bin`, `sig1.bin` | signatures over the message at indices 0 and 1 |
| `priv.der` | PKCS#8 PrivateKeyInfo as stored after those two signatures, so at index 2 |
| `sig2.bin` | the signature the release then made with that key, at index 2 |

The message is the ASCII string `XMSS legacy key compatibility`.

Parameter sets:
- `XMSS-SHA2_10_256` and `XMSSMT-SHA2_20-2_256`: all three releases.
- `XMSS-SHA2_10_192`, `XMSS-SHAKE256_10_192` and `XMSSMT-SHA2_20-2_192`: 1.85 and 1.87, since 1.84
  has no n = 24 sets.

1.84 writes the legacy `PQCObjectIdentifiers` private key form, which keeps its traversal state as a
Java serialized object in `[0]`. 1.85 and 1.87 write the binary state encoding (version 1).

These are test keys only. They are not known answers for SP 800-208: for those, see `../reference`.
