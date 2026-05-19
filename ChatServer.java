package MultiClientChatServer;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {
    private static final int PORT = 5000;
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)){
            System.out.println("Server Listening for connections on port " + PORT);
            Socket socket = serverSocket.accept(); // Blocking call

            System.out.println("Client Connected");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter writer = new PrintWriter(
                    new OutputStreamWriter(socket.getOutputStream()));

            writer.println("Hello from Server!");

            String response = reader.readLine();
            System.out.println("Client responded:- " + response);

            socket.close();

        } catch(IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
