package ui;

import cliente.Cliente;
import com.google.gson.Gson;
import model.StatusCelular;

import javax.swing.*;
import java.awt.*;

public class PainelBotoes extends JPanel {

    public PainelBotoes(PainelStatus painelStatus) {

        this.painelStatus = painelStatus;

        setLayout(new FlowLayout());

        JButton btnAtualizar = new JButton("Atualizar");
        JButton btnVibrar = new JButton("Vibrar");
        JButton btnNotificar = new JButton("Notificar");

        add(btnAtualizar);
        add(btnVibrar);
        add(btnNotificar);

        btnAtualizar.addActionListener(e -> atualizarStatus());
        btnVibrar.addActionListener(e -> vibrar());
        btnNotificar.addActionListener(e -> notificar());

        Timer timer = new Timer(2000, e -> atualizarStatus());
        timer.start();
    }

    private void atualizarStatus() {

        try {

            Cliente cliente = new Cliente("192.168.1.18", 5000);

            String resposta = cliente.enviarComando("status");

            Gson gson = new Gson();

            StatusCelular status =
                    gson.fromJson(resposta, StatusCelular.class);

            painelStatus.atualizar(status);

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível conectar ao celular."
            );

            ex.printStackTrace();

        }
    }

    private void vibrar() {

        try {

            Cliente cliente = new Cliente("192.168.1.18", 5000);

            cliente.enviarComando("vibrar");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void notificar() {

        try {

            Cliente cliente = new Cliente("192.168.1.18", 5000);

            cliente.enviarComando("notificar");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private final PainelStatus painelStatus;
}
