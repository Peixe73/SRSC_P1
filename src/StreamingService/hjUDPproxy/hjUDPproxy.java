package StreamingService.hjUDPproxy;


/* hjUDPproxy, for use in 2024
 */

import java.io.FileInputStream;
import java.io.InputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.MulticastSocket;
import java.net.InetSocketAddress;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.util.Arrays;
import java.util.Properties;
import java.util.Set;
import java.util.stream.Collectors;

import SecureTransmission.DSTPMulticastSocket;
import SecureTransmission.DSTPSocket;


class hjUDPproxy {
    public static void main(String[] args) throws Exception {
if (args.length != 2)
        {
        System.out.println("Use: hjUDPproxy <endpoint1> <endpoint2>");
        System.out.println("<endpoint1>: endpoint for receiving stream");
        System.out.println("<endpoint2>: endpoint of media player");
	
	System.out.println("Ex: hjUDPproxy 224.2.2.2:9000  127.0.0.1:8888");
	System.out.println("Ex: hjUDPproxy 127.0.0.1:10000 127.0.0.1:8888");
	System.exit(0);
	}
	
	String remote=args[0]; // receive mediastream from this rmote endpoint
	String destinations=args[1]; //resend mediastream to this destination endpoint	

        SocketAddress inSocketAddress = parseSocketAddress(remote);
        Set<SocketAddress> outSocketAddressSet = Arrays.stream(destinations.split(",")).map(s -> parseSocketAddress(s)).collect(Collectors.toSet());

        // Manage this according to your required setup, namely
	// if you want to use unicast or multicast channels

        // If listen a remote unicast server try the remote config
        // uncomment the following line
	
	//DatagramSocket inSocket = new DatagramSocket(inSocketAddress); 

        //para unicast
        //DSTPSocket inSocket = new DSTPSocket(inSocketAddress);

        //para multicast
        
        String[] inAdrString = args[0].split(":");

        System.out.println(" addr = " + inAdrString[0] + " port = " + inAdrString[1]);
        InetSocketAddress inAddr = new InetSocketAddress( inAdrString[0] ,Integer.parseInt(inAdrString[1]));
        DSTPMulticastSocket inSocket = new DSTPMulticastSocket(true, inAddr.getPort(), inAddr.getAddress());

        inSocket.joinGroup();

	// If listen a remote multicast server using IP Multicasting
        // addressing (remember IP Multicast Range) and port 
	// uncomment the following two lines

	//MulticastSocket ms = new MulticastSocket(9000);
	//ms.joinGroup(InetAddress.getByName("224.2.2.2"));

	int countframes=0;
        DatagramSocket outSocket = new DatagramSocket();

        //era aqui a criação do buffer
        while (true) {

            byte[] buffer = new byte[5000]; //era 4096
            DatagramPacket inPacket = new DatagramPacket(buffer, buffer.length); //meu
	    // If listen a remote unicast server
	    // uncomment the following line

            //for unicast
	    //buffer = inSocket.receiveSecure(inPacket);  // if remote is unicast //meu //meu

            //for mulitcast
            buffer = inSocket.receiveSecure(inPacket);

            System.out.println(" buffer = " + new String(buffer));

            System.out.println(" \n\n\n\n buffer.len = " + buffer.length);

            /* stor
             DatagramPacket inPacket = new DatagramPacket(buffer, buffer.length); //meu

	    inSocket.receive(inPacket);  // if remote is unicast //meu
             */

	    // If listen a remote multcast server
	    // uncomment the following line

            //ms.receive(inPacket);          // if remote is multicast

	    // Just for debug... 
            //countframes++;
            //System.out.println(":"+countframes);           // debug	    
            //System.out.print(":");           // debug
            for (SocketAddress outSocketAddress : outSocketAddressSet) 
		{
                        System.out.println("\n\n\n\n\n\n  outSocketAdr = " + outSocketAddress.toString() + " \n\n\n\n\n\n");
                outSocket.send(new DatagramPacket(buffer, buffer.length, outSocketAddress));
            }
        }
    }

    private static InetSocketAddress parseSocketAddress(String socketAddress) 
    {
        String[] split = socketAddress.split(":");
        String host = split[0];
        int port = Integer.parseInt(split[1]);
        return new InetSocketAddress(host, port);
    }
}
