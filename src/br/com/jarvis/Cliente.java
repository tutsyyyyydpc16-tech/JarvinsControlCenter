package br.com.jarvis;

import java.io.*;
import java.net.Socket;

public class Cliente {

    public Cliente(String ip, int porta) {
        this.ip = ip;
        this.porta = porta;
    }

    public String enviarComando(String comando) {

        try (
                Socket socket = new Socket(ip, porta);

                PrintWriter out = new PrintWriter(
                        socket.getOutputStream(), true);

                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

        ) {

            out.println(comando);
            return in.readLine();

        } catch (java.lang.Exception e) {
            return "Erro: " + e.getMessage();
        }
    }

    private final String ip;
    private final int porta;
}

