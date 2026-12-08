/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Seção 9.3 — Tabelas: TableView
 * No livro: arquivo App.java
 */
package exemplo02;

import javafx.application.Application;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage palco) {
        TableView<Aluno> tabela = new TableView<>();
        tabela.setId("tabela");

        TableColumn<Aluno, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().nome()));

        TableColumn<Aluno, String> colTurma = new TableColumn<>("Turma");
        colTurma.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().turma()));

        TableColumn<Aluno, Double> colNota1 = new TableColumn<>("Nota 1");
        colNota1.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().nota1()));

        TableColumn<Aluno, Double> colNota2 = new TableColumn<>("Nota 2");
        colNota2.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().nota2()));

        TableColumn<Aluno, Double> colMedia = new TableColumn<>("Média");
        colMedia.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().media()));

        tabela.getColumns().addAll(colNome, colTurma, colNota1, colNota2, colMedia);
        tabela.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        tabela.setItems(FXCollections.observableArrayList(
                new Aluno("Ana Souza", "1A", 8.5, 9.0),
                new Aluno("Bruno Lima", "1B", 5.0, 6.5),
                new Aluno("Carla Dias", "1A", 9.5, 10.0),
                new Aluno("Davi Rocha", "1C", 7.0, 4.5)));

        Label selecionado = new Label();
        tabela.getSelectionModel().selectedItemProperty().addListener((p, antes, aluno) ->
                selecionado.setText(aluno == null ? "" : "Selecionado: " + aluno.nome()));

        BorderPane raiz = new BorderPane(tabela);
        raiz.setBottom(selecionado);
        palco.setScene(new Scene(raiz, 460, 210));
        palco.setTitle("Notas da turma");
        palco.show();
    }

    static void main() {
        launch();
    }
}
