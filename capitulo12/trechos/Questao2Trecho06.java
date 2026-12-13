/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com banco de dados
 * Gabarito — Questão 2
 * Trecho citado no texto do livro: não é um programa completo.
 */
private void botaoSenhaActionPerformed(java.awt.event.ActionEvent evt) {
    DialogoSenha dialogo = new DialogoSenha(this, true);
    dialogo.iniciar(logado.id());
    dialogo.setLocationRelativeTo(this);
    dialogo.setVisible(true);
}
