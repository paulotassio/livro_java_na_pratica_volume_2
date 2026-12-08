/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com JavaFX
 * Seção 12.6 — As telas
 * No livro: arquivo LoginController.java
 */
package exemplo01;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML private TextField campoLogin;
    @FXML private PasswordField campoSenha;
    @FXML private Label mensagem;

    private final UsuarioDAO dao = new UsuarioDAO();

    @FXML
    private void entrar() {
        String login = campoLogin.getText().strip();
        if (login.isEmpty() || campoSenha.getText().isEmpty()) {
            mensagem.setText("Preencha o login e a senha.");
            return;
        }
        try {
            dao.autenticar(login, campoSenha.getText()).ifPresentOrElse(
                    usuario -> App.mostrarUsuarios(usuario),
                    () -> {
                        mensagem.setText("Login ou senha incorretos.");
                        campoSenha.clear();
                        campoSenha.requestFocus();
                    });
        } catch (DAOException e) {
            mensagem.setText(e.getMessage());
        }
    }

    @FXML
    private void sair() {
        Platform.exit();
    }
}
