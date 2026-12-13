/*
 * Java na prática — Volume 2
 * Capítulo 10 — JavaFX e o Scene Builder
 * Gabarito — Questão 1
 * No livro: arquivo App.java
 */
package questao1;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage palco) throws Exception {
        palco.setScene(new Scene(FXMLLoader.load(getClass().getResource("Temperaturas.fxml")), 360, 160));
        palco.setTitle("Conversor de temperaturas");
        palco.show();
    }

    static void main() {
        launch();
    }
}
