# PBKDF-1.0-live

PBKDF over HMAC with each of the ten SHA-2 and SHA-3 hashes, which NIST's sample lacks. A trimmed copy
(three test cases per hash, `tcId`s kept, `vsId` set to 0) of vector set 4241509 of the ACVP demo server
session 796319, a sample session of bc-fips-tools-rust on 2026-12-28 that NIST graded `passed`:
`prompt.json` is the server's request and `expectedResults.json` the accepted answers. Python's
`hashlib.pbkdf2_hmac` gives the same answers. It is not a NIST-published sample.
