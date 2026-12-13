/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Gabarito — Questão 1
 * Trecho citado no texto do livro: não é um programa completo.
 */
@Test
void mensagemPrivada() {
    Mensagem m = Protocolo.interpretar("PRIVADA Bruno Só para você", false).orElseThrow();
    assertEquals(new Mensagem(Mensagem.Tipo.PRIVADA, "Bruno", "Só para você"), m);
    assertEquals("PRIVADA Bruno Só para você", Protocolo.linha(m));
}
