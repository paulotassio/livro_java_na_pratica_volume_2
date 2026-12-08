/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Gabarito — Questão 4
 * Trecho citado no texto do livro: não é um programa completo.
 */
mensagens.setCellFactory(lista -> new ListCell<>() {
    @Override
    protected void updateItem(Mensagem m, boolean vazia) {
        super.updateItem(m, vazia);
        getStyleClass().removeAll("propria", "alheia", "aviso");
        if (vazia || m == null) {
            setText(null);
            return;
        }
        switch (m.tipo()) {
            case MSG -> {
                boolean minha = m.nome().equals(nome.getText().strip());
                setText(minha ? m.texto() : m.nome() + ": " + m.texto());
                getStyleClass().add(minha ? "propria" : "alheia");
            }
            case ENTROU -> {
                setText(m.nome() + " entrou na conversa");
                getStyleClass().add("aviso");
            }
            default -> setText(m.nome() + " saiu da conversa");
        }
    }
});
