/*
 * Java na prática — Volume 2
 * Capítulo 6 — Testes automatizados com JUnit
 * Seção 6.5 — Asserções
 * Trecho citado no texto do livro: não é um programa completo.
 */
@Test
void transferenciaMoveOValorEntreAsContas() {
    ContaBancaria origem = new ContaBancaria("Ana", 100.0);
    ContaBancaria destino = new ContaBancaria("Bruno", 20.0);
    origem.transferir(30.0, destino);
    assertAll(
            () -> assertEquals(70.0, origem.getSaldo()),
            () -> assertEquals(50.0, destino.getSaldo()));
}
