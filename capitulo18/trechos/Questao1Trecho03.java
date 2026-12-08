/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Gabarito — Questão 1
 * Trecho citado no texto do livro: não é um programa completo.
 */
if (mensagem.get().tipo() == Mensagem.Tipo.PRIVADA) {
    PrintWriter destino = conectados.get(mensagem.get().nome());
    if (destino == null) {
        saida.println(Protocolo.linha(new Mensagem(Mensagem.Tipo.ERRO, "",
                mensagem.get().nome() + " não está conectado")));
    } else {
        String privada = Protocolo.linha(new Mensagem(Mensagem.Tipo.PRIVADA, nome, mensagem.get().texto()));
        destino.println(privada);
        saida.println(privada);
    }
}
