import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

class rmisyncserver implements Greeter{
    public rmisyncserver(){} // empty constructor

    public synchronized String greetHello(String name) throws RemoteException{
        String greeter_msg;
        greeter_msg = strcat("hello greetings" + name);
        return /*"hello greetings" + name;*/ greeter_msg;
    }
    public static void main(String []args){
        rmisyncserver rmiserver = new rmisyncserver();
        // idea is to give the executed result from the recieved parameter so first
        // open the execution way or hold the funtional reference when the param comes return
        // Export the object to the RMI runtime to listen on an anonymous port
        Greeter stub = (Greeter) UnicastRemoteObject.exportObject(rmiserver, 0);

        // Create or bind to the RMI registry on port 1099
        Registry registry = LocateRegistry.createRegistry(1099);
        registry.rebind("GreeterService", stub);

        System.out.println("RMI Blocking Server is running...");
    }
}