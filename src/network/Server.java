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
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(client.getInputStream()));  // tar emot text från klienten
                    PrintWriter printWriter = new PrintWriter(client.getOutputStream(), true);  // skrivare för att skicka svar till klienten
                    System.out.println("Client connected");
                    String line;
                    while ((line = bufferedReader.readLine()) != null) { // läser in text från klienten rad för rad så länge anslutningen är öppen
                        if (line.equalsIgnoreCase("QUIT")) {
                            System.out.println("Client disconnected.");  // loggar att klienten kopplar ner
                            break;  // klientens loop stängs och serven väntar på nästa klient
                        }
                        Files.writeString(
                                file,
                                line + "\n",
                                StandardOpenOption.CREATE,
                                StandardOpenOption.APPEND
                        );
                        printWriter.println("Saved to file: " + line);  // skickar bekräftelse till klienten
                    }
                } catch (IOException e) {
                    System.out.println("Server error " + e.getMessage());
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}