package cm.algoplex;

import java.nio.charset.StandardCharsets;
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
}
