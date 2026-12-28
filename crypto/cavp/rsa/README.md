# NIST CAVP vectors for RSASSA-PKCS1-v1_5 (FIPS 186-3 / 186-4)

Two files of NIST CAVP's `186-3rsatestvectors.zip`, unchanged:

https://csrc.nist.gov/CSRC/media/Projects/Cryptographic-Algorithm-Validation-Program/documents/dss/186-3rsatestvectors.zip
(SHA-256 `8405aeb3572a4f98ed4b1a3ccb3f2f49e725462dd28ec4759d6a15d88855d19c`)

* `SigGen15_186-3.txt` (CAVS 11.4): signature generation, 80 cases. One key at 2048 bits and one at
  3072, given as `n`, `e` and `d`, ten messages with each of SHA-224, SHA-256, SHA-384 and SHA-512.
* `SigVer15_186-3.rsp` (CAVS 11.0): signature verification, 270 cases, 45 with `Result = P` and 225
  with `Result = F`. Three moduli at each of 1024, 2048 and 3072 bits, six cases with each of SHA-1,
  SHA-224, SHA-256, SHA-384 and SHA-512. `Msg` (128 bytes) and `S` (the modulus length) are written
  as integers, without their leading zeros, so 37 of the cases have a field that is short, most by
  an odd number of digits: pad it on the left.
