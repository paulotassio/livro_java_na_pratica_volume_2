/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com JavaFX
 * Seção 12.7 — A classe principal e a navegação
 * No livro: arquivo App.java
 */
package exemplo01;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    private static Stage palco;

    @Override
    public void start(Stage palcoPrincipal) {
        Conexao.prepararBanco();
        palco = palcoPrincipal;
        palco.setTitle("Cadastro de usuários");
        mostrarLogin();
        palco.show();
    }

    public static void mostrarLogin() {
        trocarTela(carregar("Login.fxml"));
    }

    public static void mostrarUsuarios(Usuario logado) {
        FXMLLoader carregador = new FXMLLoader(App.class.getResource("Usuarios.fxml"));
        Parent raiz = carregar(carregador);
        UsuariosController controlador = carregador.getController();
        controlador.iniciar(logado);
        trocarTela(raiz);
    }

    private static Parent carregar(String fxml) {
        return carregar(new FXMLLoader(App.class.getResource(fxml)));
    }

    private static Parent carregar(FXMLLoader carregador) {
        try {
            return carregador.load();
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível carregar a tela " + carregador.getLocation(), e);
        }
    }

    private static void trocarTela(Parent raiz) {
        palco.setScene(new Scene(raiz));
        palco.sizeToScene();
        palco.centerOnScreen();
    }

    static void main() {
        launch();
    }
}
