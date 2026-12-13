/*
 * Java na prática — Volume 2
 * Capítulo 10 — JavaFX e o Scene Builder
 * Gabarito — Questão 3
 * Trecho citado no texto do livro: não é um programa completo.
 */
private void mostrarErro(String mensagem, TextField campo) {
    rotuloResultado.setText("");
    rotuloSituacao.setText("");
    Alert alerta = new Alert(Alert.AlertType.ERROR, mensagem);
    alerta.setTitle("Nota inválida");
    alerta.setHeaderText(null);
    alerta.showAndWait();
    campo.requestFocus();
    campo.selectAll();
}
