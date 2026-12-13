/*
 * Java na prática — Volume 2
 * Capítulo 10 — JavaFX e o Scene Builder
 * Gabarito — Questão 4
 * No livro: arquivo App.java
 */
package questao4;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage palco) throws Exception {
        palco.setScene(new Scene(FXMLLoader.load(getClass().getResource("Inscricao.fxml")), 440, 235));
        palco.setTitle("Inscrição");
        palco.show();
    }

    static void main() {
        launch();
    }
}
