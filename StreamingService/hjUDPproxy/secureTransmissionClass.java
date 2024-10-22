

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
import java.nio.ByteBuffer;

public class secureTransmissionClass {
    private static String digits = "0123456789abcdef";
    //private static Cipher c = Cipher.getInstance(cipherConf);


    public static byte[] encrypt(byte[] msg) throws Exception {
        byte[] ciphertext = null;

        try {
            
        Map<String, String> configMap = getConfig();

        String cipherConf = configMap.get("CONFIDENTIALITY");
        String alg = cipherConf.split("/")[0];

        String symetricKey = configMap.get("SYMMETRIC_KEY");

        System.out.println("sym key = "+ symetricKey );

        SecretKeySpec key = new SecretKeySpec(symetricKey.getBytes(), alg);

        System.out.println("key = " + key.toString());

        String iv = configMap.get("IV");

        /*byte[] iv =
                {
                        0x00, 0x01, 0x02, 0x03, 0x04, 0x05, 0x06, 0x07,
                        0x08, 0x09, 0x0a, 0x0b, 0x0c, 0x0d, 0x0e, 0x0f
                }	;

        IvParameterSpec dps= new IvParameterSpec(iv);*/

        // Initialize the cryptosuite parameterization
        Cipher c = Cipher.getInstance(cipherConf);


        System.out.println("Encrypt...: msg.len = " + msg.length);
        c.init(Cipher.ENCRYPT_MODE, key);

        // input plaintext
        ciphertext = c.doFinal(msg);  // out ciphertext

        //encryptedBase64 = Base64.getEncoder().encode(ciphertext);
        
        //System.out.println("Ciphertext in Base64:\n" +new String(encryptedBase64));
        //System.out.println("Ciphertext in Hexadecimal:\n" +new String(toHex(ciphertext)));

    } catch (Exception e) {
        e.printStackTrace();
    }

    return ciphertext;
}

public static byte[] decrypt(byte[] msg ) throws Exception {
    Map<String, String> configMap = getConfig();

    String cipherConf = configMap.get("CONFIDENTIALITY");
    String alg = cipherConf.split("/")[0];

    Cipher c = Cipher.getInstance(cipherConf);

    String symetricKey = configMap.get("SYMMETRIC_KEY");

    System.out.println("sym key = "+ symetricKey );

    SecretKeySpec key = new SecretKeySpec(symetricKey.getBytes(), alg);

    System.out.println("key = " + key.toString());

    System.out.println("Decrypt....: ");
    c.init(Cipher.DECRYPT_MODE, key);

    byte output[] = c.doFinal(msg);
    System.out.println("Initial input plaintext: "
            +new String (output));

    return output;

}

private byte[] buildPacket(byte[] msg, boolean hasMac, byte[] macOrH){

    int capacity = 7 + msg.length;
    if(hasMac) capacity += macOrH.length;

    Short version = 1;
    byte release = (byte) 1;
    short payloadLen = (short) (capacity - 5);
    short seqNbr = 1;
    ByteBuffer buff = ByteBuffer.allocate(capacity); 

    buff.putShort(version);
    buff.put(release);
    buff.putShort(payloadLen);
    buff.putShort(seqNbr);
    buff.put(msg);
    if(hasMac) buff.put(macOrH);

    return buff.array();
}

private static Map<String, String> getConfig() {
        //neste metodo tenho de gerar a chave, e guarda-la no ficheiro

        Map<String, String> config = new HashMap<>();
        File configFile = new File("cryptoConfig.txt");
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

    private static String toHex(byte[] data, int length)
    {
        StringBuffer	buf = new StringBuffer();
        
        for (int i = 0; i != length; i++)
        {
            int	v = data[i] & 0xff;
            
            buf.append(digits.charAt(v >> 4));
            buf.append(digits.charAt(v & 0xf));
        }
        
        return buf.toString();
    }
    
    /**
     * Return data in byte array from string hexadecimal
     * 
     * @param data : bytes to be converted
     * @return : hexadecimal repersentatin of data
     */
    private static String toHex(byte[] data)
    {
        return toHex(data, data.length);
    }

}

