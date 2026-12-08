/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.7 — Coleções nos relacionamentos entre objetos
 * No livro: arquivo Principal.java
 */
package exemplo18;

public class Principal {

    void main() {
        Biblioteca bib = new Biblioteca();
        bib.cadastrar(new Livro("L02", "Dom Casmurro"));
        bib.cadastrar(new Livro("L01", "Vidas Secas"));
        bib.cadastrar(new Livro("L03", "O Cortiço"));

        Leitor ana = new Leitor("Ana");
        Leitor bruno = new Leitor("Bruno");

        bib.emprestar("L01", ana);
        bib.emprestar("L02", ana);
        bib.emprestar("L01", bruno);
        bib.emprestar("L09", bruno);
        IO.println("Com a Ana: " + ana.getEmprestados().size() + " livro(s)");

        bib.devolver("L01");
        IO.println();
        bib.relatorio();
    }
}
