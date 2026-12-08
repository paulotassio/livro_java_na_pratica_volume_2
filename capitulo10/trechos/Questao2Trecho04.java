/*
 * Java na prática — Volume 2
 * Capítulo 10 — Swing e o editor visual do NetBeans
 * Gabarito — Questão 2
 * Trecho citado no texto do livro: não é um programa completo.
 */
private void caixaMostrarActionPerformed(java.awt.event.ActionEvent evt) {
    campoSenha.setEchoChar(caixaMostrar.isSelected() ? (char) 0 : '•');
}

private void botaoEntrarActionPerformed(java.awt.event.ActionEvent evt) {
    String senha = new String(campoSenha.getPassword());
    if (senha.equals("java25")) {
        rotuloMensagem.setText("Bem-vindo, " + campoUsuario.getText().strip() + "!");
    } else {
        rotuloMensagem.setText("Usuário ou senha inválidos.");
    }
}
