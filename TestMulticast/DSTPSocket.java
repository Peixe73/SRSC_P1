import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import java.security.spec.AlgorithmParameterSpec;

public class DSTPSocket extends DatagramSocket {
    
    private SecretKeySpec encryptionKey;
	private AlgorithmParameterSpec param;
    private SecretKeySpec hmacKey;
    private Cipher cipher;
    private Mac mac;
    private int sequenceNumber = 0;  // Used to track message sequence

    // Constructor to initialize DSTPSocket and cryptographic parameters
    public DSTPSocket(int port, String encryptionAlgorithm, String macAlgorithm, String encKey, String macKey, AlgorithmParameterSpec param) throws Exception {
        //super(port);
        this.encryptionKey = new SecretKeySpec(hexStringToByteArray(encKey), encryptionAlgorithm.split("/")[0]);
		this.param = param;
        this.hmacKey = new SecretKeySpec(hexStringToByteArray(macKey), macAlgorithm);
        this.cipher = Cipher.getInstance(encryptionAlgorithm);
        this.mac = Mac.getInstance(macAlgorithm);
        this.mac.init(hmacKey);
    }

    // Secure send method
    public void sendSecure(byte[] message, InetAddress address, int port) throws Exception {
        // Encrypt the message
        cipher.init(Cipher.ENCRYPT_MODE, encryptionKey, param);
        byte[] encryptedMessage = cipher.doFinal(message);

        // Create the sequence number (4 bytes) and increment it
        byte[] sequenceBytes = intToByteArray(sequenceNumber++);
        
        // Combine the sequence number and the encrypted message
        byte[] toSend = new byte[sequenceBytes.length + encryptedMessage.length];
        System.arraycopy(sequenceBytes, 0, toSend, 0, sequenceBytes.length);
        System.arraycopy(encryptedMessage, 0, toSend, sequenceBytes.length, encryptedMessage.length);

        // Generate HMAC for the combined message
        byte[] hmac = mac.doFinal(toSend);
        
        // Append the HMAC to the final packet
        byte[] packet = new byte[toSend.length + hmac.length];
        System.arraycopy(toSend, 0, packet, 0, toSend.length);
        System.arraycopy(hmac, 0, packet, toSend.length, hmac.length);

        // Send the packet
        DatagramPacket datagramPacket = new DatagramPacket(packet, packet.length, address, port);
        super.send(datagramPacket);
		System.out.println("Sent: " + new String(datagramPacket.getData()));
    }

    // Secure receive method
    public byte[] receiveSecure(DatagramPacket packet) throws Exception {
        super.receive(packet);  // Receive the packet
        
        byte[] receivedData = packet.getData();
        int receivedLength = packet.getLength();

        // Extract the sequence number (4 bytes)
        byte[] receivedSeqNum = Arrays.copyOfRange(receivedData, 0, 4);
        int receivedSeqNumInt = byteArrayToInt(receivedSeqNum);

        // Extract the HMAC (last N bytes)
        int macLength = mac.getMacLength();
        byte[] receivedHmac = Arrays.copyOfRange(receivedData, receivedLength - macLength, receivedLength);

        // Extract the encrypted message with sequence number
        byte[] encryptedMessageWithSeq = Arrays.copyOfRange(receivedData, 0, receivedLength - macLength);

        // Verify the HMAC
        byte[] calculatedHmac = mac.doFinal(encryptedMessageWithSeq);
        if (!Arrays.equals(receivedHmac, calculatedHmac)) {
            throw new SecurityException("Invalid HMAC: Message might have been tampered with.");
        }

        // Decrypt the message
        byte[] encryptedMessage = Arrays.copyOfRange(encryptedMessageWithSeq, 4, encryptedMessageWithSeq.length);
        cipher.init(Cipher.DECRYPT_MODE, encryptionKey, param);
        return cipher.doFinal(encryptedMessage);  // Return decrypted plaintext
    }

	public byte[] receiveSecureMulticast(DatagramPacket packet) throws Exception {
		byte[] receivedData = packet.getData();
        int receivedLength = packet.getLength();

        // Extract the sequence number (4 bytes)
        byte[] receivedSeqNum = Arrays.copyOfRange(receivedData, 0, 4);
        int receivedSeqNumInt = byteArrayToInt(receivedSeqNum);

        // Extract the HMAC (last N bytes)
        int macLength = mac.getMacLength();
        byte[] receivedHmac = Arrays.copyOfRange(receivedData, receivedLength - macLength, receivedLength);

        // Extract the encrypted message with sequence number
        byte[] encryptedMessageWithSeq = Arrays.copyOfRange(receivedData, 0, receivedLength - macLength);

        // Verify the HMAC
        byte[] calculatedHmac = mac.doFinal(encryptedMessageWithSeq);
        if (!Arrays.equals(receivedHmac, calculatedHmac)) {
            throw new SecurityException("Invalid HMAC: Message might have been tampered with.");
        }

        // Decrypt the message
        byte[] encryptedMessage = Arrays.copyOfRange(encryptedMessageWithSeq, 4, encryptedMessageWithSeq.length);
        cipher.init(Cipher.DECRYPT_MODE, encryptionKey, param);
        return cipher.doFinal(encryptedMessage);  // Return decrypted plaintext

	}

    // Helper method to convert int to byte array
    private byte[] intToByteArray(int value) {
        return new byte[] {
            (byte)(value >> 24),
            (byte)(value >> 16),
            (byte)(value >> 8),
            (byte)value
        };
    }

    // Helper method to convert byte array to int
    private int byteArrayToInt(byte[] b) {
        return (b[0] << 24) + ((b[1] & 0xFF) << 16) + ((b[2] & 0xFF) << 8) + (b[3] & 0xFF);
    }

	public static byte[] hexStringToByteArray(String hex) {
        int length = hex.length();
        byte[] byteArray = new byte[length / 2];
        
        for (int i = 0; i < length; i += 2) {
            byteArray[i / 2] = (byte) ((Character.digit(hex.charAt(i), 16) << 4)  + Character.digit(hex.charAt(i+1), 16));
        }
        return byteArray;
    }
}
