/*
 * Java na prática — Volume 2
 * Capítulo 8 — FXML, Scene Builder e o padrão MVC
 * Seção 8.6 — Listas observáveis
 */
import javafx.collections.*;
import javafx.collections.transformation.*;

void main() {
    ObservableList<String> cidades = FXCollections.observableArrayList("Recife", "Natal", "Salvador");
    cidades.addListener((ListChangeListener<String>) mudanca -> {
        while (mudanca.next()) {
            if (mudanca.wasAdded()) {
                IO.println("Entrou: " + mudanca.getAddedSubList());
            }
            if (mudanca.wasRemoved()) {
                IO.println("Saiu: " + mudanca.getRemoved());
            }
        }
    });

    FilteredList<String> comR = new FilteredList<>(cidades, c -> c.startsWith("R"));
    SortedList<String> ordenadas = new SortedList<>(cidades, Comparator.naturalOrder());

    cidades.addAll("Fortaleza", "Rio Branco");
    cidades.remove("Natal");
    IO.println("Lista: " + cidades);
    IO.println("Começam com R: " + comR);
    IO.println("Ordenadas: " + ordenadas);
}
