/*
 * Java na prática — Volume 2
 * Capítulo 8 — FXML, Scene Builder e o padrão MVC
 * Seção 8.7 — Exemplo completo: agenda de contatos
 * No livro: arquivo App.java
 */
package exemplo06;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage palco) throws Exception {
        FXMLLoader carregador = new FXMLLoader(getClass().getResource("Agenda.fxml"));
        palco.setScene(new Scene(carregador.load(), 560, 320));
        palco.setTitle("Agenda de contatos");
        palco.show();
    }

    static void main() {
        launch();
    }
}
