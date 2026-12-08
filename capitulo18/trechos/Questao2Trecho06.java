/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Gabarito — Questão 2
 * Trecho citado no texto do livro: não é um programa completo.
 */
private final List<String> historico = new ArrayList<>();

private void enviarATodos(Mensagem m) {
    String linha = Protocolo.linha(m);
    if (m.tipo() == Mensagem.Tipo.MSG) {
        synchronized (historico) {
            historico.add(linha);
            if (historico.size() > 20) {
                historico.removeFirst();
            }
        }
    }
    conectados.values().forEach(saida -> saida.println(linha));
}
