package cm.algoplex;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public class TestRSA {
    public static void main(String[] args) throws
            NoSuchAlgorithmException,
            InvalidKeySpecException,
            NoSuchPaddingException,
            InvalidKeyException,
            IllegalBlockSizeException,
            BadPaddingException {
        String publicKeyBase64 = "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAJoev8Vzbi7nNvQge7QH1OzwluM1PJJ4CHhdDVQ25UHY5bYCnRi504FXFbtZuJGhNNu62Ot1WmpInF0TToVd4Q8CAwEAAQ==";

        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        byte[] decodedKeyBase64 = Base64.getDecoder().decode(publicKeyBase64.getBytes());
        PublicKey publicKey = keyFactory.generatePublic(new X509EncodedKeySpec(decodedKeyBase64));

        String message = "Ceci est un message Top secret défense ! ";
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        byte[] bytes = cipher.doFinal(message.getBytes());
        String encodedToString = Base64.getEncoder().encodeToString(bytes);
        System.out.println(encodedToString);


        //=================================================================
        String privateKeyBase64 = "MIIBUwIBADANBgkqhkiG9w0BAQEFAASCAT0wggE5AgEAAkEAmh6/xXNuLuc29CB7tAfU7PCW4zU8kngIeF0NVDblQdjltgKdGLnTgVcVu1m4kaE027rY63VaakicXRNOhV3hDwIDAQABAkAdRHibiQOkEZF8g8yqEBCt3DRzOlFh6TyGivk0hGY9/iQ2gogqyhOYpOmhA26GihaufTfzbxFtM7+sVoB46HsRAiEAtAGASIVLhMwM4LfEK9E0rktJNExVhh/ts+PFg0HUQtECIQDbL5fScgqRQb/xPQi3+ryUC8rF0WLOmO19f9oKwQYd3wIgEecMUSogpqZ8qWTdd9YovSTztOXao6pNQ9TlcfZ8G+ECIAw3oenMC4S/Oniy4zqGEl7aLWpLWouTgKFfMAMrcTDXAiAez9jk/k511z94j1y5Hlwmy/xYhOMjl1veuyqqL3PUkw==";
        String encryptedRSAMessage = "FDSGWZY+Fv3RInKjANdmQlhsZ0uKIY1aYNAIoCThDlhzc71XkyxmnydXHwDiSG5vLpemciF5Z3QSHNZs3VZHgA==";

        byte[] decodedPrivateKeyFromBase64 = Base64.getDecoder().decode(privateKeyBase64);
        PrivateKey privateKey = keyFactory.generatePrivate(new PKCS8EncodedKeySpec (decodedPrivateKeyFromBase64));

        byte[] decodedRSAMessage = Base64.getDecoder().decode(encryptedRSAMessage);

        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] decryptedMessage = cipher.doFinal(decodedRSAMessage);
        String messageClear = new String(decryptedMessage);
        System.out.println("message decrypted: " + messageClear);

    }
}
