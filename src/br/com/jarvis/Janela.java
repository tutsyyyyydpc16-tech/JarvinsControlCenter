package br.com.jarvis;

import ui.PainelBotoes;
import ui.PainelDashboard;
import ui.PainelLateral;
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

        PainelLateral lateral = new PainelLateral();
        PainelDashboard dashboard = new PainelDashboard();

        add(lateral, BorderLayout.WEST);
        add(dashboard, BorderLayout.CENTER);

        setVisible(true);
    }
}
