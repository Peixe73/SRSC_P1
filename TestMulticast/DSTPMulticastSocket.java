import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.net.*;
import java.util.Arrays;
import java.security.spec.AlgorithmParameterSpec;

public class DSTPMulticastSocket extends DSTPSocket {

    private MulticastSocket multicastSocket;
    private InetAddress groupAddress;

    // Constructor for Multicast with specific port and multicast address
    public DSTPMulticastSocket(boolean isReceiver,int port, InetAddress multicastGroup, String encryptionAlgorithm, String macAlgorithm, String encKey, String macKey, AlgorithmParameterSpec param) throws Exception {
        super(port, encryptionAlgorithm, macAlgorithm, encKey, macKey, param);
		//multicastSocket = new MulticastSocket(null);
		//port = multicastSocket.getLocalPort();
		//System.out.println("Port = " + port);
		if (isReceiver)	{
			multicastSocket = new MulticastSocket(port);
		} else {
			multicastSocket = new MulticastSocket();
		}
        this.groupAddress = multicastGroup;
    }

    // Join the multicast group
    public void joinGroup() throws Exception {
        multicastSocket.joinGroup(groupAddress);
    }

    // Leave the multicast group
    public void leaveGroup() throws Exception {
        multicastSocket.leaveGroup(groupAddress);
    }

    // Send multicast message securely
    public void sendMulticastSecure(byte[] message, int port) throws Exception {
        // Encrypt and HMAC the message using the sendSecure method
        sendSecure(message, groupAddress, port);
    }

    // Receive a secure multicast message
    public byte[] receiveMulticastSecure() throws Exception {
		System.out.println("Receiving multicast secure message...");
        byte[] buffer = new byte[65535];  // Buffer for receiving data
		System.out.println("Buffer size: " + buffer.length);
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
		System.out.println("Packet size: " + packet.getLength());
        
        multicastSocket.receive(packet);  // Receive the multicast packet
		return receiveSecureMulticast(packet);
		//System.out.println("Packet received. Length: " + packet.getLength());

        // Decrypt and verify the message using the receiveSecure method from DSTPSocket
        //return receiveSecure(packet);
    }
}