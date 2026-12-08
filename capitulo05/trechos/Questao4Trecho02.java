/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Gabarito — Questão 4
 * Trecho citado no texto do livro: não é um programa completo.
 */
@Teste
public void divisaoPorZero() {
    try {
        calc.dividir(1, 0);
        throw new AssertionError("deveria ter lançado ArithmeticException");
    } catch (ArithmeticException e) {
        // era o esperado: o teste passa
    }
}
