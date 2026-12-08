/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com JavaFX
 * Gabarito — Questão 2
 * Trecho citado no texto do livro: não é um programa completo.
 */
@FXML
private void trocarSenha() {
    PasswordField nova = new PasswordField();
    PasswordField confirmacao = new PasswordField();
    GridPane grade = new GridPane(10, 10);
    grade.addRow(0, new Label("Nova senha:"), nova);
    grade.addRow(1, new Label("Confirme:"), confirmacao);

    Dialog<ButtonType> dialogo = new Dialog<>();
    dialogo.initOwner(janela());
    dialogo.setTitle("Trocar minha senha");
    dialogo.getDialogPane().setContent(grade);
    dialogo.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

    if (dialogo.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) {
        return;
    }
    if (!nova.getText().equals(confirmacao.getText())) {
        alertar(Alert.AlertType.ERROR, "As senhas digitadas são diferentes.");
        return;
    }
    try {
        dao.alterarSenha(logado.id(), nova.getText());
        alertar(Alert.AlertType.INFORMATION, "Senha alterada.");
    } catch (IllegalArgumentException | DAOException e) {
        alertar(Alert.AlertType.ERROR, e.getMessage());
    }
}
