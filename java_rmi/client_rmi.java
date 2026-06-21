// we need only 2 imports as it will jsut call the registry and execute and take the result
import java.rmi.registry;// medium holder i guess as in between and does marshalling and demarshalling
import java.rmi.LocateRegistry;// and to locate the server holding the registry,we have to be explicit

public class rmisyncclient{
    public rmisynclcient(){}// similarly empty constructor

    // no mention of the function - as client will call that through remote execution
    // the remotely executed server function will return the result

    public static void main(String args[]){
        // Locate the remote registry matching the server's host and port
        Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            
        // Look up the remote proxy object (Stub)
        Greeter stub = (Greeter) registry.lookup("GreeterService");

        // This invocation blocks the execution thread until the server responds
        String response = stub.greetHello("RMI Sync");
        System.out.println("Response: " + response);
    }
}