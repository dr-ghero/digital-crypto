package cm.algoplex;

import java.security.PrivateKey;
import java.security.PublicKey;

public class TestRSAJKS {
    public static void main(String[] args) throws Exception {
        PublicKey publicKey = CryptoUtilImpl.publicKeyFromCertificate("myCertificate.cert");
        System.out.println("==>> Public Key: " + CryptoUtilImpl.encodeToBase64(publicKey.getEncoded()));

        PrivateKey privateKey = CryptoUtilImpl.privateKeyFromKeyStore("georges.jks", "/#Georges#/", "georges");
        System.out.println("==>> Private Key: " + CryptoUtilImpl.encodeToBase64(privateKey.getEncoded()));

        String message = "Hello World";
        String encryptToRSA = CryptoUtilImpl.encryptToRSA("Hello World", publicKey.getEncoded());
        System.out.println("encryptToRSA: " + encryptToRSA);

//        ======================== Decrypte RSA Alg ===================

        String decryptFromRSA = CryptoUtilImpl.decryptFromRSA(encryptToRSA, privateKey.getEncoded());
        System.out.println("decryptFromRSA: " + decryptFromRSA);
    }
}
