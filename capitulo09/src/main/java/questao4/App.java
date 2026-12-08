/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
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
        Scene cena = new Scene(FXMLLoader.load(getClass().getResource("Agenda.fxml")), 560, 320);
        cena.getStylesheets().add(getClass().getResource("escuro.css").toExternalForm());
        palco.setScene(cena);
        palco.setTitle("Agenda de contatos");
        palco.show();
    }

    static void main() {
        launch();
    }
}
