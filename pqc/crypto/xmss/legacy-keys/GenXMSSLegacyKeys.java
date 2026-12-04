import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.Security;
import java.security.Signature;
import java.security.spec.AlgorithmParameterSpec;

import org.bouncycastle.pqc.jcajce.provider.BouncyCastlePQCProvider;
import org.bouncycastle.pqc.jcajce.spec.XMSSMTParameterSpec;
import org.bouncycastle.pqc.jcajce.spec.XMSSParameterSpec;

/**
 * Writes XMSS and XMSS^MT keys and signatures with whichever bcprov jar is on the class path, using
 * only the JCA API so that one source compiles against every release.
 *
 *   javac -cp bcprov-jdk18on-1.87.jar GenXMSSLegacyKeys.java
 *   java -cp bcprov-jdk18on-1.87.jar:. GenXMSSLegacyKeys 1.87
 *
 * For each parameter set the release supports it writes, under <release>/<parameter set>/:
 *   pub.der   the X.509 SubjectPublicKeyInfo
 *   sig0.bin  the signature over MESSAGE at index 0
 *   sig1.bin  the signature over MESSAGE at index 1
 *   priv.der  the PKCS#8 PrivateKeyInfo as stored after those two, so at index 2
 *   sig2.bin  the signature over MESSAGE the release then makes with that key, at index 2
 */
public class GenXMSSLegacyKeys
{
    static final byte[] MESSAGE = "XMSS legacy key compatibility".getBytes();

    public static void main(String[] args)
        throws Exception
    {
        Security.addProvider(new BouncyCastlePQCProvider());
        File dir = new File(args[0]);

        write(dir, "XMSS-SHA2_10_256", "XMSS", new XMSSParameterSpec(10, XMSSParameterSpec.SHA256));
        write(dir, "XMSSMT-SHA2_20-2_256", "XMSSMT", new XMSSMTParameterSpec(20, 2, XMSSMTParameterSpec.SHA256));

        // the SP 800-208 n = 24 sets, from 1.85
        writeIfPresent(dir, "XMSS-SHA2_10_192", "XMSS", XMSSParameterSpec.class, "SHA2_10_192");
        writeIfPresent(dir, "XMSS-SHAKE256_10_192", "XMSS", XMSSParameterSpec.class, "SHAKE256_10_192");
        writeIfPresent(dir, "XMSSMT-SHA2_20-2_192", "XMSSMT", XMSSMTParameterSpec.class, "XMSSMT_SHA2_20d2_192");
    }

    static void writeIfPresent(File dir, String name, String alg, Class specClass, String field)
        throws Exception
    {
        try
        {
            write(dir, name, alg, (AlgorithmParameterSpec)specClass.getField(field).get(null));
        }
        catch (NoSuchFieldException e)
        {
            System.out.println(name + ": not in this release");
        }
    }

    static void write(File dir, String name, String alg, AlgorithmParameterSpec spec)
        throws Exception
    {
        File out = new File(dir, name);
        out.mkdirs();

        KeyPairGenerator kpg = KeyPairGenerator.getInstance(alg, "BCPQC");
        kpg.initialize(spec);
        KeyPair kp = kpg.generateKeyPair();
        PrivateKey priv = kp.getPrivate();

        save(new File(out, "pub.der"), kp.getPublic().getEncoded());
        save(new File(out, "sig0.bin"), sign(alg, priv));
        save(new File(out, "sig1.bin"), sign(alg, priv));
        save(new File(out, "priv.der"), priv.getEncoded());
        save(new File(out, "sig2.bin"), sign(alg, priv));
        System.out.println(name + ": written");
    }

    static byte[] sign(String alg, PrivateKey priv)
        throws Exception
    {
        Signature sig = Signature.getInstance(alg, "BCPQC");
        sig.initSign(priv);
        sig.update(MESSAGE);
        return sig.sign();
    }

    static void save(File f, byte[] data)
        throws IOException
    {
        FileOutputStream fOut = new FileOutputStream(f);
        fOut.write(data);
        fOut.close();
    }
}
