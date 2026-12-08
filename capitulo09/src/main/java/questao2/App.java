/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Gabarito — Questão 2
 * No livro: arquivo App.java
 */
package questao2;

import javafx.application.Application;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage palco) {
        TableView<Livro> tabela = new TableView<>();
        TableColumn<Livro, String> titulo = new TableColumn<>("Título");
        titulo.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().titulo()));
        TableColumn<Livro, String> autor = new TableColumn<>("Autor");
        autor.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().autor()));
        TableColumn<Livro, Integer> ano = new TableColumn<>("Ano");
        ano.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().ano()));
        TableColumn<Livro, Integer> paginas = new TableColumn<>("Páginas");
        paginas.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().paginas()));
        paginas.setCellFactory(c -> new TableCell<>() {
            @Override
            protected void updateItem(Integer n, boolean vazia) {
                super.updateItem(n, vazia);
                setText(vazia || n == null ? null : "%,d".formatted(n));
            }
        });
        tabela.setRowFactory(t -> new TableRow<>() {
            @Override
            protected void updateItem(Livro livro, boolean vazia) {
                super.updateItem(livro, vazia);
                setStyle(!vazia && livro != null && livro.ano() < 1950 ? "-fx-background-color: #dddddd;" : "");
            }
        });

        tabela.getColumns().addAll(titulo, autor, ano, paginas);
        tabela.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        tabela.setItems(FXCollections.observableArrayList(
                new Livro("Dom Casmurro", "Machado de Assis", 1899, 256),
                new Livro("Grande Sertão: Veredas", "Guimarães Rosa", 1956, 1104),
                new Livro("Vidas Secas", "Graciliano Ramos", 1938, 176),
                new Livro("Capitães da Areia", "Jorge Amado", 1937, 280),
                new Livro("A Hora da Estrela", "Clarice Lispector", 1977, 88)));

        palco.setScene(new Scene(tabela, 520, 200));
        palco.setTitle("Livros");
        palco.show();
    }

    static void main() {
        launch();
    }
}
