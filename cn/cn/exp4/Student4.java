import java.io.*;
import java.net.*;

class Student4 {
    public static void main(String args[]) throws IOException {
        System.out.println("\nAbhinaba Nath - 231061101170\n");
        Socket s = new Socket("127.0.0.1", 7777);
        if (s.isConnected()) {
            System.out.println("connected to server");
        }
        FileOutputStream fout = new FileOutputStream("C:\\cn\\exp4\\received.txt");
        DataInputStream din = new DataInputStream(s.getInputStream());
        int r;
        while ((r = din.read()) != -1) {
            fout.write((char) r);
        }
        fout.close();
        din.close();
        s.close();
    }
}
