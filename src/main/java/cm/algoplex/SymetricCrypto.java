package cm.algoplex;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

/**
 * Cette classe met en valeur la cryptographie symétrique qui utilise une même clé pour crypté et décrypté
 */
public class SymetricCrypto {
    public static void main(String[] args) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {

        //================== ENCRYPT WITH AES ALGO ==============================
        String message = "Hello World!";
        String secret = "azerty_azerty_az"; // la clé doit avoir un nombre de caratère prédéfinie à des tailles règlementaire ex : 64, 128 etc...
        Cipher cipher = Cipher.getInstance("AES");
        SecretKeySpec key = new SecretKeySpec(secret.getBytes(), 0, secret.length(),"AES");
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] encryptedData = cipher.doFinal(message.getBytes());
        String encodedEncryptedData = Base64.getEncoder().encodeToString(encryptedData);
        System.out.println(encodedEncryptedData);


        //========================= DECRYPT WITH ALGO AES =========================
        String encryptedMessage = "uuECaBjfU2pczkmBQUMR2w==";
        byte[] decodedFromBase64 = Base64.getDecoder().decode(encryptedMessage);
        cipher.init(Cipher.DECRYPT_MODE, key);
        byte[] bytes = cipher.doFinal(decodedFromBase64);
        String decryptedMessage = new String(bytes);
        System.out.println(decryptedMessage);
    }
}
