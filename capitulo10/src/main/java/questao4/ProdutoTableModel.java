/*
 * Java na prática — Volume 2
 * Capítulo 10 — Swing e o editor visual do NetBeans
 * Gabarito — Questão 4
 * No livro: arquivo ProdutoTableModel.java
 */
package questao4;

import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ProdutoTableModel extends AbstractTableModel {

    private static final String[] COLUNAS = {"Código", "Nome", "Preço"};
    private final List<Produto> produtos;

    public ProdutoTableModel(List<Produto> produtos) {
        this.produtos = produtos;
    }

    @Override
    public int getRowCount() {
        return produtos.size();
    }

    @Override
    public int getColumnCount() {
        return COLUNAS.length;
    }

    @Override
    public String getColumnName(int coluna) {
        return COLUNAS[coluna];
    }

    @Override
    public Object getValueAt(int linha, int coluna) {
        Produto p = produtos.get(linha);
        return switch (coluna) {
            case 0 -> p.codigo();
            case 1 -> p.nome();
            default -> "R$ %.2f".formatted(p.preco());
        };
    }

    public Produto getProduto(int linha) {
        return produtos.get(linha);
    }

    public void substituir(int linha, Produto novo) {
        produtos.set(linha, novo);
        fireTableRowsUpdated(linha, linha);
    }
}
