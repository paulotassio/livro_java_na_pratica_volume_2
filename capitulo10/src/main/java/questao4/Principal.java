/*
 * Java na prática — Volume 2
 * Capítulo 10 — Swing e o editor visual do NetBeans
 * Gabarito — Questão 4
 * No livro: arquivo Principal.java
 */
package questao4;

import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class Principal {

    void main() throws Exception {
        UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        SwingUtilities.invokeLater(() -> {
            List<Produto> lista = new ArrayList<>(List.of(
                    new Produto("CF001", "Café torrado 500 g", 18.50),
                    new Produto("AR002", "Arroz tipo 1, 5 kg", 27.90),
                    new Produto("AC003", "Açúcar cristal 1 kg", 5.20)));
            ProdutoTableModel modelo = new ProdutoTableModel(lista);
            JTable tabela = new JTable(modelo);
            tabela.setName("tabela");
            JFrame janela = new JFrame("Produtos");

            JButton aumentar = new JButton("Aumentar 10%");
            aumentar.addActionListener(e -> {
                int linha = tabela.getSelectedRow();
                if (linha < 0) {
                    JOptionPane.showMessageDialog(janela, "Selecione um produto.");
                    return;
                }
                Produto p = modelo.getProduto(linha);
                modelo.substituir(linha, new Produto(p.codigo(), p.nome(), p.preco() * 1.10));
            });

            janela.add(new JScrollPane(tabela), BorderLayout.CENTER);
            janela.add(aumentar, BorderLayout.SOUTH);
            janela.setSize(420, 180);
            janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            janela.setLocationRelativeTo(null);
            janela.setVisible(true);
        });
    }
}
