import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Greeter extends Remote {
    String greetHello(String name) throws RemoteException;
}
/*
// 1. THE INTERFACE (Must extend Remote)
public interface MyAPI extends java.rmi.Remote {
    public String doWork() throws java.rmi.RemoteException;
}

// 2. THE SERVER 
// Note: reg.rebind() has NO left side!
public class Server {
    public static void main(String[] args) throws Exception {
        java.rmi.registry.Registry reg = java.rmi.registry.LocateRegistry.createRegistry(1099);
        MyAPI stub = new MyImpl(); // Assuming MyImpl implements MyAPI
        
        reg.rebind("MyService", stub); // <--- Void method. Just fire and forget.
    }
}

// 3. THE CLIENT
// Note: reg.lookup() HAS a left side, and must be cast (MyAPI).
public class Client {
    public static void main(String[] args) throws Exception {
        java.rmi.registry.Registry reg = java.rmi.registry.LocateRegistry.getRegistry("localhost", 1099);
        
        MyAPI stub = (MyAPI) reg.lookup("MyService"); // <--- Catch it and cast it!
        String result = stub.doWork(); 
    }
}
*/