package client_server;

import java.io.*;
import java.net.*;

public class Server {

  
    public static class Studente {
        int matricola;
        String nome;
        String cognome;
        String data;

        public Studente(int m, String n, String c, String d) {
            matricola = m;
            nome = n;
            cognome = c;
            data = d;
        }

        public int getMatricola() { return matricola; }
        public String getNome() { return nome; }
        public String getCognome() { return cognome; }
        public String getData() { return data; }
    }

    public static void main(String[] args) {
        Studente[] classe = new Studente[10];
        classe[0] = new Studente(1, "df", "df", "kgm");
        classe[1] = new Studente(2, "df", "df", "kgm");
        classe[2] = new Studente(3, "df", "df", "kgm");
        classe[3] = new Studente(4, "df", "df", "kgm");
        classe[4] = new Studente(5, "df", "df", "kgm");
        classe[5] = new Studente(6, "df", "df", "kgm");
        classe[6] = new Studente(7, "df", "df", "kgm");
        classe[7] = new Studente(8, "df", "df", "kgm");
        classe[8] = new Studente(9, "df", "df", "kgm");
        classe[9] = new Studente(10, "df", "df", "kgm");

        // try-with-resources per ServerSocket
        try (ServerSocket listen_socket = new ServerSocket(4321)) {
            System.out.println("Server in ascolto sulla porta 4321...");

            while (true) {
                // accetta connessione (qui rimane single-thread)
                try (Socket conn = listen_socket.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                     PrintStream out = new PrintStream(conn.getOutputStream())) {

                    System.out.println("Connessione accettata da " + conn.getInetAddress());

                    out.println("Benvenuto, inserisci la matricola: ");

                    String line = in.readLine();
                    if (line == null) {
                        System.out.println("Client chiuso senza inviare dati");
                        continue;
                    }

                    // validazione input: controllo che sia un intero
                    int m;
                    try {
                        m = Integer.parseInt(line.trim());
                    } catch (NumberFormatException ex) {
                        out.println("Input non valido. Invia un numero intero.");
                        continue;
                    }

                    boolean trovato = false;
                    int pos = -1;
                    for (int i = 0; i < classe.length; i++) {
                        if (classe[i] != null && m == classe[i].getMatricola()) {
                            trovato = true;
                            pos = i;
                            break;
                        }
                    }

                    if (trovato) {
                        Studente s = classe[pos];
                        // restituisco dati formattati
                        out.println(s.getMatricola() + " " + s.getNome() + " " + s.getCognome() + " " + s.getData());
                    } else {
                        out.println("studente non trovato");
                    }

                } catch (IOException e) {
                    System.err.println("Errore connessione client: " + e.getMessage());
                    e.printStackTrace();
                }
            }

        } catch (IOException e) {
            System.err.println("Errore server: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
