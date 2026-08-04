package ui;

import javax.swing.*;
import java.awt.*;

public class PainelLateral extends JPanel {

    public PainelLateral() {

        setLayout(new GridLayout(6 ,1));

        add(new JButton("Dashboard"));
        add(new JButton("Arquivos"));
        add(new JButton("Câmera"));
        add(new JButton("Clipboard"));
        add(new JButton("Config"));
        add(new JButton("Sair"));

    }
}
