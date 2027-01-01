# CMC structures written by bc-java

The structures of Certificate Management over CMS, one file for each, as written by bc-java's
`org.bouncycastle.asn1.cmc` (1.88-SNAPSHOT, built on 2027-01-01). A line is the name of a case and the hex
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
| `Control.txt` | 54 |
| `EarlierControl.txt` | 3 |
| `Refused.txt` | 10 |
| `RefusedControl.txt` | 15 |

`Control.txt` has every control of RFC 10002 Section 6, and the Change Subject Name attribute of Section
7.1, as a `TaggedAttribute` with the one value: 33 types, a case being the name of the control and,
after a hyphen, what is particular about the value. bc-java has no class for `AddExtensions`, and up to
1.87 none for `ChangeSubjectName` and no tag `[1]` on the `extendedFailInfo` of a `CMCStatusInfoV2`. What a
version does not write, `CmcInterop.java` puts together itself from the module of Appendix A.1, so the
files are the same whichever version writes them.

`EarlierControl.txt` holds three of those controls, under the same names, as earlier documents had them: an
`extendedFailInfo` without a tag (RFC 5272) and the `subjectAlt` of a `ChangeSubjectName` without one (RFC
6402). Read and written again, each is the one in `Control.txt`.

`Refused.txt` holds encodings that RFC 10002 does not allow, each under the name of its structure, a
hyphen and what is wrong with it: a body part numbered 0 or with another's number (Section 3.2.2), a
`certReqId` outside 0..4294967295, and an empty `BodyPartPath`. `RefusedControl.txt` holds controls, in the
same way: an empty list, path or `subjectAlt` where the syntax has `SIZE (1..MAX)`, an `extendedFailInfo` in
a `CMCStatusInfo`, whose syntax has none, the DEFAULT `replace` of a `ModCertTemplate` encoded (which BER
allows), a `ChangeSubjectName` with neither name, a number out of range, and a control of no value or of two.

The certification requests are signed with the Ed25519 key whose private key is `000102..1f`, so the
files are the same on every run. To write them again:

```
java -cp bcprov.jar:bcutil.jar:bcpkix.jar CmcInterop.java write <directory>
```
