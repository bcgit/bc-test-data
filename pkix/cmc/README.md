# CMC structures written by bc-java

The structures of Certificate Management over CMS, one file for each, as written by bc-java's
`org.bouncycastle.asn1.cmc` (1.88-SNAPSHOT, built on 2026-12-31). A line is the name of a case and the hex
of its DER encoding:

| File | Lines |
|---|---|
| `BodyPartID.txt` | 10 |
| `BodyPartPath.txt` | 3 |
| `BodyPartReference.txt` | 2 |
| `TaggedAttribute.txt` | 8 |
| `TaggedCertificationRequest.txt` | 2 |
| `TaggedRequest.txt` | 4 |
| `TaggedContentInfo.txt` | 2 |
| `OtherMsg.txt` | 2 |
| `CMCUnsignedData.txt` | 2 |
| `PKIData.txt` | 5 |
| `PKIResponse.txt` | 3 |
| `Refused.txt` | 10 |

`Refused.txt` holds encodings bc-java writes and RFC 10002 does not allow, each under the name of its
structure, a hyphen and what is wrong with it: a body part numbered 0 or with another's number
(Section 3.2.2), a `certReqId` outside 0..4294967295, and an empty `BodyPartPath`.

The certification requests are signed with the Ed25519 key whose private key is `000102..1f`, so the
files are the same on every run. To write them again:

```
java -cp bcprov.jar:bcutil.jar:bcpkix.jar CmcInterop.java write <directory>
```
