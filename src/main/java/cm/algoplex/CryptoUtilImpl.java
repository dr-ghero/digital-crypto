package cm.algoplex;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.util.Base64;

public class CryptoUtilImpl {
    public static String encodeToBase64(String message) {
        return Base64.getEncoder().encodeToString(message.getBytes(StandardCharsets.UTF_8)); // Code ascii de chaque caractère en sortie
    }
    public static String decodeFromBase64(String base64Message) {
        return new String(Base64.getDecoder().decode(base64Message.getBytes(StandardCharsets.UTF_8)));
    }
    public static String encodeToBase64Url(String message) {
        return Base64.getUrlEncoder().encodeToString(message.getBytes(StandardCharsets.UTF_8));
    }
    public static String decodeFromBase64Url(String base64Url) {
        return new String(Base64.getUrlDecoder().decode(base64Url.getBytes(StandardCharsets.UTF_8)));
    }
    public static byte[] encryptToAES(String message, String secret) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        SecretKeySpec keySpec = new SecretKeySpec(secret.getBytes(), 0, secret.length(),"AES");
        cipher.init(Cipher.ENCRYPT_MODE, keySpec);
        return cipher.doFinal(message.getBytes(StandardCharsets.UTF_8));
    }
    public static byte[] decryptFromAES(byte[] encryptedMessage, String secret) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        SecretKeySpec keySpec = new SecretKeySpec(secret.getBytes(), 0, secret.length(),"AES");
        cipher.init(Cipher.DECRYPT_MODE, keySpec);
        return cipher.doFinal(encryptedMessage);
    }
    public static KeyPair generateRSAKeyPair() throws NoSuchAlgorithmException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(512); // La taille commence à partir de 512
        return keyPairGenerator.generateKeyPair();
    }

    public PublicKey publicKeyFromCertificate(String certificateName) throws Exception {
        FileInputStream fileInputStream = new FileInputStream(certificateName);
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        Certificate certificate = certificateFactory.generateCertificate(fileInputStream);
        System.out.println(certificate.toString());
        return certificate.getPublicKey();
    }

    public PrivateKey privateKeyFromKeyStore(String storeName, String jksPassword, String alias) throws Exception {
        FileInputStream fileInputStream = new FileInputStream(storeName);
        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        keyStore.load(fileInputStream, jksPassword.toCharArray());
        Key key = keyStore.getKey(alias, jksPassword.toCharArray());
        return (PrivateKey) key;
    }
}
