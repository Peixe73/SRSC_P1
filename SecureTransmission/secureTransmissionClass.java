package SecureTransmission;
/**
 * SRSC 24-25, Sem-1
 * hj
 **/

// Very simple (initial) program to check encryption/decryption with
// Symmetric Cryptographic Algorithms in Java and different crypto
// configurations. 
// It is a simple example in using JCA/JCE
// (Java Cryptography Archirecture / JCE Java Cryptographic Extensions).
// It is just to test and lear to use diffrent crypto parameterzations
// and some initial considerations on using different parameterizations
import java.io.*;
import java.util.*;
import java.security.*;
import javax.crypto.*;
import javax.crypto.spec.*;

public class secureTransmissionClass {
File configFile = new File("cryptoConfig.txt");

    public byte[] encrypt(byte[] msg) throws Exception {

        try {
        Map<String, String> configMap = getConfig();

        String cipherConf = configMap.get("CONFIDENTIALITY");
        String alg = cipherConf.split("/")[0];

        KeyGenerator kg = KeyGenerator.getInstance(alg);

        Key key = kg.generateKey();

            String iv = configMap.get("IV");

        /*byte[] iv =
                {
                        0x00, 0x01, 0x02, 0x03, 0x04, 0x05, 0x06, 0x07,
                        0x08, 0x09, 0x0a, 0x0b, 0x0c, 0x0d, 0x0e, 0x0f
                }	;

        IvParameterSpec dps= new IvParameterSpec(iv);*/

        // Initialize the cryptosuite parameterization
        Cipher c = Cipher.getInstance(cipherConf);

        // If you want to see the generated Key bytes and size ...
        /*byte[] keyBytes= key.getEncoded();
        int keyLen= keyBytes.length;

        byte[] keyBytesBase64= Base64.getEncoder().encode(keyBytes);

        System.out.println();
        System.out.println("Key in Base64:\n" +new String(keyBytesBase64));
        System.out.println("Key Size in Bytes:\n" +keyLen);*/

        System.out.println("Encrypt...:");
        c.init(Cipher.ENCRYPT_MODE, key);

        // input plaintext
        byte[] ciphertext = c.doFinal(msg);  // out ciphertext

        byte[] encryptedBase64 = Base64.getEncoder().encode(ciphertext);

        System.out.println("Ciphertext in Base64:\n" +new String(encryptedBase64));
        System.out.println("Ciphertext in Hexadecimal:\n" +new String(Utils.toHex(ciphertext)));

        return encryptedBase64;

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    public void decrypt(String message, String alg, String cipherConf) throws Exception {
        /*

                System.out.println("Decrypt....: ");
        c.init(Cipher.DECRYPT_MODE, key, dps);

        byte output[] = c.doFinal(ciphertext);
        System.out.println("Initial input plaintext: "
                +new String (output));
        */
    }

    private Map<String, String> getConfig() {
        //neste metodo tenho de gerar a chave, e guarda-la no ficheiro

        Map<String, String> config = new HashMap<>();
        try {
            Scanner scanner = new Scanner(configFile);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(":");
                config.put(parts[0].trim(), parts[1].trim());
            }
            scanner.close();

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return config;
    }

}

