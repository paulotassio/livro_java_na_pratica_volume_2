/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Gabarito — Questão 5
 * Trecho citado no texto do livro: não é um programa completo.
 */
static void main(String[] args) throws IOException {
    if (args.length > 0 && args[0].equals("--relatorio")) {
        new MensagemDAO().contagemPorUsuario()
                .forEach((nome, total) -> IO.println(nome + ": " + total + " mensagem(ns)"));
        return;
    }
    ServidorChat chat = new ServidorChat(5000);
    IO.println("Servidor do chat na porta " + chat.getPorta());
    chat.executar();
}
