package network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {

    public static void sendResult(String formatResult) {

        try (Socket socket = new Socket("127.0.0.1", 5000);
             PrintWriter printWriter = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            printWriter.println(formatResult);
            String response = bufferedReader.readLine();
            System.out.println("Server: " + response);
            printWriter.println("QUIT");

        } catch (IOException e) {
            System.out.println("Could not save to server " + e.getMessage());
        }
    }
}





