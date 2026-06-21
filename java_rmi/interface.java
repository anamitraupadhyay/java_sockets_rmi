import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Greeter extends Remote {
    String greetHello(String name) throws RemoteException;
}