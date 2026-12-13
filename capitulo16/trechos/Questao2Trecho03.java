/*
 * Java na prática — Volume 2
 * Capítulo 16 — Comunicação em rede com sockets
 * Gabarito — Questão 2
 * Trecho citado no texto do livro: não é um programa completo.
 */
@Test
void inverter() {
    assertEquals("avaJ", ServidorDeComandos.responder("INVERTER Java"));
}

@Test
void ajuda() {
    assertTrue(ServidorDeComandos.responder("ajuda").startsWith("Comandos:"));
}
