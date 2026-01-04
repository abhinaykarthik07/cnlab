import java.rmi.*;
import java.io.*;

public class RMIClient {
    public static void main(String[] args) {
        System.out.println("\nAbhinaba Nath - 231061101170\n");
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            MyInterface obj = (MyInterface) Naming.lookup("rmi://localhost/rmiInterface");
            System.out.println("Type something...");
            String input = br.readLine();
            System.out.println(obj.countInput(input));
        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
        }
    }
}
