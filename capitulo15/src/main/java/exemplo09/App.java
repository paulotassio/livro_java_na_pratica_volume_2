/*
 * Java na prática — Volume 2
 * Capítulo 15 — Sincronização e concorrência moderna
 * Seção 15.6 — A classe Task do JavaFX: uma tela de abertura
 * No livro: arquivo App.java
 */
package exemplo09;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class App extends Application {

    @Override
    public void start(Stage palco) {
        Inicializacao tarefa = new Inicializacao();

        Label titulo = new Label("Escola Java na Prática");
        titulo.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: white;");
        Label mensagem = new Label();
        mensagem.setStyle("-fx-text-fill: #cfd8dc;");
        mensagem.textProperty().bind(tarefa.messageProperty());
        ProgressBar barra = new ProgressBar();
        barra.setPrefWidth(300);
        barra.progressProperty().bind(tarefa.progressProperty());

        VBox conteudo = new VBox(15, titulo, barra, mensagem);
        conteudo.setAlignment(Pos.CENTER);
        conteudo.setPadding(new Insets(30));
        conteudo.setStyle("-fx-background-color: #1565c0;");

        Stage splash = new Stage(StageStyle.UNDECORATED);
        splash.setScene(new Scene(conteudo, 400, 200));
        splash.show();

        tarefa.setOnSucceeded(e -> {
            splash.close();
            mostrarPrincipal(palco, tarefa.getValue());
        });
        tarefa.setOnFailed(e -> {
            splash.close();
            mensagem.textProperty().unbind();
            IO.println("Falha na inicialização: " + tarefa.getException().getMessage());
        });
        Thread.ofVirtual().start(tarefa);
    }

    private void mostrarPrincipal(Stage palco, String situacao) {
        Label texto = new Label(situacao + ". Bem-vindo(a)!");
        texto.setStyle("-fx-font-size: 18px;");
        palco.setScene(new Scene(new StackPane(texto), 420, 220));
        palco.setTitle("Escola Java na Prática");
        palco.show();
    }

    static void main() {
        launch();
    }
}
