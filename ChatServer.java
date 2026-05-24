package MultiClientChatServer;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class ChatServer {
    private static final int PORT = 5000;
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)){
            System.out.println("Server Listening for connections on port " + PORT);
            Socket socket = serverSocket.accept(); // Blocking call

            System.out.println("Server Connected to Client.");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter writer = new PrintWriter(
                    new OutputStreamWriter(socket.getOutputStream()), true);

            Scanner scan = new Scanner(System.in);

            while(true) {
                System.out.println("\t\t\tWaiting for Client to send message...");
                String clientMsg = reader.readLine();
                System.out.println("\t\t\tClient sent:- " + clientMsg);

                System.out.println("Enter message to send to Client:>");
                String msg = scan.nextLine();
                writer.println(msg);
            }

            // socket.close();
        } catch(IOException e) {
            System.out.println("IOException:- " + e.getMessage());
        }
    }
}
