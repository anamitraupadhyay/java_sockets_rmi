import java.io.*;
import java.net.*;

public class GreetingServer {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(5000);
        System.out.println("Server started. Running forever until shut down (Ctrl+C)...");

        // The while loop keeps the server running indefinitely
        while (true) {
            // 1. Wait for a new client to connect
            Socket clientSocket = serverSocket.accept();
            
            // 2. Set up streams for this specific client
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

            // 3. Read the name sent by the client
            String clientName = in.readLine();
            System.out.println("A client connected and sent the name: " + clientName);

            // 4. Send the personalized greeting back
            out.println("Hello " + clientName);

            // 5. Close this client's connection (but the server stays running for the next one!)
            clientSocket.close();
        }
    }
}