/*
 * Java na prática — Volume 2
 * Capítulo 7 — Primeiros passos com JavaFX
 * Seção 7.3 — A primeira janela
 * No livro: arquivo App.java
 */
package exemplo01;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage palco) {
        Label mensagem = new Label("Olá, JavaFX!");
        StackPane raiz = new StackPane(mensagem);
        Scene cena = new Scene(raiz, 320, 160);
        palco.setScene(cena);
        palco.setTitle("Primeira janela");
        palco.show();
    }

    static void main() {
        launch();
    }
}
