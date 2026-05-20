package cm.algoplex;

import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public class CryptoUtilImpl {
    public static String encodeToBase64(byte[] message) { // Code ascii de chaque caractère en sortie
        return Base64.getEncoder().encodeToString(message);
    }
    public static String decodeFromBase64(String base64Message) {
        return new String(Base64.getDecoder().decode(base64Message.getBytes(StandardCharsets.UTF_8)));
    }
    public static String encodeToBase64Url(byte[] message) {
        return Base64.getUrlEncoder().encodeToString(message);
    }
    public static byte[] decodeFromBase64Url(String base64Url) {
        return Base64.getUrlDecoder().decode(base64Url.getBytes(StandardCharsets.UTF_8));
    }
    public static byte[] encryptToAES(byte[] message, String secret) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        SecretKeySpec keySpec = new SecretKeySpec(secret.getBytes(), 0, secret.length(),"AES");
        cipher.init(Cipher.ENCRYPT_MODE, keySpec);
        return cipher.doFinal(message);
    }
    public static byte[] decryptFromAES(byte[] encryptedMessage, String secret) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        SecretKeySpec keySpec = new SecretKeySpec(secret.getBytes(), 0, secret.length(),"AES");
        cipher.init(Cipher.DECRYPT_MODE, keySpec);
        return cipher.doFinal(encryptedMessage);
    }

    public static String encryptToRSA(String message, byte[] publicKeyFromCert) throws Exception {
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PublicKey publicKey = keyFactory.generatePublic(new X509EncodedKeySpec(publicKeyFromCert));

        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        byte[] bytes = cipher.doFinal(message.getBytes());
        return encodeToBase64(bytes);
    }

    public static String decryptFromRSA(String encryptedMessage, byte[] privateKeyJKS) throws Exception {
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PrivateKey privateKey = keyFactory.generatePrivate(new PKCS8EncodedKeySpec(privateKeyJKS));
        byte[] decodedRSAMessage = Base64.getDecoder().decode(encryptedMessage);
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] decryptedMessage = cipher.doFinal(decodedRSAMessage);
        return new String(decryptedMessage);
    }

    public static KeyPair generateRSAKeyPair() throws NoSuchAlgorithmException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(512); // La taille commence à partir de 512
        return keyPairGenerator.generateKeyPair();
    }

    public static PublicKey publicKeyFromCertificate(String certificateName) throws Exception {
        FileInputStream fileInputStream = new FileInputStream(certificateName);
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        Certificate certificate = certificateFactory.generateCertificate(fileInputStream);
        System.out.println("==========================");
        System.out.println(certificate.toString());
        System.out.println("==========================");
        return certificate.getPublicKey();
    }

    public static PrivateKey privateKeyFromKeyStore(String storeName, String jksPassword, String alias) throws Exception {
        FileInputStream fileInputStream = new FileInputStream(storeName);
        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        keyStore.load(fileInputStream, jksPassword.toCharArray());
        Key key = keyStore.getKey(alias, jksPassword.toCharArray());
        return (PrivateKey) key;
    }


//    Signature de documents

    public static String hmacSHA256Sign(byte[] message, String secret) throws Exception {
        SecretKeySpec signingKey = new SecretKeySpec(secret.getBytes(), "HmacSHA256");
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(signingKey);
        byte[] signature = mac.doFinal(message);
        return Base64.getEncoder().encodeToString(signature);
    }

    public static boolean hmacVerify(String document, String secret) throws Exception {
        SecretKeySpec signingKey = new SecretKeySpec(secret.getBytes(), "HmacSHA256");
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(signingKey);
        String[] splitedDocument = document.split("-");
        String message = splitedDocument[0];
        String signature = splitedDocument[1];
        byte[] bytes = mac.doFinal(message.getBytes());
        String encodedToString = Base64.getEncoder().encodeToString(bytes);
        return encodedToString.equals(signature);

    }
}
