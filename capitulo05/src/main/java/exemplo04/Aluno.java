/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Seção 5.4 — Lendo anotações: um validador
 * No livro: arquivo Aluno.java
 */
package exemplo04;

public class Aluno {

    @NaoVazio(mensagem = "informe o nome do aluno")
    private String nome;

    @NaoVazio
    private String matricula;

    @Faixa(min = 5, max = 120)
    private int idade;

    private String observacao;

    public Aluno(String nome, String matricula, int idade, String observacao) {
        this.nome = nome;
        this.matricula = matricula;
        this.idade = idade;
        this.observacao = observacao;
    }
}
