package br.com.jarvis;

public class Main {

    public static void main(String[] args) {

        Cliente cliente = new Cliente("192.168.1.18", 5000);

        String resposta = cliente.enviarComando("status");

        System.out.println(resposta);
    }
}
