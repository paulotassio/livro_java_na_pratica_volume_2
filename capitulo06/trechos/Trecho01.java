/*
 * Java na prática — Volume 2
 * Capítulo 6 — Testes automatizados com JUnit
 * Seção 6.5 — Asserções
 * Trecho citado no texto do livro: não é um programa completo.
 */
@Test
void saqueMaiorQueOSaldoLancaExcecao() {
    ContaBancaria conta = new ContaBancaria("Ana", 100.0);
    IllegalStateException erro = assertThrows(IllegalStateException.class, () -> conta.sacar(150.0));
    assertEquals("Saldo insuficiente.", erro.getMessage());
    assertEquals(100.0, conta.getSaldo(), "o saldo não pode mudar quando o saque falha");
}
