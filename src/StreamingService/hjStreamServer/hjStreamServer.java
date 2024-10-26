package StreamingService.hjStreamServer;

/*
* hjStreamServer.java 
* Streaming server: emitter of video streams (movies)
* Can send in unicast or multicast IP for client listeners
* that can play in real time the transmitted movies
*/

import java.io.*;
import java.net.*;

import SecureTransmission.DSTPMulticastSocket;
import SecureTransmission.DSTPSocket;

class hjStreamServer {

	static public void main( String []args ) throws Exception {
	        if (args.length != 4) // era 3
	        {
	         System.out.println("Use: hjStramSrver <movie> <ip-multicast-address> <port> <Nbr-of-frames>");
	         System.out.println("Ex: hjStreamSrver  <movie> 224.2.2.2 9000 1");
			 System.out.println("use -1 to see the complete movie");		 		 
	         System.out.println(" or: hjStreamSrver  <movie> <ip-unicast-address> <port>");
	         System.out.println("Ex: hjStreamSrver  <movie> 127.0.0.1 10000");		 		 		 

		 
	         System.exit(-1);
	         }
      
		int size;
		int count = 0;
 		long time;
		DataInputStream g = new DataInputStream( new FileInputStream(args[0]) );
		byte[] buff = new byte[4096]; //65000

		InetSocketAddress addr = new InetSocketAddress(args[1],Integer.parseInt(args[2]));

		//para unicast
		//DSTPSocket s = new DSTPSocket();

		//para multicast
		DSTPMulticastSocket ms = new DSTPMulticastSocket(false, addr.getPort(), addr.getAddress());

		DatagramPacket p=new DatagramPacket(buff,buff.length, addr);
		long t0 = System.nanoTime(); // tempo de referencia
		long q0 = 0;

		while ( g.available() > 0 ) {
			size = g.readShort();
			time = g.readLong();

			if ( count == 0 ) q0 = time; // tempo de referencia no stream
			count += 1;

			g.readFully(buff, 0, size); //used to be size

			System.out.println("size = " + buff.length);

			byte[] toSend = new byte[size];

			System.arraycopy(toSend, 0, buff, 0, size);

			//p.setData(sct.encrypt(buff), 0, size ); // mine

			//p.setSocketAddress( addr );
			long t = System.nanoTime();

			//Thread.sleep(100);

			//Thread.sleep( Math.max(0, ((time-q0)-(t-t0))/1000000) );

			//para multicast
			ms.sendSecure(toSend, addr.getPort());
			//ms.sendSecure(buff, addr.getPort());

			//para unicast
			//s.sendSecure(buff, addr.getAddress(), addr.getPort());;

			//System.out.print( "." );
			System.out.println("count = " + count);

			if(count == Integer.parseInt(args[3])) break;
		}

		System.out.println("\nEND ! packets with frames sent: "+count);
	}

}
