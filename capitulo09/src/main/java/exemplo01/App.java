/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Seção 9.1 — Caixas de diálogo prontas: Alert
 * No livro: arquivo App.java
 */
package exemplo01;

import java.util.Optional;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    private final Label status = new Label("3 arquivos na lixeira");

    @Override
    public void start(Stage palco) {
        status.setId("status");
        Button excluir = new Button("Esvaziar a lixeira");
        excluir.setId("excluir");
        excluir.setOnAction(e -> esvaziar(palco));
        VBox raiz = new VBox(10, status, excluir);
        raiz.setPadding(new Insets(20));
        palco.setScene(new Scene(raiz, 300, 110));
        palco.setTitle("Lixeira");
        palco.show();
    }

    private void esvaziar(Stage palco) {
        Alert pergunta = new Alert(Alert.AlertType.CONFIRMATION);
        pergunta.initOwner(palco);
        pergunta.setTitle("Esvaziar a lixeira");
        pergunta.setHeaderText("Excluir definitivamente 3 arquivos?");
        pergunta.setContentText("Esta operação não pode ser desfeita.");

        Optional<ButtonType> resposta = pergunta.showAndWait();
        if (resposta.isPresent() && resposta.get() == ButtonType.OK) {
            status.setText("A lixeira está vazia");
            Alert aviso = new Alert(Alert.AlertType.INFORMATION, "Os arquivos foram excluídos.");
            aviso.initOwner(palco);
            aviso.setTitle("Lixeira");
            aviso.setHeaderText(null);
            aviso.showAndWait();
        } else {
            status.setText("Operação cancelada");
        }
    }

    static void main() {
        launch();
    }
}
