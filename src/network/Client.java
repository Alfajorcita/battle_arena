package network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {

    public static void sendResult(String formatResult) {

        try (Socket socket = new Socket("127.0.0.1", 5000);
             PrintWriter printWriter = new PrintWriter(socket.getOutputStream(), true); // skickar text till server direct
             BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()))) { // tar emot textsvaret som server skickar

            printWriter.println(formatResult); // skickar innehåll från formatResult
            String response = bufferedReader.readLine(); // pausar koden och väntar på att läsa en rad med text som svar fråns servern
            System.out.println("Server: " + response); // skriver ut serverns svar hos klienten
            printWriter.println("QUIT"); // signalerar att klienten är klar och kopplar ner

        } catch (IOException e) {
            System.out.println("Could not save to server " + e.getMessage());
        }
    }
}





