/*
 * Java na prática — Volume 2
 * Capítulo 10 — Swing e o editor visual do NetBeans
 * Seção 10.2 — A primeira janela
 */
import javax.swing.*;

void main() {
    SwingUtilities.invokeLater(() -> {
        JFrame janela = new JFrame("Primeira janela Swing");
        janela.add(new JLabel("Olá, Swing!", SwingConstants.CENTER));
        janela.setSize(320, 160);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    });
}
