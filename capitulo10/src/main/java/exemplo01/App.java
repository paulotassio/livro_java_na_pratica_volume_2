/*
 * Java na prática — Volume 2
 * Capítulo 10 — JavaFX e o Scene Builder
 * Seção 10.5 — O controlador e a classe principal
 * No livro: arquivo App.java
 */
package exemplo01;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage palco) throws Exception {
        Parent raiz = FXMLLoader.load(getClass().getResource("Media.fxml"));
        palco.setScene(new Scene(raiz));
        palco.setTitle("Média do aluno");
        palco.show();
    }

    static void main() {
        launch();
    }
}
