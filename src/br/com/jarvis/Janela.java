package br.com.jarvis;

import ui.*;

import javax.swing.*;
import java.awt.*;

public class Janela extends JFrame {

    public Janela() {

        setTitle("Jarvis Control Center");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        CardLayout cardLayout = new CardLayout();

        JPanel painelCentral = new JPanel(cardLayout);

        PainelDashboard dashboard = new PainelDashboard();
        PainelArquivos arquivos = new PainelArquivos();

        painelCentral.add(dashboard, "dashboard");
        painelCentral.add(arquivos, "arquivos");

        PainelLateral lateral = new PainelLateral(cardLayout, painelCentral);

        add(lateral, BorderLayout.WEST);
        add(painelCentral, BorderLayout.CENTER);

        setVisible(true);
    }
}
