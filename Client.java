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

            Thread readThread = new Thread(() -> {
                while(true) {
                    try {
                        String msg = reader.readLine(); // Blocking
                        System.out.println("\t\t\t\t" + msg);
                    } catch (IOException e) {
                        System.out.println("Client Reading Exception:- " + e.getMessage());
                    }
                }
            });

            Thread writeThread = new Thread(() -> {
                while(true) {
                    String msg = scan.nextLine(); // Blocking
                    writer.println(msg);
                }
            });

            readThread.start();
            writeThread.start();

            readThread.join();
            writeThread.join();

        } catch(IOException e) {
            System.out.println("IOException:- " + e.getMessage());
        } catch(InterruptedException e) {
            System.out.println("Thread Interrupted:- " + e.getMessage());
        }
    }
}
