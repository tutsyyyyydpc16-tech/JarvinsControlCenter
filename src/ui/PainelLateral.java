package ui;

import javax.swing.*;
import java.awt.*;

public class PainelLateral extends JPanel {

    public PainelLateral(CardLayout cardLayout, JPanel painelCentral) {

        setLayout(new GridLayout(10,1,5,5));

        JButton btndash = new JButton("Dashboard");
        JButton btnArq = new JButton("Arquivos");
        JButton btnCam = new JButton("Câmera");
        JButton btnClip = new JButton("Clipboard");
        JButton btnConfig = new JButton("Config");

        add(btndash);
        add(btnArq);
        add(btnCam);
        add(btnClip);
        add(btnConfig);

        btndash.addActionListener(e -> cardLayout.show(painelCentral, "dashboard"));
        btnArq.addActionListener(e -> cardLayout.show(painelCentral, "arquivos"));
        btnCam.addActionListener(e -> JOptionPane.showMessageDialog(this, "Em breve"));
        btnClip.addActionListener(e -> JOptionPane.showMessageDialog(this, "Em breve"));
        btnConfig.addActionListener(e -> JOptionPane.showMessageDialog(this, "Em breve"));

    }
}
