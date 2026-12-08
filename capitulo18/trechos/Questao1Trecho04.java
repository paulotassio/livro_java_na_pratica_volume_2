/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Gabarito — Questão 1
 * Trecho citado no texto do livro: não é um programa completo.
 */
public void enviarPrivada(String destinatario, String texto) {
    saida.println(Protocolo.linha(new Mensagem(Mensagem.Tipo.PRIVADA, destinatario, texto.strip())));
}
