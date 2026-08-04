package ui;

import model.ArquivoCelular;

import javax.swing.*;
import java.awt.*;

public class PainelArquivos extends JPanel {

    public PainelArquivos() {

        setLayout(new BorderLayout());

        modeloLista = new DefaultListModel<>();

        lista = new JList<>(modeloLista);

        add(new JScrollPane(lista), BorderLayout.CENTER);

        modeloLista.addElement("📂 Downloads");
        modeloLista.addElement("📂 Pictures");
        modeloLista.addElement("📄 foto.png");
        modeloLista.addElement("📄 musica.mp3");

    }

    public void atualizar(ArquivoCelular[] arquivos) {

        modeloLista.clear();

        for (ArquivoCelular arquivo : arquivos) {

            if (arquivo.getTipo().equals("pasta")) {
                modeloLista.addElement("p" + arquivo.getNome());

            } else {
                modeloLista.addElement("pa" + arquivo.getNome());
            }
        }
    }

    private DefaultListModel<String> modeloLista;
    private JList<String> lista;
}
