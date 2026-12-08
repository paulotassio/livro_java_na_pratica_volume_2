/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Seção 9.6 — Exemplo completo: controle de estoque
 * No livro: arquivo Estoque.java
 */
package exemplo03;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Estoque {

    private final ObservableList<Produto> produtos = FXCollections.observableArrayList();

    public ObservableList<Produto> getProdutos() {
        return produtos;
    }

    public void incluir(Produto p) {
        if (produtos.stream().anyMatch(x -> x.codigo().equals(p.codigo()))) {
            throw new IllegalArgumentException("Já existe um produto com o código " + p.codigo() + ".");
        }
        produtos.add(p);
    }

    public void substituir(Produto antigo, Produto novo) {
        if (!antigo.codigo().equals(novo.codigo())) {
            throw new IllegalArgumentException("O código de um produto não pode ser alterado.");
        }
        produtos.set(produtos.indexOf(antigo), novo);
    }

    public void excluir(Produto p) {
        produtos.remove(p);
    }

    public double valorTotal() {
        return produtos.stream().mapToDouble(Produto::valorTotal).sum();
    }
}
