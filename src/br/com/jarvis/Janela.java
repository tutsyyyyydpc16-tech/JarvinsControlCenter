package br.com.jarvis;

import ui.PainelBotoes;
import ui.PainelStatus;

import javax.swing.*;
import java.awt.*;

public class Janela extends JFrame {

    public Janela() {

        setTitle("Jarvis Control Center");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        PainelStatus painelStatus = new PainelStatus();
        PainelBotoes painelBotoes = new PainelBotoes(painelStatus);

        add(painelStatus, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        setVisible(true);
    }
}
