/*
 * Java na prática — Volume 2
 * Capítulo 7 — Primeiros passos com JavaFX
 * Seção 7.7 — Outros tipos de evento
 * No livro: arquivo App.java
 */
package exemplo06;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    private static final int LIMITE = 160;

    @Override
    public void start(Stage palco) {
        TextArea texto = new TextArea();
        texto.setId("texto");
        texto.setWrapText(true);
        Label contagem = new Label("0 de " + LIMITE + " caracteres");

        texto.textProperty().addListener((propriedade, antigo, novo) -> {
            if (novo.length() > LIMITE) {
                texto.setText(antigo);
            } else {
                contagem.setText(novo.length() + " de " + LIMITE + " caracteres");
            }
        });

        VBox raiz = new VBox(8, new Label("Mensagem:"), texto, contagem);
        raiz.setPadding(new Insets(15));
        palco.setScene(new Scene(raiz, 360, 200));
        palco.setTitle("Mensagem curta");
        palco.show();
    }

    static void main() {
        launch();
    }
}
