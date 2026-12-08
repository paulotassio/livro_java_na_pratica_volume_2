/*
 * Java na prática — Volume 2
 * Capítulo 14 — Threads
 * Seção 14.7 — Threads e interfaces gráficas
 * No livro: arquivo App.java
 */
package exemplo08;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    private final Label status = new Label("Pronto.");
    private final ProgressBar barra = new ProgressBar(0);
    private final Button iniciar = new Button("Processar 10 arquivos");

    @Override
    public void start(Stage palco) {
        status.setId("status");
        iniciar.setId("iniciar");
        barra.setMaxWidth(Double.MAX_VALUE);
        iniciar.setOnAction(e -> processar());

        VBox raiz = new VBox(12, iniciar, barra, status);
        raiz.setPadding(new Insets(20));
        palco.setScene(new Scene(raiz, 340, 140));
        palco.setTitle("Processamento");
        palco.show();
    }

    private void processar() {
        iniciar.setDisable(true);
        Thread.ofVirtual().start(() -> {
            int total = 10;
            for (int i = 1; i <= total; i++) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    return;
                }
                int feitos = i;
                Platform.runLater(() -> {
                    barra.setProgress((double) feitos / total);
                    status.setText("Processando arquivo " + feitos + " de " + total + "...");
                });
            }
            Platform.runLater(() -> {
                status.setText("Concluído: " + total + " arquivos processados.");
                iniciar.setDisable(false);
            });
        });
    }

    static void main() {
        launch();
    }
}
