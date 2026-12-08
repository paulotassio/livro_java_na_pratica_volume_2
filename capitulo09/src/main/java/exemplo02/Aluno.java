/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Seção 9.3 — Tabelas: TableView
 * No livro: arquivo Aluno.java
 */
package exemplo02;

public record Aluno(String nome, String turma, double nota1, double nota2) {

    public double media() {
        return (nota1 + nota2) / 2;
    }
}
