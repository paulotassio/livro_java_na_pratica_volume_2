/*
 * Java na prática — Volume 2
 * Capítulo 8 — FXML, Scene Builder e o padrão MVC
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
        FXMLLoader carregador = new FXMLLoader(getClass().getResource("Agenda.fxml"));
        palco.setScene(new Scene(carregador.load(), 560, 340));
        palco.setTitle("Agenda de contatos");
        palco.show();
    }

    static void main() {
        launch();
    }
}
