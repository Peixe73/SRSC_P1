import java.net.*;
import java.io.*;
import java.util.*;

import secureTrans.secureTransmissionClass;

public class MulticastReceiver {

    @SuppressWarnings("deprecation")
    public static void main(String[] args ) throws Exception {
	    if( args.length != 2 ) {
		System.err.println("usage: java MulticastReceiver grupo_multicast porto") ;
		System.exit(0) ;
	    }
 
    int port = Integer.parseInt( args[1]) ;
    InetAddress group = InetAddress.getByName( args[0] ) ;

    if( !group.isMulticastAddress() ) {
	System.err.println("Multicast address required...") ;
	System.exit(0) ;
    }

    //MulticastSocket rs = new MulticastSocket(port) ;
	secureTransmissionClass sct = secureTransmissionClass.getInstance();
	Map<String, String> configMap = sct.getConfig();
	//TODO: Talvez tenho que mudar o grupo para estar no metodo joinGroup e isso, porque agr está estático à nascença
	DSTPMulticastSocket rs = new DSTPMulticastSocket(true, port, group, configMap.get("CONFIDENTIALITY"),
	configMap.get("MAC"), configMap.get("SYMMETRIC_KEY"), configMap.get("MACKEY"), sct.getParam());

    rs.joinGroup();

	
    //DatagramPacket p = new DatagramPacket( new byte[65536], 65536 ) ;
    String recvmsg;
	
    do {

        //p.setLength(65536); // resize with max size
	    //rs.receive(p) ;
        //byte[] decryptedP = sct.decrypt(p.getData());
		byte[] decryptedP = rs.receiveMulticastSecure();
        //recvmsg =  new String( decryptedP, 0, p.getLength() ) ; //p.getData()
        recvmsg =  new String( decryptedP, 0, decryptedP.length ) ;

		System.out.println("Msg recebida: "+ recvmsg  ) ;
    } while(!recvmsg.equals("fim!")) ;

    // rs.leave if you want leave from the multicast group ...
    rs.close();
	    
    }
}
