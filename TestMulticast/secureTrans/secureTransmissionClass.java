package secureTrans;




// Very simple (initial) program to check encryption/decryption with
// Symmetric Cryptographic Algorithms in Java and different crypto
// configurations. 
// It is a simple example in using JCA/JCE
// (Java Cryptography Archirecture / JCE Java Cryptographic Extensions).
// It is just to test and lear to use diffrent crypto parameterzations
// and some initial considerations on using different parameterizations


import java.io.*;
import java.util.*;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.*;
import javax.crypto.spec.*;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

public class secureTransmissionClass {
    private Map<String, String> configMap = getConfig();
    private static final secureTransmissionClass instance = new secureTransmissionClass();
    //private static String digits = "0123456789abcdef";
    //private static SecretKeySpec key = null;
    //private AlgorithmParameterSpec params = getParams();

    private secureTransmissionClass(){
    }

    public static secureTransmissionClass getInstance(){
        return instance;
    }

	/*
    public byte[] encrypt(byte[] msg) throws Exception {
        byte[] ciphertext = null;

        try {
            
        //Map<String, String> configMap = getConfig();

        String cipherConf = configMap.get("CONFIDENTIALITY");

        String alg = cipherConf.split("/")[0];


        key = getKey(configMap, alg);

        System.out.println(" sym key = " + key.toString());

        //IvParameterSpec dps = buildIVParams(configMap);

        // Initialize the cryptosuite parameterization
        Cipher c = Cipher.getInstance(cipherConf);

        System.out.println("\nEncrypt...: msg.len = " + msg.length);
        c.init(Cipher.ENCRYPT_MODE, key, this.params);

        // input plaintext
        ciphertext = c.doFinal(msg);  // out ciphertext
        
        for(int i= 0; i < ciphertext.length; i++)
            System.out.print(" Ciphertext:" + ciphertext[i]);

        //System.out.println("Ciphertext in Hexadecimal:\n" +new String(toHex(ciphertext)));

        decrypt(ciphertext);

    } catch (Exception e) {
        e.printStackTrace();
    }

    return ciphertext;
}

public byte[] decrypt(byte[] msg ) throws Exception {

    for(int i= 0; i < msg.length; i++)
        System.out.print(" cipherText:" + msg[i]);

    Map<String, String> configMap = getConfig();

    String cipherConf = configMap.get("CONFIDENTIALITY");
    String alg = cipherConf.split("/")[0];

    Cipher c = Cipher.getInstance(cipherConf);

    SecretKeySpec key = getKey(configMap, alg);

    //IvParameterSpec params = buildIVParams(configMap);
    //GCMParameterSpec params = ;

    System.out.println("\nDecrypt....: ");
    c.init(Cipher.DECRYPT_MODE, key, this.params);

    byte output[] = c.doFinal(msg);
    for(int i= 0; i < output.length; i++)
        System.out.print(" output:" + output[i]);

    String outputString = new String(output, StandardCharsets.UTF_8);
    System.out.println("\noutputString = " + outputString);

    return output;

}

private AlgorithmParameterSpec getParams(){
    String[] cipherConf = configMap.get("CONFIDENTIALITY").split("/");
    String paramType = cipherConf[1];

    AlgorithmParameterSpec params = null;

    switch (paramType) {
        case "GCM":
            params = getGCMParams();
            break;
    
        case "OFB":
            params = getOFBParams();
            break;

        case "CTR":
            params = getCTRParams();
            break;

        case "CBC":
            params = getCBCParams();
            break;

        case "CFB":
            params = getCFBarams();

		case "ECB":
            params = getECBarams();
            break;

        default:
            System.out.println("FUC");
            break;
    }

    return params;
}

private AlgorithmParameterSpec getECBarams() {
	// TODO Auto-generated method stub
	throw new UnsupportedOperationException("Unimplemented method 'getEFBarams'");
}

private AlgorithmParameterSpec getCFBarams() {
	// TODO Auto-generated method stub
	throw new UnsupportedOperationException("Unimplemented method 'getCFBarams'");
}

private AlgorithmParameterSpec getCBCParams() {
	// TODO Auto-generated method stub
	throw new UnsupportedOperationException("Unimplemented method 'getCBCParams'");
}

private AlgorithmParameterSpec getCTRParams() {
	// TODO Auto-generated method stub
	throw new UnsupportedOperationException("Unimplemented method 'getCTRParams'");
}

private AlgorithmParameterSpec getOFBParams() {
	// TODO Auto-generated method stub
	throw new UnsupportedOperationException("Unimplemented method 'getOFBParams'");
}

public AlgorithmParameterSpec getParam() {
	return params;
}

private static IvParameterSpec getIVParams (){
    /*String ivFromMap = configMap.get("IV");

    byte[] iv = ivFromMap.getBytes();
    System.out.println("IV from map -> " + ivFromMap + "\nIV -> " + iv);

    byte[] iv = {0x00, 0x01, 0x02, 0x03, 0x04, 0x05, 0x06, 0x07, 0x08, 0x09, 0x0a, 0x0b, 0x0c, 0x0d, 0x0e, 0x0f };
    IvParameterSpec dps = new IvParameterSpec(iv);

    return dps;
}

private GCMParameterSpec getGCMParams(){
    String rawIV = configMap.get("IV");

    System.out.println("\n raw iv " + rawIV);

    byte[] iv = hexStringToByteArray(rawIV);

    System.out.println("IV bytes = " + iv + " size = " + iv.length);

    GCMParameterSpec gcmParameterSpec = new GCMParameterSpec(128, iv);
    return gcmParameterSpec;
}


private byte[] buildIV (Map<String, String> configMap){
    /*int ivSize = Integer.parseInt(configMap.get("IV Size"));

    System.out.println("ivSize = " + ivSize);

    String ivFromMap = configMap.get("IV");
    String ivWithoutBrackets = ivFromMap.replace("{", "")
    .replace("}", "");

    String[] ivBytes = ivWithoutBrackets.split(",");
    
    byte[] iv = new byte[ivSize];

    for (int i = 0; i < ivSize; i++){
       // iv[i] = (byte) ivBytes[i];
    }

    return null;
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

private static SecretKeySpec getKey(Map<String, String> configMap, String alg){

    if(key == null){
        String symetricKey = "92304f164d72f9f1347f98ab7aecd933aabd832c08d2c724cf79da903abf6718";
        //configMap.get("SYMMETRIC_KEY");
        byte[] keyBytes = hexStringToByteArray(symetricKey);
        //symetricKey.getBytes(StandardCharsets.UTF_8);
        SecretKeySpec newKey = new SecretKeySpec(keyBytes, alg);
        key = newKey;
    }
    return key;
}
*/

public Map<String, String> getConfig() {
        //neste metodo tenho de gerar a chave, e guarda-la no ficheiro

        Map<String, String> config = new HashMap<>();
        File configFile = new File("secureTrans/cryptoConfig.txt");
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
		System.out.println("Config = " + config);
        return config;
}
/* 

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

    public static byte[] hexStringToByteArray(String hex) {
        int length = hex.length();
        byte[] byteArray = new byte[length / 2];
        
        for (int i = 0; i < length; i += 2) {
            byteArray[i / 2] = (byte) ((Character.digit(hex.charAt(i), 16) << 4)  + Character.digit(hex.charAt(i+1), 16));
        }
        return byteArray;
    }
		*/
}