package MultiClientChatServer;

import jdk.internal.util.xml.impl.Input;

import java.io.*;
import java.net.Socket;

public class Client {
    private static final String remoteHost = "localhost";
    private static final int PORT = 5000;
    public static void main(String[] args) {
        try (Socket clientSocket = new Socket(remoteHost, PORT)) {
            System.out.println("client connected to server.");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream()));

            PrintWriter writer = new PrintWriter(
                    new OutputStreamWriter(clientSocket.getOutputStream()));

            String msg = reader.readLine();
            System.out.println("Server sent:- " + msg);

            writer.println("Hello from Client");

        } catch(IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
