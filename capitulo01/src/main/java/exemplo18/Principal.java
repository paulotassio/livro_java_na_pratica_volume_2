/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.7 — Interfaces genéricas
 * No livro: arquivo Principal.java
 */
package exemplo18;

public class Principal {

    void main() {
        Repositorio<Produto, Integer> produtos = new RepositorioEmMemoria<>();
        produtos.salvar(1, new Produto("Café", 18.50));
        produtos.salvar(2, new Produto("Açúcar", 5.20));
        produtos.salvar(3, new Produto("Leite", 6.90));

        IO.println("Produto 2: " + produtos.buscar(2));
        IO.println("Removeu o 1? " + produtos.remover(1));
        IO.println("Removeu o 9? " + produtos.remover(9));
        for (Produto p : produtos.listarTodos()) {
            IO.println(p.nome() + " — R$ " + p.preco());
        }

        Repositorio<String, String> estados = new RepositorioEmMemoria<>();
        estados.salvar("PE", "Pernambuco");
        estados.salvar("BA", "Bahia");
        IO.println(estados.buscar("PE") + " e " + estados.buscar("BA"));
    }
}
