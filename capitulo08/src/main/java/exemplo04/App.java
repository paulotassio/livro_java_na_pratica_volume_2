/*
 * Java na prática — Volume 2
 * Capítulo 8 — FXML, Scene Builder e o padrão MVC
 * Seção 8.5 — O padrão MVC
 * No livro: arquivo App.java
 */
package exemplo04;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage palco) throws Exception {
        FXMLLoader carregador = new FXMLLoader(getClass().getResource("Media.fxml"));
        palco.setScene(new Scene(carregador.load(), 430, 260));
        palco.setTitle("Média do aluno");
        palco.show();
    }

    static void main() {
        launch();
    }
}
