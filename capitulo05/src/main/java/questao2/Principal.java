/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Gabarito — Questão 2
 * No livro: arquivo Principal.java
 */
package questao2;

public class Principal {

    void main() {
        IO.println(Validador.validar(new Aluno("2026001")));
        IO.println(Validador.validar(new Aluno("20261")));
    }
}
