/*
 * Java na prática — Volume 2
 * Capítulo 7 — Primeiros passos com JavaFX
 * Gabarito — Questão 3
 * No livro: arquivo App.java
 */
package questao3;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage palco) {
        TextField usuario = new TextField();
        usuario.setId("usuario");
        PasswordField senha = new PasswordField();
        senha.setId("senha");
        CheckBox mostrar = new CheckBox("Mostrar senha");
        mostrar.setId("mostrar");
        Label senhaVisivel = new Label();
        Button entrar = new Button("Entrar");
        entrar.setDefaultButton(true);
        Label mensagem = new Label();

        mostrar.selectedProperty().addListener((p, antes, marcada) ->
                senhaVisivel.setText(marcada ? senha.getText() : ""));
        senha.textProperty().addListener((p, antes, novo) -> {
            if (mostrar.isSelected()) {
                senhaVisivel.setText(novo);
            }
        });
        entrar.setOnAction(e -> {
            if (senha.getText().equals("java25")) {
                mensagem.setText("Bem-vindo, " + usuario.getText().strip() + "!");
            } else {
                mensagem.setText("Usuário ou senha inválidos.");
            }
        });

        GridPane grade = new GridPane(10, 8);
        grade.setPadding(new Insets(20));
        grade.addRow(0, new Label("Usuário:"), usuario);
        grade.addRow(1, new Label("Senha:"), senha);
        grade.add(senhaVisivel, 1, 2);
        grade.add(mostrar, 1, 3);
        grade.add(entrar, 1, 4);
        grade.add(mensagem, 0, 5, 2, 1);
        palco.setScene(new Scene(grade, 320, 240));
        palco.setTitle("Login");
        palco.show();
    }

    static void main() {
        launch();
    }
}
