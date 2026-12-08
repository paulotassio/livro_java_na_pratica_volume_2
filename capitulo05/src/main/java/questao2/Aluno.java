/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Gabarito — Questão 2
 * No livro: arquivo Aluno.java
 */
package questao2;

public class Aluno {

    @Tamanho(min = 7, max = 7)
    private String matricula;

    public Aluno(String matricula) {
        this.matricula = matricula;
    }
}
