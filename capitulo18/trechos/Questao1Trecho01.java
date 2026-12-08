/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Gabarito — Questão 1
 * Trecho citado no texto do livro: não é um programa completo.
 */
// no switch do método linha:
case PRIVADA -> "PRIVADA " + m.nome() + " " + m.texto();

// no switch do método interpretar:
case PRIVADA -> {
    String[] nomeETexto = resto.split(" ", 2);
    yield new Mensagem(tipo, nomeETexto[0], nomeETexto.length > 1 ? nomeETexto[1] : "");
}
