import java.rmi.*;
import java.rmi.server.*;

public class RMIServer extends UnicastRemoteObject implements MyInterface {
    public RMIServer() throws RemoteException {
        System.out.println("Remote Server is running now!");
    }

    public static void main(String[] args) {
        System.out.println("\nAbhinaba Nath - 231061101170\n");
        try {
            RMIServer server = new RMIServer();
            Naming.rebind("rmiInterface", server);
            System.out.println("Server bound to registry as 'rmiInterface'.");
        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
        }
    }

    public String countInput(String input) throws RemoteException {
        System.out.println("Received input: " + input + " at server!");
        String reply = "You have typed " + input.length() + " letters!!";
        return reply;
    }
}
