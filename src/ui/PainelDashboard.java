package ui;

import javax.swing.*;
import java.awt.*;

public class PainelDashboard extends JPanel {

    public PainelDashboard() {

        setLayout(new BorderLayout());

        PainelStatus status = new PainelStatus();
        PainelBotoes botoes = new PainelBotoes(status);

        add(status, BorderLayout.CENTER);
        add(botoes, BorderLayout.SOUTH);

    }
}
