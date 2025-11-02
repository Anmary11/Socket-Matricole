package client_server;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {
        int port = 4321;
        String address = "localhost";

        // try-with-resources per chiudere socket e stream automaticamente
        try (Socket s = new Socket(address, port);
             BufferedReader fromServer = new BufferedReader(new InputStreamReader(s.getInputStream()));
             // PrintWriter con autoFlush = true per evitare di chiamare flush() manualmente
             PrintWriter toServer = new PrintWriter(new OutputStreamWriter(s.getOutputStream()), true);
             // uso BufferedReader per leggere l'intera riga da console (consente spazi)
             BufferedReader console = new BufferedReader(new InputStreamReader(System.in))) {

            System.out.println("Connesso a " + s.getInetAddress() + ":" + s.getPort());

            String line;

            // leggo il prompt dal server e lo mostro
            line = fromServer.readLine();
            if (line == null) throw new IOException("Connessione chiusa dal server");
            System.out.println(line);

            // leggo la riga dall'utente (readLine) invece di in.next()
            String userInput = console.readLine();
            if (userInput == null) userInput = ""; // evita null
            toServer.println(userInput); // invio al server (autoFlush true)

            // aspetto la risposta dal server
            line = fromServer.readLine();
            if (line == null) throw new IOException("Connessione chiusa dal server");
            System.out.println(line);

        } catch (IOException e) {
            System.err.println("Errore client: " + e.getMessage());
            e.printStackTrace();
        }
    }
}