/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Gabarito — Questão 1
 * Trecho citado no texto do livro: não é um programa completo.
 */
@FXML
private void initialize() {
    usuarios.setOnMouseClicked(e -> {
        String alvo = usuarios.getSelectionModel().getSelectedItem();
        if (e.getClickCount() == 2 && alvo != null) {
            texto.setText("/p " + alvo + " ");
            texto.requestFocus();
            texto.end();
        }
    });
}

@FXML
private void enviar() {
    String t = texto.getText();
    if (t.startsWith("/p ")) {
        String[] partes = t.substring(3).split(" ", 2);
        if (partes.length == 2) {
            cliente.enviarPrivada(partes[0], partes[1]);
        }
    } else {
        cliente.enviar(t);
    }
    texto.clear();
}

// no switch do método receber:
case PRIVADA -> mensagens.getItems().add("[" + agora + "] " + m.nome() + " (privada): " + m.texto());
