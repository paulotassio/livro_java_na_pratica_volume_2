/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Gabarito — Questão 1
 * No livro: arquivo App.java
 */
package questao1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    private final TextArea texto = new TextArea();

    @Override
    public void start(Stage palco) {
        texto.setId("texto");
        Button fechar = new Button("Fechar");
        fechar.setOnAction(e -> {
            if (podeFechar(palco)) {
                palco.close();
            }
        });
        palco.setOnCloseRequest(evento -> {
            if (!podeFechar(palco)) {
                evento.consume();
            }
        });

        VBox raiz = new VBox(10, texto, fechar);
        raiz.setAlignment(Pos.CENTER_RIGHT);
        raiz.setPadding(new Insets(10));
        palco.setScene(new Scene(raiz, 360, 220));
        palco.setTitle("Anotações");
        palco.show();
    }

    private boolean podeFechar(Stage palco) {
        if (texto.getText().isBlank()) {
            return true;
        }
        Alert pergunta = new Alert(Alert.AlertType.CONFIRMATION,
                "O texto digitado será perdido. Deseja sair mesmo assim?", ButtonType.YES, ButtonType.NO);
        pergunta.initOwner(palco);
        pergunta.setHeaderText(null);
        return pergunta.showAndWait().orElse(ButtonType.NO) == ButtonType.YES;
    }

    static void main() {
        launch();
    }
}
