package cm.algoplex;

public class TestHmacSignature {
    public static void main(String[] args) throws Exception {
        String secret = "azerty_azerty";
        String message = "Hello World!";

        String hmacSHA256Sign = CryptoUtilImpl.hmacSHA256Sign(message.getBytes(), secret);
        String messageSigned = message + "-" +hmacSHA256Sign;

        System.out.println("messageSigned: " + messageSigned);
        System.out.println(CryptoUtilImpl.hmacVerify(messageSigned, secret) ? "Le document est sure" : "Le document n'est pas sure");
    }
}
