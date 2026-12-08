/*
 * Java na prática — Volume 2
 * Capítulo 13 — Mapeamento objeto-relacional com JPA e Hibernate
 * Gabarito — Questão 1
 * No livro: arquivo TestaLivros.java
 */
package questao1;

import module java.base;

// No livro, este programa aparece no formato compacto. Aqui ele está dentro de uma classe
// porque usa as outras classes do pacote (um arquivo compacto não pode ter package).
public class TestaLivros {

    void main() {
        LivroDAO dao = new LivroDAO();
        dao.incluir(new Livro("Dom Casmurro", "Machado de Assis", 1899, 256));
        dao.incluir(new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 1881, 240));
        dao.incluir(new Livro("Vidas Secas", "Graciliano Ramos", 1938, 176));
        dao.incluir(new Livro("O Quinze", "Rachel de Queiroz", 1930, 160));
        dao.incluir(new Livro("A Hora da Estrela", "Clarice Lispector", 1977, 88));

        IO.println(dao.listar().size() + " livros");
        IO.println("Do Machado: " + dao.buscarPorAutor("MACHADO"));
        IO.println("Mais antigo: " + dao.maisAntigo().map(Livro::getTitulo).orElse("nenhum"));
        JPA.fechar();
    }
}
