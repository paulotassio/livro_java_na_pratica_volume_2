/*
 * Java na prática — Volume 2
 * Capítulo 10 — JavaFX e o Scene Builder
 * Gabarito — Questão 2
 * No livro: arquivo App.java
 */
package questao2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage palco) throws Exception {
        palco.setScene(new Scene(FXMLLoader.load(getClass().getResource("CalculoImc.fxml")), 320, 210));
        palco.setTitle("Cálculo do IMC");
        palco.show();
    }

    static void main() {
        launch();
    }
}
