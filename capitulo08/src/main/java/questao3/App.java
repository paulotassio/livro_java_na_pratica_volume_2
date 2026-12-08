/*
 * Java na prática — Volume 2
 * Capítulo 8 — FXML, Scene Builder e o padrão MVC
 * Gabarito — Questão 3
 * No livro: arquivo App.java
 */
package questao3;

import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage palco) {
        TextField nome = new TextField();
        nome.setId("nome");
        TextField email = new TextField();
        email.setId("email");
        PasswordField senha = new PasswordField();
        senha.setId("senha");
        PasswordField confirmacao = new PasswordField();
        confirmacao.setId("confirmacao");
        Button cadastrar = new Button("Cadastrar");
        cadastrar.setId("cadastrar");

        BooleanBinding emailValido = Bindings.createBooleanBinding(
                () -> email.getText().contains("@"), email.textProperty());
        BooleanBinding senhasIguais = senha.textProperty().isEqualTo(confirmacao.textProperty())
                .and(senha.textProperty().isNotEmpty());
        cadastrar.disableProperty().bind(nome.textProperty().isEmpty()
                .or(emailValido.not())
                .or(senhasIguais.not()));

        GridPane grade = new GridPane(10, 10);
        grade.setPadding(new Insets(20));
        grade.addRow(0, new Label("Nome:"), nome);
        grade.addRow(1, new Label("E-mail:"), email);
        grade.addRow(2, new Label("Senha:"), senha);
        grade.addRow(3, new Label("Confirme a senha:"), confirmacao);
        grade.add(cadastrar, 1, 4);
        palco.setScene(new Scene(grade, 360, 230));
        palco.setTitle("Cadastro");
        palco.show();
    }

    static void main() {
        launch();
    }
}
