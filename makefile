JFLAGS = -g
JC = javac
.SUFFIXES: .java .class
.java.class:
	$(JC) $(JFLAGS) $*.java

# This uses the line continuation character (\) for readability
# You can list these all on a single line, separated by a space instead.
# If your version of make can't handle the leading tabs on each
# line, just remove them (these are also just added for readability).
CLASSES = \
	src/SecureTransmission/Utils.java \
    src/SecureTransmission/DSTPMulticastSocket.java \
	src/SecureTransmission/DSTPSocket.java \
    src/StreamingService/hjStreamServer.java \
    src/StreamingService/hjUDPproxy.java \
	src/TestMulticast/MulticastReceiver.java \
	src/TestMulticast/MulticastSender.java \
	src/TFTP-master/TFTPClient/src/CheckSum.java \
	src/TFTP-master/TFTPClient/src/TFTPClient.java \
	src/TFTP-master/TFTPClient/src/TFTPclientRRQ.java \
	src/TFTP-master/TFTPClient/src/TFTPclientWRQ.java \
	src/TFTP-master/TFTPClient/src/TFTPpacket.java \
	src/TFTP-master/TFTPServer/src/CheckSum.java \
	src/TFTP-master/TFTPServer/src/TFTPpacket.java \
	src/TFTP-master/TFTPServer/src/TFTPServer.java \
	src/TFTP-master/TFTPServer/src/TFTPserverRRQ.java \
	src/TFTP-master/TFTPServer/src/TFTPserverWRQ.java \

	
default: classes

classes: $(CLASSES:.java=.class)

clean:
	$(RM) *.class