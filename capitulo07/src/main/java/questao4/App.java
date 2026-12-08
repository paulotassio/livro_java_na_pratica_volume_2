/*
 * Java na prática — Volume 2
 * Capítulo 7 — Primeiros passos com JavaFX
 * Gabarito — Questão 4
 * No livro: arquivo App.java
 */
package questao4;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    private final TextField item = new TextField();
    private final ListView<String> lista = new ListView<>();
    private final Label status = new Label("0 itens");

    @Override
    public void start(Stage palco) {
        item.setId("item");
        Button adicionar = new Button("Adicionar");
        adicionar.setId("adicionar");
        Button remover = new Button("Remover");
        adicionar.setOnAction(e -> adicionar());
        item.setOnAction(e -> adicionar());
        remover.setOnAction(e -> {
            String selecionado = lista.getSelectionModel().getSelectedItem();
            if (selecionado != null) {
                lista.getItems().remove(selecionado);
                atualizarStatus("Removido: " + selecionado);
            }
        });

        HBox linha = new HBox(10, item, adicionar, remover);
        HBox.setHgrow(item, Priority.ALWAYS);
        VBox raiz = new VBox(10, linha, lista, status);
        raiz.setPadding(new Insets(15));
        palco.setScene(new Scene(raiz, 380, 300));
        palco.setTitle("Lista de compras");
        palco.show();
    }

    private void adicionar() {
        String novo = item.getText().strip();
        if (novo.isEmpty()) {
            atualizarStatus("Digite um item.");
        } else if (lista.getItems().stream().anyMatch(x -> x.equalsIgnoreCase(novo))) {
            atualizarStatus("“" + novo + "” já está na lista.");
        } else {
            lista.getItems().add(novo);
            atualizarStatus("");
        }
        item.clear();
        item.requestFocus();
    }

    private void atualizarStatus(String aviso) {
        int n = lista.getItems().size();
        status.setText(n + (n == 1 ? " item" : " itens") + (aviso.isEmpty() ? "" : " — " + aviso));
    }

    static void main() {
        launch();
    }
}
