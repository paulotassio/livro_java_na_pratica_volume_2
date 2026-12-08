/*
 * Java na prática — Volume 2
 * Capítulo 15 — Sincronização e concorrência moderna
 * Gabarito — Questão 5
 * No livro: arquivo App.java
 */
package questao5;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    private final ProgressBar barra = new ProgressBar(0);
    private final Label mensagem = new Label("Pronto para copiar.");
    private final Button copiar = new Button("Copiar");
    private final Button cancelar = new Button("Cancelar");
    private CopiaDeArquivo tarefa;

    @Override
    public void start(Stage palco) throws Exception {
        Path origem = Path.of("teste-50mb.bin");
        if (!Files.exists(origem)) {
            byte[] dados = new byte[50 * 1024 * 1024];
            new Random(1).nextBytes(dados);
            Files.write(origem, dados);
        }
        mensagem.setId("mensagem");
        copiar.setId("copiar");
        barra.setMaxWidth(Double.MAX_VALUE);
        cancelar.setDisable(true);

        copiar.setOnAction(e -> {
            tarefa = new CopiaDeArquivo(origem, Path.of("copia.bin"));
            barra.progressProperty().bind(tarefa.progressProperty());
            mensagem.textProperty().bind(tarefa.messageProperty());
            copiar.disableProperty().bind(tarefa.runningProperty());
            cancelar.disableProperty().bind(tarefa.runningProperty().not());
            Thread.ofVirtual().start(tarefa);
        });
        cancelar.setOnAction(e -> tarefa.cancel());

        VBox raiz = new VBox(12, barra, mensagem, new HBox(10, copiar, cancelar));
        raiz.setPadding(new Insets(20));
        palco.setScene(new Scene(raiz, 340, 140));
        palco.setTitle("Cópia de arquivo");
        palco.show();
    }

    static void main() {
        launch();
    }
}
