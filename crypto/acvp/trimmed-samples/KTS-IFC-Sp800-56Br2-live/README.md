# KTS-IFC-Sp800-56Br2-live

RSA-OAEP key transport of the scheme `KTS-OAEP-basic`, which NIST's sample lacks (it has the scheme with
key confirmation only): the six responder groups, at 3072, 4096 and 8192 bits, with and without
associated data. A trimmed copy (two test cases per group, `tgId`s and `tcId`s kept, `vsId` set to 0) of
vector set 4241539 of the ACVP demo server session 796338, a sample session of bc-fips-tools-rust on
2026-12-28 that NIST graded `passed`: `prompt.json` is the server's request and `expectedResults.json`
the accepted answers. A separate Python program (`hashlib` and integer arithmetic) gives the same
answers. It is not a NIST-published sample. The initiator groups are left out: their answers are random.
