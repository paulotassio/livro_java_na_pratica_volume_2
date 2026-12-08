/*
 * Java na prática — Volume 2
 * Capítulo 8 — FXML, Scene Builder e o padrão MVC
 * Seção 8.1 — Uma tela em FXML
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
        Parent raiz = FXMLLoader.load(getClass().getResource("Saudacao.fxml"));
        palco.setScene(new Scene(raiz, 340, 180));
        palco.setTitle("Saudação");
        palco.show();
    }

    static void main() {
        launch();
    }
}
