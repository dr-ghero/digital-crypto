package cm.algoplex;

public class Main {
    public static void main(String[] args) {
        String donnees = "Ceci est un test>>>>";
        String encodeToBase64 = CryptoUtilImpl.encodeToBase64(donnees.getBytes());
        String encodeToBase64Url = CryptoUtilImpl.encodeToBase64Url(donnees.getBytes());
        System.out.println(encodeToBase64);
        System.out.println(encodeToBase64Url);
    }
}