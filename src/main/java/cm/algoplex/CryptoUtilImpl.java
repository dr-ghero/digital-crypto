package cm.algoplex;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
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
}
