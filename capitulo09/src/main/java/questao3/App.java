/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Gabarito — Questão 3
 * No livro: arquivo App.java
 */
package questao3;

import javafx.application.Application;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class App extends Application {

    private final TextField pesquisa = new TextField();
    private final ComboBox<String> turma = new ComboBox<>();
    private final Label contagem = new Label();
    private FilteredList<Aluno> filtrados;

    @Override
    public void start(Stage palco) {
        ObservableList<Aluno> alunos = FXCollections.observableArrayList(
                new Aluno("Ana Souza", "1A", 8.5, 9.0),
                new Aluno("Bruno Lima", "1B", 5.0, 6.5),
                new Aluno("Carla Dias", "1A", 9.5, 10.0),
                new Aluno("Davi Rocha", "1C", 7.0, 4.5),
                new Aluno("Camila Reis", "1B", 6.0, 8.0));

        TableView<Aluno> tabela = new TableView<>();
        TableColumn<Aluno, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().nome()));
        TableColumn<Aluno, String> colTurma = new TableColumn<>("Turma");
        colTurma.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().turma()));
        TableColumn<Aluno, Double> colMedia = new TableColumn<>("Média");
        colMedia.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().media()));
        tabela.getColumns().addAll(colNome, colTurma, colMedia);
        tabela.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);

        filtrados = new FilteredList<>(alunos);
        SortedList<Aluno> ordenados = new SortedList<>(filtrados);
        ordenados.comparatorProperty().bind(tabela.comparatorProperty());
        tabela.setItems(ordenados);

        pesquisa.setId("pesquisa");
        pesquisa.setPromptText("Pesquisar nome");
        turma.setId("turma");
        turma.getItems().addAll("Todas", "1A", "1B", "1C");
        turma.setValue("Todas");
        pesquisa.textProperty().addListener((p, a, n) -> filtrar());
        turma.valueProperty().addListener((p, a, n) -> filtrar());
        contagem.setId("contagem");
        filtrar();

        HBox filtros = new HBox(10, pesquisa, turma, contagem);
        filtros.setPadding(new Insets(10));
        BorderPane raiz = new BorderPane(tabela);
        raiz.setTop(filtros);
        palco.setScene(new Scene(raiz, 460, 260));
        palco.setTitle("Alunos");
        palco.show();
    }

    private void filtrar() {
        String texto = pesquisa.getText().strip().toLowerCase();
        String t = turma.getValue();
        filtrados.setPredicate(a -> a.nome().toLowerCase().contains(texto)
                && (t.equals("Todas") || a.turma().equals(t)));
        contagem.setText(filtrados.size() + " aluno(s)");
    }

    static void main() {
        launch();
    }
}
