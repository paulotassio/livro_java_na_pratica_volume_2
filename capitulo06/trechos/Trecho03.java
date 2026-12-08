/*
 * Java na prática — Volume 2
 * Capítulo 6 — Testes automatizados com JUnit
 * Seção 6.5 — Asserções
 * Trecho citado no texto do livro: não é um programa completo.
 */
@Test
void depositosComCentavos() {
    ContaBancaria conta = new ContaBancaria("Ana", 0.0);
    conta.depositar(0.10);
    conta.depositar(0.20);
    assertEquals(0.30, conta.getSaldo());
}
