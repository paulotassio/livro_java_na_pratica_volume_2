/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Gabarito — Questão 3
 * No livro: arquivo Aluno.java
 */
package questao3;

public record Aluno(String nome, String turma, double nota1, double nota2) {

    public double media() {
        return (nota1 + nota2) / 2;
    }
}
