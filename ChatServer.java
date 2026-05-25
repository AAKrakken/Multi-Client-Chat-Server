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

            /*
                Full Duplex Communication using separate Read/Write Threads
             */

            Thread readThread = new Thread(() -> {
                try {
                    while(true) {
                        String msg = reader.readLine();
                        System.out.println("\t\t\t\t"+ msg);
                    }
                } catch(IOException e) {
                    System.out.println("Server Read Exception:- " + e.getMessage());
                }
            });

            Thread writeThread = new Thread(() -> {
                while(true) {
                    String inp = scan.nextLine();
                    writer.println(inp);
                }
            });

            readThread.start();
            writeThread.start();

            readThread.join();
            writeThread.join();
            // socket.close();
        } catch(IOException e) {
            System.out.println("IOException:- " + e.getMessage());
        } catch(InterruptedException e) {
            System.out.println("Thread Interrupted Exception:- " + e.getMessage());
        }
    }
}
