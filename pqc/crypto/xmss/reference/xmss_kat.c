/*
 * Known answers for XMSS and XMSS^MT from the XMSS reference implementation
 * (https://github.com/XMSS/xmss-reference), which follows RFC 8391 and NIST SP 800-208: WOTS+
 * private keys derived with PRF_keygen(SK_SEED, PUB_SEED || ADRS), and the toByte(x, 4) hash prefix
 * for the n = 24 parameter sets.
 *
 * Build in a checkout of xmss-reference (the slow xmss_core.c, no SSE):
 *   gcc -O2 -o xmss_kat xmss_kat.c params.c hash.c fips202.c hash_address.c wots.c \
 *       xmss_core.c xmss_commons.c utils.c randombytes.c -lcrypto
 *   ./xmss_kat > xmss_kat.txt
 *
 * For each parameter set the 3n byte key generation seed is the bytes 0, 1, 2, ..., read as
 * SK_SEED || SK_PRF || PUB_SEED, and the key signs MESSAGE at indices 0, 1 and 2. The public key is
 * written without its OID, as root || PUB_SEED.
 */
#include <stdio.h>
#include <stdint.h>
#include <string.h>
#include <stdlib.h>

#include "params.h"
#include "xmss_core.h"

static const char MESSAGE[] = "SP 800-208 known answer";

static void hex(const char *label, const unsigned char *b, unsigned long long len)
{
    unsigned long long i;
    printf("%s = ", label);
    for (i = 0; i < len; i++)
    {
        printf("%02x", b[i]);
    }
    printf("\n");
}

static void kat(int mt, uint32_t oid)
{
    xmss_params params;
    unsigned char seed[3 * 64];
    unsigned char *pk, *sk, *sm;
    unsigned long long smlen, mlen = strlen(MESSAGE);
    unsigned int i;

    if (mt ? xmssmt_parse_oid(&params, oid) : xmss_parse_oid(&params, oid))
    {
        fprintf(stderr, "bad oid %08x\n", oid);
        exit(1);
    }

    pk = malloc(params.pk_bytes);
    sk = malloc(params.sk_bytes);
    sm = malloc(params.sig_bytes + mlen);

    for (i = 0; i < 3 * params.n; i++)
    {
        seed[i] = (unsigned char)i;
    }

    printf("type = %s\noid = %08x\n", mt ? "XMSSMT" : "XMSS", oid);
    hex("seed", seed, 3 * params.n);
    xmssmt_core_seed_keypair(&params, pk, sk, seed);
    hex("pk", pk, params.pk_bytes);
    for (i = 0; i < 3; i++)
    {
        char label[8];
        xmssmt_core_sign(&params, sk, sm, &smlen, (const unsigned char *)MESSAGE, mlen);
        sprintf(label, "sig%u", i);
        hex(label, sm, params.sig_bytes);
    }
    printf("\n");

    free(pk);
    free(sk);
    free(sm);
}

int main(void)
{
    printf("# xmss-reference known answers; message = \"%s\"\n\n", MESSAGE);

    kat(0, 0x00000001);   /* XMSS-SHA2_10_256 */
    kat(0, 0x00000004);   /* XMSS-SHA2_10_512 */
    kat(0, 0x00000007);   /* XMSS-SHAKE_10_256 (RFC 8391, SHAKE128) */
    kat(0, 0x0000000a);   /* XMSS-SHAKE_10_512 (RFC 8391, SHAKE256) */
    kat(0, 0x0000000d);   /* XMSS-SHA2_10_192 (SP 800-208) */
    kat(0, 0x00000010);   /* XMSS-SHAKE256_10_256 (SP 800-208) */
    kat(0, 0x00000013);   /* XMSS-SHAKE256_10_192 (SP 800-208) */
    kat(1, 0x00000001);   /* XMSSMT-SHA2_20/2_256 */
    kat(1, 0x00000021);   /* XMSSMT-SHA2_20/2_192 (SP 800-208) */
    kat(1, 0x00000031);   /* XMSSMT-SHAKE256_20/2_192 (SP 800-208) */
    return 0;
}
