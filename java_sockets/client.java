import java.io.*;
import java.net.*;
import java.util.Scanner;

public class GreetingClient {
    public static void main(String[] args) throws IOException {
        // 1. Get the name from the user via the console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter your name: ");
        String name = scanner.nextLine();

        // 2. Connect to the server
        Socket socket = new Socket("localhost", 5000);
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        // 3. Send the name to the server
        out.println(name);

        // 4. Read the personalized greeting from the server
        String response = in.readLine();
        System.out.println("Server says: " + response);

        // 5. Clean up
        socket.close();
        scanner.close();
    }
}