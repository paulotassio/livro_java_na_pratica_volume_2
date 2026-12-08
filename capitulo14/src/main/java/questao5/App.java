/*
 * Java na prática — Volume 2
 * Capítulo 14 — Threads
 * Gabarito — Questão 5
 * No livro: arquivo App.java
 */
package questao5;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("HH:mm:ss");
    private final Label hora = new Label();
    private final Button pausar = new Button("Pausar");
    private Thread relogio;

    @Override
    public void start(Stage palco) {
        hora.setStyle("-fx-font-size: 36px; -fx-font-family: monospace;");
        pausar.setId("pausar");
        pausar.setOnAction(e -> {
            if (relogio != null && relogio.isAlive()) {
                relogio.interrupt();
                pausar.setText("Continuar");
            } else {
                iniciarRelogio();
                pausar.setText("Pausar");
            }
        });
        iniciarRelogio();

        VBox raiz = new VBox(10, hora, pausar);
        raiz.setAlignment(Pos.CENTER);
        raiz.setPadding(new Insets(20));
        palco.setScene(new Scene(raiz, 260, 140));
        palco.setTitle("Relógio");
        palco.show();
    }

    private void iniciarRelogio() {
        relogio = Thread.ofPlatform().daemon(true).start(() -> {
            while (true) {
                String agora = LocalTime.now().format(FORMATO);
                Platform.runLater(() -> hora.setText(agora));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    return;
                }
            }
        });
    }

    static void main() {
        launch();
    }
}
