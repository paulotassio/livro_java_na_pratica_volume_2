/*
 * Java na prática — Volume 2
 * Capítulo 10 — Swing e o editor visual do NetBeans
 * Gabarito — Questão 3
 */
import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import javax.swing.*;

void main() throws Exception {
    UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
    SwingUtilities.invokeLater(() -> {
        JFrame janela = new JFrame("Editor de texto");
        JTextArea texto = new JTextArea();
        texto.setLineWrap(true);
        texto.setWrapStyleWord(true);
        JFileChooser seletor = new JFileChooser();

        JMenuItem abrir = new JMenuItem("Abrir...");
        abrir.addActionListener(e -> {
            if (seletor.showOpenDialog(janela) == JFileChooser.APPROVE_OPTION) {
                try {
                    texto.setText(Files.readString(seletor.getSelectedFile().toPath()));
                    janela.setTitle("Editor de texto — " + seletor.getSelectedFile().getName());
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(janela, "Erro ao abrir: " + ex.getMessage());
                }
            }
        });
        JMenuItem salvar = new JMenuItem("Salvar...");
        salvar.addActionListener(e -> {
            if (seletor.showSaveDialog(janela) == JFileChooser.APPROVE_OPTION) {
                try {
                    Files.writeString(seletor.getSelectedFile().toPath(), texto.getText());
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(janela, "Erro ao salvar: " + ex.getMessage());
                }
            }
        });
        JMenuItem sair = new JMenuItem("Sair");
        sair.addActionListener(e -> janela.dispose());

        JMenu arquivo = new JMenu("Arquivo");
        arquivo.add(abrir);
        arquivo.add(salvar);
        arquivo.addSeparator();
        arquivo.add(sair);
        JMenuBar barra = new JMenuBar();
        barra.add(arquivo);

        janela.setJMenuBar(barra);
        janela.add(new JScrollPane(texto), BorderLayout.CENTER);
        janela.setSize(500, 350);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    });
}
