/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Seção 9.6 — Exemplo completo: controle de estoque
 * No livro: arquivo App.java
 */
package exemplo03;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage palco) throws Exception {
        FXMLLoader carregador = new FXMLLoader(getClass().getResource("Estoque.fxml"));
        palco.setScene(new Scene(carregador.load(), 600, 380));
        palco.setTitle("Estoque");
        palco.show();
    }

    static void main() {
        launch();
    }
}
