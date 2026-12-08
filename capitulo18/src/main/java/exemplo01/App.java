/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Seção 18.6 — A interface gráfica
 * No livro: arquivo App.java
 */
package exemplo01;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage palco) throws Exception {
        FXMLLoader carregador = new FXMLLoader(getClass().getResource("Chat.fxml"));
        palco.setScene(new Scene(carregador.load(), 640, 400));
        palco.setTitle("Chat — Java na prática");
        ChatController controlador = carregador.getController();
        palco.setOnCloseRequest(e -> controlador.desconectar());
        palco.show();
    }

    static void main() {
        launch();
    }
}
