/*
 * Java na prática — Volume 2
 * Capítulo 10 — Swing e o editor visual do NetBeans
 * Seção 10.3 — Componentes, layouts e eventos
 */
import java.awt.*;
import javax.swing.*;

void main() {
    SwingUtilities.invokeLater(() -> {
        JLabel pergunta = new JLabel("Qual é o seu nome?");
        JTextField campoNome = new JTextField(20);
        campoNome.setName("campoNome");
        JButton botao = new JButton("Cumprimentar");
        botao.setName("botao");
        JLabel resposta = new JLabel(" ");

        botao.addActionListener(e -> {
            String nome = campoNome.getText().strip();
            resposta.setText(nome.isEmpty() ? "Você não digitou o seu nome." : "Olá, " + nome + "! Seja bem-vindo(a).");
        });

        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topo.add(pergunta);
        topo.add(campoNome);

        JPanel raiz = new JPanel(new BorderLayout(10, 10));
        raiz.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        raiz.add(topo, BorderLayout.NORTH);
        raiz.add(botao, BorderLayout.CENTER);
        raiz.add(resposta, BorderLayout.SOUTH);

        JFrame janela = new JFrame("Saudação");
        janela.setContentPane(raiz);
        janela.getRootPane().setDefaultButton(botao);
        janela.pack();
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    });
}
