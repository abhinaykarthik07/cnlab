import java.io.*;

public class Rs232c {
    public static void main(String[] args) {
        System.out.println("\nAbhinaba Nath - 231061101170\n");
        try {
            FileOutputStream out = new FileOutputStream("COM1_simulated.txt");
            String msg = "Transferred";
            out.write(msg.getBytes());
            out.flush();
            out.close();

            FileInputStream in = new FileInputStream("COM1_simulated.txt");
            int i;
            System.out.print("");
            while ((i = in.read()) != -1) {
                System.out.print((char) i);
            }
            in.close();

            System.out.println("");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
