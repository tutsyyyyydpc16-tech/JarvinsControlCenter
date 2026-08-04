package ui;

import model.StatusCelular;

import javax.swing.*;
import java.awt.*;

public class PainelStatus extends JPanel {

    public PainelStatus() {

        setLayout(new GridLayout(5,1,5,5));

        modelo = new JLabel("Modelo: ");
        android = new JLabel("Android: ");
        bateria = new JLabel("Bateria: ");
        armazenamento = new JLabel("Armazenamento: ");
        arquitetura = new JLabel("Arquitetura: ");

        add(modelo);
        add(android);
        add(bateria);
        add(armazenamento);
        add(arquitetura);
    }

    public void atualizar(StatusCelular status) {

        modelo.setText("Modelo: " + status.getModelo());
        android.setText("Android: " + status.getAndroid());
        bateria.setText("Bateria: " + status.getBateria());
        armazenamento.setText("Armazenamento: " + status.getArmazenamento());
        arquitetura.setText("Arquitetura: " + status.getArquitetura());
    }

    private JLabel modelo;
    private JLabel android;
    private JLabel bateria;
    private JLabel armazenamento;
    private JLabel arquitetura;
}
