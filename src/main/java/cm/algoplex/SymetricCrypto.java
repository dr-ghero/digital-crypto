package cm.algoplex;

import java.util.Base64;

public class SymetricCrypto {
    public static void main(String[] args) throws Exception {

        //================== ENCRYPT WITH AES ALGO ==============================
        String message = "Hello World!";
        String secret = "azerty_azerty_az"; // la clé doit avoir un nombre de caratère prédéfinie à des tailles règlementaire ex : 64, 128 etc...
        byte[] encryptedAESData = CryptoUtilImpl.encryptToAES(message, secret);
        String encodedEncryptedData = Base64.getEncoder().encodeToString(encryptedAESData);
        System.out.println(encodedEncryptedData);

        //========================= DECRYPT WITH ALGO AES =========================
        String encryptedMessage = "uuECaBjfU2pczkmBQUMR2w==";
        byte[] bytes = CryptoUtilImpl.decryptFromAES(encryptedMessage, secret);
        String decryptedMessage = new String(bytes);
        System.out.println(decryptedMessage);
    }
}
