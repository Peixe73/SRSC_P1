import java.net.*;
import java.io.*;
import java.util.*;

import secureTrans.secureTransmissionClass;



public class MulticastSender {

    public static void main(String[] args ) throws Exception {
	    if( args.length != 3 ) {
		System.err.println("usage: java MulticastSender  grupo_multicast porto time-interval") ;
		System.exit(0) ;
	    }
 
    int more=20; // change if needed, send 20 time a MCAST message
    int port = Integer.parseInt( args[1]) ;
    InetAddress group = InetAddress.getByName( args[0] ) ;
    int timeinterval = Integer.parseInt( args[2]) ;
    String msg;

    if( !group.isMulticastAddress() ) {
	System.err.println("Multicast address required...") ;
	System.exit(0) ;
    }

	secureTransmissionClass sct = secureTransmissionClass.getInstance();
	Map<String, String> configMap = sct.getConfig();
	System.out.println(configMap);
    DSTPMulticastSocket ms = new DSTPMulticastSocket(false, port, group, configMap.get("CONFIDENTIALITY"),
	 configMap.get("MAC"), configMap.get("SYMMETRIC_KEY"), configMap.get("MACKEY"), sct.getParam());

    do {
        String msgsecret="topcsecret message, sent on: ";
        String msgdate = new Date().toString();
        msg=msgsecret+msgdate;

        //byte[] encryptedMsg = sct.encrypt(msg.getBytes());
		byte[] msgBytes = msg.getBytes();
		System.out.println("msgBytes = " + Arrays.toString(msgBytes));
		ms.sendMulticastSecure(msgBytes, port);

		//byte[] msgReceived = ms.receiveMulticastSecure();
		//System.out.println("msg Received = " + msgReceived);
    //ms.send( new DatagramPacket( encryptedMsg, encryptedMsg.length, group, port ) ) ;    
	//ms.send( new DatagramPacket( msg.getBytes(), msg.getBytes().length, group, port ) ) ;

	--more;    // Tirar o comentario se quizer mandar apenas "more" numero de vezes

	try {
	    Thread.sleep(1000*timeinterval);
	} 
	catch (InterruptedException e) { }

    } while( more >0 ) ;
    msg="fim!";
    //ms.send( new DatagramPacket( msg.getBytes(), msg.getBytes().length, group, port ) ) ;
	ms.sendMulticastSecure(msg.getBytes(), port);
    ms.close(); 
    }
}

