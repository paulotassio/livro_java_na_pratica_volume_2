package exemplo02;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Estoque {

    private final List<Produto> produtos = new ArrayList<>();

    public List<Produto> getProdutos() {
        return Collections.unmodifiableList(produtos);
    }

    public void incluir(Produto p) {
        if (buscar(p.codigo()) != null) {
            throw new IllegalArgumentException("Já existe um produto com o código " + p.codigo() + ".");
        }
        produtos.add(p);
    }

    public void substituir(Produto novo) {
        Produto antigo = buscar(novo.codigo());
        if (antigo == null) {
            throw new IllegalArgumentException("Produto não encontrado: " + novo.codigo() + ".");
        }
        produtos.set(produtos.indexOf(antigo), novo);
    }

    public void excluir(String codigo) {
        produtos.removeIf(p -> p.codigo().equals(codigo));
    }

    public Produto buscar(String codigo) {
        for (Produto p : produtos) {
            if (p.codigo().equals(codigo)) {
                return p;
            }
        }
        return null;
    }

    public double valorTotal() {
        return produtos.stream().mapToDouble(Produto::valorTotal).sum();
    }
}
