# KDA-HKDF-Sp800-56Cr2-live

KDA HKDF with outputs of 2040 bits (255 bytes), where NIST's published sample has 1024 bits only: for each
of the ten SHA-2 and SHA-3 hashes, an `AFT` and a `VAL` group with one expansion and one of each with
several, all with an auxiliary secret `t`. A trimmed copy (40 of the 400 groups, one test case per `AFT`
group, a true and a false one per `VAL` group, `tgId`s and `tcId`s kept, `vsId` set to 0) of vector set
4242034 of the ACVP demo server session 796415, a sample session of bc-fips-tools-rust on 2026-12-29 that
NIST graded `passed`: `prompt.json` is the server's request and `expectedResults.json` the accepted
answers. A separate Python program (`hmac`) gives the same answers. It is not a NIST-published sample.
