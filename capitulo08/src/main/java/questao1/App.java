/*
 * Java na prática — Volume 2
 * Capítulo 8 — FXML, Scene Builder e o padrão MVC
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
        palco.setScene(new Scene(FXMLLoader.load(getClass().getResource("Temperaturas.fxml")), 300, 150));
        palco.setTitle("Temperaturas");
        palco.show();
    }

    static void main() {
        launch();
    }
}
