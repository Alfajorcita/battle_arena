package network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class Server {

    public static void main(String[] args) {
        Path file = Paths.get("server.txt");
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server connected on port 5000");
            while (true) {
                System.out.println("Waiting for next client");
                try (Socket client = serverSocket.accept()) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(client.getInputStream()));
                    PrintWriter printWriter = new PrintWriter(client.getOutputStream(), true);
                    System.out.println("Client connected");
                    String line;
                    while ((line = bufferedReader.readLine()) != null) {
                        if (line.equalsIgnoreCase("QUIT")) {
                            System.out.println("Client disconnected.");
                            break;
                        }
                        Files.writeString(
                                file,
                                line + "\n",
                                StandardOpenOption.CREATE,
                                StandardOpenOption.APPEND
                        );
                        printWriter.println("Saved to file: " + line);
                    }
                } catch (IOException e) {
                    System.out.println("Server error " + e.getMessage());
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}