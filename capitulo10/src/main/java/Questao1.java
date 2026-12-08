/*
 * Java na prática — Volume 2
 * Capítulo 10 — Swing e o editor visual do NetBeans
 * Gabarito — Questão 1
 */
import java.awt.*;
import java.util.Map;
import javax.swing.*;

void main() throws Exception {
    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
    Map<String, Double> cotacoes = Map.of("Dólar", 5.40, "Euro", 5.90, "Libra", 6.90);

    SwingUtilities.invokeLater(() -> {
        JTextField valor = new JTextField(10);
        valor.setName("valor");
        JComboBox<String> moeda = new JComboBox<>(new String[] {"Dólar", "Euro", "Libra"});
        moeda.setName("moeda");
        JButton converter = new JButton("Converter");
        JLabel resultado = new JLabel(" ");
        resultado.setName("resultado");
        JFrame janela = new JFrame("Conversor de moedas");

        converter.addActionListener(e -> {
            try {
                double reais = Double.parseDouble(valor.getText().strip().replace(',', '.'));
                String m = (String) moeda.getSelectedItem();
                resultado.setText("R$ %.2f = %.2f em %s".formatted(reais, reais / cotacoes.get(m), m.toLowerCase()));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(janela, "Digite um valor válido.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        JPanel linha = new JPanel(new FlowLayout(FlowLayout.LEFT));
        linha.add(new JLabel("Valor em reais:"));
        linha.add(valor);
        linha.add(moeda);
        linha.add(converter);
        JPanel raiz = new JPanel(new BorderLayout(5, 5));
        raiz.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        raiz.add(linha, BorderLayout.CENTER);
        raiz.add(resultado, BorderLayout.SOUTH);

        janela.setContentPane(raiz);
        janela.getRootPane().setDefaultButton(converter);
        janela.pack();
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    });
}
