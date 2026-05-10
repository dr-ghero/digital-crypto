package cm.algoplex;

import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Arrays;
import java.util.Base64;

public class GenerateRSAKeys {
    public static void main(String[] args) throws NoSuchAlgorithmException {
        KeyPair keyPair = CryptoUtilImpl.generateKeyPair();
        PublicKey publicKey = keyPair.getPublic();
        PrivateKey privateKey = keyPair.getPrivate();
        System.out.println("Public Key base64: " + Base64.getEncoder().encodeToString(publicKey.getEncoded()));
        System.out.println("Private Key base64: " + Base64.getEncoder().encodeToString(privateKey.getEncoded()));
    }
}
