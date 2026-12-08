/*
 * Java na prática — Volume 2
 * Capítulo 8 — FXML, Scene Builder e o padrão MVC
 * Seção 8.1 — Uma tela em FXML
 * No livro: arquivo SaudacaoController.java
 */
package exemplo01;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class SaudacaoController {

    @FXML
    private TextField campoNome;

    @FXML
    private Label resposta;

    @FXML
    private void cumprimentar() {
        String nome = campoNome.getText().strip();
        resposta.setText(nome.isEmpty() ? "Você não digitou o seu nome." : "Olá, " + nome + "! Seja bem-vindo(a).");
    }
}
