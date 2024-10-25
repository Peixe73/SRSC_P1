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
	SecureTransmission/Utils.java \
    SecureTransmission/secureTransmissionClass.java \
    StreamingService/hjStreamServer/hjStreamServer.java \
    StreamingService/hjUDPproxy/hjUDPproxy.java \
	TestMulticast/MulticastReceiver.java \
	TestMulticast/MulticastSender.java \
	TFTP-master/TFTPClient/src/CheckSum.java \
	TFTP-master/TFTPClient/src/TFTPClient.java \
	TFTP-master/TFTPClient/src/TFTPclientRRQ.java \
	TFTP-master/TFTPClient/src/TFTPclientWRQ.java \
	TFTP-master/TFTPClient/src/TFTPpacket.java \
	TFTP-master/TFTPServer/src/CheckSum.java \
	TFTP-master/TFTPServer/src/TFTPpacket.java \
	TFTP-master/TFTPServer/src/TFTPServer.java \
	TFTP-master/TFTPServer/src/TFTPserverRRQ.java \
	TFTP-master/TFTPServer/src/TFTPserverWRQ.java \

	
default: classes

classes: $(CLASSES:.java=.class)

clean:
	$(RM) *.class