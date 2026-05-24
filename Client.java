package MultiClientChatServer;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    private static final String remoteHost = "localhost";
    private static final int PORT = 5000;
    public static void main(String[] args) {
        try (Socket clientSocket = new Socket(remoteHost, PORT)) {
            System.out.println("client connected to server.");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream()));

            PrintWriter writer = new PrintWriter(
                    new OutputStreamWriter(clientSocket.getOutputStream()), true);

            Scanner scan = new Scanner(System.in);

            while(true) {
                System.out.println("Enter message to send to server:> ");
                String msg = scan.nextLine();

                writer.println(msg);

                System.out.println("\t\tWaiting for Server to send message...");
                String serverMsg = reader.readLine();
                System.out.println("\t\tServer responded:- " + serverMsg);
            }

        } catch(IOException e) {
            System.out.println("IOException:- " + e.getMessage());
        }
    }
}
