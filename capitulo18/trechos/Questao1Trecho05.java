/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Gabarito — Questão 1
 * Trecho citado no texto do livro: não é um programa completo.
 */
private void listaUsuariosMouseClicked(java.awt.event.MouseEvent evt) {
    String alvo = listaUsuarios.getSelectedValue();
    if (evt.getClickCount() == 2 && alvo != null) {
        campoTexto.setText("/p " + alvo + " ");
        campoTexto.requestFocus();
    }
}

private void botaoEnviarActionPerformed(java.awt.event.ActionEvent evt) {
    String t = campoTexto.getText();
    if (t.startsWith("/p ")) {
        String[] partes = t.substring(3).split(" ", 2);
        if (partes.length == 2) {
            cliente.enviarPrivada(partes[0], partes[1]);
        }
    } else if (!t.isBlank()) {
        cliente.enviar(t);
    }
    campoTexto.setText("");
}

// no switch do método receber:
case PRIVADA -> mensagens.addElement("[" + agora + "] " + m.nome() + " (privada): " + m.texto());
