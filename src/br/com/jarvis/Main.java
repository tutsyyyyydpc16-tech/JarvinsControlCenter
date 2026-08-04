package br.com.jarvis;

import com.google.gson.Gson;

public class Main {

    public static void main(String[] args) {

        Cliente cliente = new Cliente("192.168.1.18", 5000);

        String resposta = cliente.enviarComando("status");

        Gson gson = new Gson();

        StatusCelular status = gson.fromJson(resposta, StatusCelular.class);

        System.out.println(status.getModelo());
        System.out.println(status.getAndroid());
        System.out.println(status.getBateria());
        System.out.println(status.getArmazenamento());
        System.out.println(status.getArquitetura());
    }
}
