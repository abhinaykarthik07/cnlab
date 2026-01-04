import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class udpBaseServer {
    public static void main(String[] args) throws IOException {
        System.out.println("\nAbhinaba Nath - 231061101170\n");
        DatagramSocket ds = new DatagramSocket(1234);
        byte[] receive = new byte[65535];
        DatagramPacket DpReceive = null;
        while (true) {
            DpReceive = new DatagramPacket(receive, receive.length);
            ds.receive(DpReceive);
            System.out.println("Client: " + data(receive));
            if (data(receive).toString().equals("bye")) {
                System.out.println("Client sent bye..EXITING");
                break;
            }
            receive = new byte[65535];
        }
        ds.close();
    }

    public static StringBuilder data(byte[] a) {
        if (a == null)
            return null;
        StringBuilder ret = new StringBuilder();
        int i = 0;
        while (a[i] != 0) {
            ret.append((char) a[i]);
            i++;
        }
        return ret;
    }
}
