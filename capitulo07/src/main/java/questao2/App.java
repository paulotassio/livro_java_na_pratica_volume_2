/*
 * Java na prática — Volume 2
 * Capítulo 7 — Primeiros passos com JavaFX
 * Gabarito — Questão 2
 * No livro: arquivo App.java
 */
package questao2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    private int cliques = 0;
    private final Label numero = new Label("0");
    private final Button menos = new Button("−1");

    @Override
    public void start(Stage palco) {
        numero.setStyle("-fx-font-size: 48px;");
        Button mais = new Button("+1");
        mais.setId("mais");
        menos.setId("menos");
        Button zerar = new Button("Zerar");
        mais.setOnAction(e -> mudar(cliques + 1));
        menos.setOnAction(e -> mudar(cliques - 1));
        zerar.setOnAction(e -> mudar(0));
        mudar(0);

        HBox botoes = new HBox(10, menos, mais, zerar);
        botoes.setAlignment(Pos.CENTER);
        VBox raiz = new VBox(15, numero, botoes);
        raiz.setAlignment(Pos.CENTER);
        raiz.setPadding(new Insets(20));
        palco.setScene(new Scene(raiz, 260, 180));
        palco.setTitle("Contador");
        palco.show();
    }

    private void mudar(int valor) {
        cliques = valor;
        numero.setText(String.valueOf(cliques));
        menos.setDisable(cliques == 0);
    }

    static void main() {
        launch();
    }
}
