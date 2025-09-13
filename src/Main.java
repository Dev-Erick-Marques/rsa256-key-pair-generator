import java.io.FileOutputStream;
import java.io.IOException;
import java.security.*;
import java.util.Base64;


public class Main {
    public static void main(String[] args) throws NoSuchAlgorithmException, IOException {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);
        KeyPair pair = generator.generateKeyPair();
        PrivateKey privateKey = pair.getPrivate();
        PublicKey publicKey = pair.getPublic();

        savePem("private.key","PRIVATE KEY",privateKey.getEncoded());
        savePem("public.pub","PUBLIC KEY",publicKey.getEncoded());
    }

    private static void savePem(String filename, String type, byte[] key) throws IOException {
        String encoded = Base64.getMimeEncoder(64, new byte[]{'\n'}).encodeToString(key);
        String pem = "-----BEGIN " + type + "-----\n" + encoded + "\n-----END " + type + "-----\n";
        try (FileOutputStream fos = new FileOutputStream(filename)) {
            fos.write(pem.getBytes());
        }
    }

}