/*
 * Java na prática — Volume 2
 * Capítulo 7 — Primeiros passos com JavaFX
 * Seção 7.5 — Painéis de layout
 * No livro: arquivo App.java
 */
package exemplo04;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage palco) {
        Label titulo = new Label("Bloco de notas da turma");
        titulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        HBox topo = new HBox(titulo);
        topo.setPadding(new Insets(10));

        ListView<String> notas = new ListView<>();
        notas.getItems().addAll("Prova de Java", "Trabalho em grupo", "Lista de exercícios");
        notas.setPrefWidth(160);

        TextArea texto = new TextArea("A prova será na sexta-feira, às 19h.\nConteúdo: capítulos 1 a 4.");

        Button nova = new Button("Nova nota");
        Button excluir = new Button("Excluir");
        HBox botoes = new HBox(10, nova, excluir);
        botoes.setAlignment(Pos.CENTER_RIGHT);
        Label status = new Label("3 notas");
        VBox baixo = new VBox(5, botoes, status);
        baixo.setPadding(new Insets(10));

        BorderPane raiz = new BorderPane();
        raiz.setTop(topo);
        raiz.setLeft(notas);
        raiz.setCenter(texto);
        raiz.setBottom(baixo);
        BorderPane.setMargin(texto, new Insets(0, 10, 0, 10));

        palco.setScene(new Scene(raiz, 520, 300));
        palco.setTitle("Notas");
        palco.show();
    }

    static void main() {
        launch();
    }
}
