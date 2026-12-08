/*
 * Java na prática — Volume 2
 * Capítulo 7 — Primeiros passos com JavaFX
 * Seção 7.4 — Controles e eventos
 * No livro: arquivo App.java
 */
package exemplo02;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage palco) {
        Label pergunta = new Label("Qual é o seu nome?");
        TextField campoNome = new TextField();
        campoNome.setPromptText("Digite aqui");
        campoNome.setId("campoNome");
        Button botao = new Button("Cumprimentar");
        botao.setId("botao");
        Label resposta = new Label();

        botao.setOnAction(evento -> {
            String nome = campoNome.getText().strip();
            if (nome.isEmpty()) {
                resposta.setText("Você não digitou o seu nome.");
            } else {
                resposta.setText("Olá, " + nome + "! Seja bem-vindo(a).");
            }
        });

        VBox raiz = new VBox(10, pergunta, campoNome, botao, resposta);
        raiz.setPadding(new Insets(20));
        palco.setScene(new Scene(raiz, 340, 180));
        palco.setTitle("Saudação");
        palco.show();
    }

    static void main() {
        launch();
    }
}
