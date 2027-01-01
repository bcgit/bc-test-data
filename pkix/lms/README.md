# LMS and HSS signatures in X.509 and CMS written by bc-java

Certificates, CRLs, a certification request and CMS signed-data, in DER, signed with LMS and HSS keys
under `id-alg-hss-lms-hashsig` (RFC 9802, RFC 9708) by bc-java (1.88-SNAPSHOT, run on 2027-01-01). Every
tree is of height 5 with the Winternitz parameter 8. The content of each message is the 17 octets
`signed by bc-java`.

| File | What it is |
|---|---|
| `<hash>-l<levels>.crt` | a self-signed certificate |
| `<hash>-l<levels>-attributes.p7s` | a message with signed attributes, by the same key |
| `<hash>-l<levels>-no-attributes.p7s` | a message without them, by the same key |

`<hash>` is the hash function of the trees: `sha256`, `sha256-192`, `shake256` (SHAKE256/256) or
`shake256-192`; `<levels>` is 1 or 2. That is 24 files.

| File | What it is |
|---|---|
| `root.crt` | a root, two levels over SHA-256 |
| `ca.crt` | a CA under it, one level over SHAKE256/192 |
| `ee.crt` | an end entity under that, one level over SHA-256/192 |
| `ee-revoked.crt` | the same key's certificate that `ca.crl` revokes, for keyCompromise |
| `ee-no-key-usage.crt` | the same key's certificate without a key usage extension |
| `root.crl`, `ca.crl` | the CRLs of the two issuers |
| `ee.p10` | a certification request (PKCS #10) by the end entity's key |
| `sha512-signer.crt` | the self-signed certificate of the key that signed the rest of the refused files but the last |

What a verifier is to refuse. The signature of each is one that bc-java makes and verifies:

| File | Why |
|---|---|
| `refused-ee-key-cert-sign.crt` | an end entity's key usage has keyCertSign (RFC 9802 Section 6) |
| `refused-ee-key-encipherment.crt` | an end entity's key usage has keyEncipherment (the same) |
| `refused-ca-key-agreement.crt` | a CA's key usage has keyAgreement (the same) |
| `refused-octet-string-key.crt` | the key is in an OCTET STRING in the BIT STRING, as RFC 8708 had it before its errata and bc-java wrote it up to 1.79; RFC 9802 Section 5.1 has no wrapping |
| `refused-key-parameters.crt` | the key's algorithm has NULL parameters, which are to be absent (RFC 9802 Section 4) |
| `refused-signature-parameters.crt` | the signature's algorithm has NULL parameters (RFC 9802 Section 7) |
| `refused-sha512-attributes.p7s`, `refused-sha512-no-attributes.p7s` | the digest algorithm is SHA-512 and the tree's hash function SHA-256 (RFC 9708 Section 5) |
| `refused-two-hash-functions.crt` | two levels, the upper over SHA-256 and the lower over SHAKE256 (SP 800-208 Section 4) |

The first three are issued by `ca.crt` or `root.crt`; the last is self-signed by a key of its own.

The keys come from a fixed seed, and so are for tests alone; the files are the same on every run. To write
them again:

```
java -cp bcprov.jar:bcutil.jar:bcpkix.jar LmsInterop.java write <directory>
```
