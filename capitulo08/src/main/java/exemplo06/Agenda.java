/*
 * Java na prática — Volume 2
 * Capítulo 8 — FXML, Scene Builder e o padrão MVC
 * Seção 8.7 — Exemplo completo: agenda de contatos
 * No livro: arquivo Agenda.java
 */
package exemplo06;

import java.util.Comparator;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Agenda {

    private final ObservableList<Contato> contatos = FXCollections.observableArrayList();

    public ObservableList<Contato> getContatos() {
        return contatos;
    }

    public void incluir(Contato c) {
        boolean repetido = contatos.stream().anyMatch(x -> x.nome().equalsIgnoreCase(c.nome()));
        if (repetido) {
            throw new IllegalArgumentException("Já existe um contato chamado " + c.nome() + ".");
        }
        contatos.add(c);
        contatos.sort(Comparator.comparing(Contato::nome, String.CASE_INSENSITIVE_ORDER));
    }

    public void substituir(Contato antigo, Contato novo) {
        contatos.set(contatos.indexOf(antigo), novo);
    }

    public void excluir(Contato c) {
        contatos.remove(c);
    }
}
